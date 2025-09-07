package edu.nfeen.tictactoe.web.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.nfeen.tictactoe.domain.model.SignUpRequest;
import edu.nfeen.tictactoe.domain.service.UserService;
import jakarta.validation.Valid;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/authorize", produces = MediaType.TEXT_HTML_VALUE)
    public Resource authorizePage() {
        return new ClassPathResource("static/authorize.html");
    }

    @GetMapping(value = "/register", produces = MediaType.TEXT_HTML_VALUE)
    public Resource registerPage() {
        return new ClassPathResource("static/register.html");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody SignUpRequest signUpRequest) {
        if (userService.register(signUpRequest)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.badRequest().body("Login already exists");
        }
    }

    @PostMapping("/authorize")
    public ResponseEntity<?> authorize(@RequestBody String base64Credentials) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            base64Credentials = mapper.readTree(base64Credentials).get("base64Credentials").asText();
            return ResponseEntity.ok(userService.authorize(base64Credentials));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(401).body("Invalid login or password");
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(401).body("Wrong JSON format");
        }
    }
}
