package tech.thiago.core.port.out;

import tech.thiago.core.domain.User;

public interface UserRepositoryPortOut {

    User save(User user);
}
