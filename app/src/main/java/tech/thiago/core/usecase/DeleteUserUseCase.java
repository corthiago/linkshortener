package tech.thiago.core.usecase;

import org.springframework.stereotype.Component;
import tech.thiago.core.exception.UserNotFoundException;
import tech.thiago.core.port.in.DeleteUserPortIn;
import tech.thiago.core.port.out.UserRepositoryPortOut;

import java.util.UUID;

@Component
public class DeleteUserUseCase implements DeleteUserPortIn {

    private final UserRepositoryPortOut userRepository;

    public DeleteUserUseCase(UserRepositoryPortOut userRepositoryPortOut) {
        userRepository = userRepositoryPortOut;
    }


    @Override
    public void execute(UUID uuid) {

        userRepository.findById(uuid)
                        .orElseThrow(UserNotFoundException::new);

        userRepository.deleteById(uuid);
    }

}
