package tech.thiago.core.port.out;

import tech.thiago.core.domain.User;

import java.util.Optional;

public interface UserRepositoryPortOut {

    User save(User user);

    Optional<User> findByEmail(String email);

}
