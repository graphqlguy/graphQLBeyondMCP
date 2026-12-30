package com.graphqlguy.moviedb.agents;

import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Class 7: where the Spring AI commands keep their conversations. Spring AI's session
 * memory stores each conversation as a session, and the session advisors read and
 * write it through this service. Spring AI's JDBC starter auto-configures a
 * SessionService on a database; this project does not have one, so it builds the
 * service on the in-memory repository, and a restart starts every conversation anew.
 */
@Configuration
public class SessionConfig {

    @Bean
    public SessionService sessionService() {
        return DefaultSessionService.builder()
                .sessionRepository(InMemorySessionRepository.builder().build())
                .build();
    }
}
