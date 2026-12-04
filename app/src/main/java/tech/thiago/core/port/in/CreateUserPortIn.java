package tech.thiago.core.port.in;

import tech.thiago.adapter.in.web.dto.CreateUserRequest;
import tech.thiago.core.domain.User;

public interface CreateUserPortIn {

    User execute(User user);
}
