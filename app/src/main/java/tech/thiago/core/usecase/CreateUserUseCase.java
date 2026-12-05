package tech.thiago.core.usecase;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import tech.thiago.core.exception.UserAlreadyExistsException;
import tech.thiago.core.domain.User;
import tech.thiago.core.port.in.CreateUserPortIn;
import tech.thiago.core.port.out.UserRepositoryPortOut;

@Component
public class CreateUserUseCase implements CreateUserPortIn {

    private static final Logger logger = LoggerFactory.getLogger(CreateUserUseCase.class);

    private final UserRepositoryPortOut userRepositoryPortOut;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public CreateUserUseCase(UserRepositoryPortOut userRepositoryPortOut, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepositoryPortOut = userRepositoryPortOut;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public User execute(User user) {

        var optUser = userRepositoryPortOut.findByEmail(user.getEmail());

        if(optUser.isPresent()) {
            throw new UserAlreadyExistsException();
        }

        user.encodePassword(bCryptPasswordEncoder);

        logger.info("Creating user {}", user.getEmail());

        var userCreated =  userRepositoryPortOut.save(user);

        logger.info("User created {}", user.getUserId());

        return userCreated;
    }

}
