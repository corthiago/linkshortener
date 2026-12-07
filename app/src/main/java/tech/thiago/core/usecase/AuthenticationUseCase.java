package tech.thiago.core.usecase;

import com.nimbusds.jwt.JWTClaimsSet;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;
import tech.thiago.adapter.in.web.dto.LoginRequest;
import tech.thiago.adapter.in.web.dto.LoginResponse;
import tech.thiago.core.exception.LoginException;
import tech.thiago.core.port.in.AuthenticationPortIn;
import tech.thiago.core.port.out.UserRepositoryPortOut;

import java.time.Instant;

@Component
public class AuthenticationUseCase implements AuthenticationPortIn {

    private final UserRepositoryPortOut userRepositoryPortOut;
    private final JwtEncoder jwtEncoder;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthenticationUseCase(UserRepositoryPortOut userRepositoryPortOut,
                                 JwtEncoder jwtEncoder,
                                 BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepositoryPortOut = userRepositoryPortOut;
        this.jwtEncoder = jwtEncoder;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public LoginResponse execute(LoginRequest req) {

        // find by username
        var user = userRepositoryPortOut.findByEmail(req.email())
                .orElseThrow(LoginException::new);

        var isPasswordValid = bCryptPasswordEncoder.matches(req.password(), user.getPassword());

        if(!isPasswordValid){
            throw new LoginException();
        }

        var expiresIn = 300L;
        var claims = JwtClaimsSet.builder()
                .subject(user.getUserId().toString())
                .issuer("link-shortener")
                .claim("email", user.getEmail())
                .expiresAt(Instant.now().plusSeconds(expiresIn))
                .build();
        var jwtToken = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        return new LoginResponse(jwtToken, expiresIn);
    }

}
