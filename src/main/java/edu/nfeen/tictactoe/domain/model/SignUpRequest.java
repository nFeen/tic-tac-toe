package edu.nfeen.tictactoe.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignUpRequest {
    @NotBlank(message = "Login must not be blank")
    @Size(min = 3, max = 20, message = "Login must be between 3 and 20 characters")
    private final String login;

    @NotBlank(message = "Password must not be blank")
    @Size(min = 3, max = 30, message = "Password must be between 3 and 30 characters")
    private final String password;

    public SignUpRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }
}
