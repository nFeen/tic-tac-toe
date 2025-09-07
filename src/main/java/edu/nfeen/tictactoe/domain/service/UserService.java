package edu.nfeen.tictactoe.domain.service;

import edu.nfeen.tictactoe.domain.model.SignUpRequest;

import java.util.UUID;

public interface UserService {
    boolean register(SignUpRequest signUpRequest);
    UUID authorize(String base64Credentials);
}
