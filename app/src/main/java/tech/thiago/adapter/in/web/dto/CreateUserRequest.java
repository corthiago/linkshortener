package tech.thiago.adapter.in.web.dto;

import tech.thiago.core.domain.User;

public record CreateUserRequest(String email,
                                String password,
                                String nickname) {

    public User toDamain(){
        return new User(email, password, nickname);
    }
}
