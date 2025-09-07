package edu.nfeen.tictactoe.domain.service;

import edu.nfeen.tictactoe.datasource.model.UserEntity;
import edu.nfeen.tictactoe.datasource.repository.UserRepository;
import edu.nfeen.tictactoe.domain.model.SignUpRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Base64;
import java.util.UUID;

public class AuthService implements UserService {

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(SignUpRequest signUpRequest) {
        if (userRepository.findByLogin(signUpRequest.getLogin()) != null) {
            return false;
        }
        String encodedPassword = passwordEncoder.encode(signUpRequest.getPassword());
        UserEntity newUser = new UserEntity(signUpRequest.getLogin(), encodedPassword);
        userRepository.save(newUser);
        return true;
    }

    @Override
    public UUID authorize(String base64Credentials) {
        String credentials = new String(Base64.getDecoder().decode(base64Credentials));
        String[] values = credentials.split(":", 2);
        String login = values[0];
        String password = values[1];

        UserEntity user = userRepository.findByLogin(login);

        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid login or password");
        }
        return user.getId();
    }
}
