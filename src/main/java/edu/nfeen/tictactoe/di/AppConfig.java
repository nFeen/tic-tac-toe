package edu.nfeen.tictactoe.di;

import edu.nfeen.tictactoe.datasource.mapper.DatasourceMapper;
import edu.nfeen.tictactoe.datasource.repository.GameRepository;
import edu.nfeen.tictactoe.datasource.repository.UserRepository;
import edu.nfeen.tictactoe.domain.service.AuthService;
import edu.nfeen.tictactoe.domain.service.GameService;
import edu.nfeen.tictactoe.domain.service.GameServiceImpl;
import edu.nfeen.tictactoe.web.mapper.WebMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

@Configuration
public class AppConfig {

    @Bean
    public DatasourceMapper datasourceMapper() {
        return new DatasourceMapper();
    }

    @Bean
    public WebMapper webMapper() {
        return new WebMapper();
    }

    @Bean
    public GameService gameService(GameRepository repo, DatasourceMapper mapper) {
        return new GameServiceImpl(repo, mapper);
    }

    @Bean
    public AuthService authService(UserRepository userRepository) {
        return new AuthService(userRepository);
    }

    @Bean
    public CommonsRequestLoggingFilter logFilter() {
        CommonsRequestLoggingFilter loggingFilter = new CommonsRequestLoggingFilter();
        loggingFilter.setIncludeQueryString(true);
        loggingFilter.setIncludePayload(true);
        loggingFilter.setMaxPayloadLength(10000);
        loggingFilter.setIncludeHeaders(false);
        loggingFilter.setAfterMessagePrefix("REQUEST DATA: ");
        return loggingFilter;
    }
}
