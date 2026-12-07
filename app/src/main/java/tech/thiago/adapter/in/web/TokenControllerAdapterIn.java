package tech.thiago.adapter.in.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.thiago.adapter.in.web.dto.LoginRequest;
import tech.thiago.adapter.in.web.dto.LoginResponse;
import tech.thiago.core.usecase.AuthenticationUseCase;

@RestController
public class TokenControllerAdapterIn {

    private final AuthenticationUseCase authenticationUseCase;

    public TokenControllerAdapterIn(AuthenticationUseCase authenticationUseCase) {
        this.authenticationUseCase = authenticationUseCase;
    }

    @PostMapping(value = "/oauth/token")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginRequest req){
        var resp = authenticationUseCase.execute(req);
        return ResponseEntity.ok(resp);
    }
}
