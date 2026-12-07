package tech.thiago.core.port.in;

import tech.thiago.adapter.in.web.dto.LoginRequest;
import tech.thiago.adapter.in.web.dto.LoginResponse;

public interface AuthenticationPortIn {

    LoginResponse execute(LoginRequest req);

}
