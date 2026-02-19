package med.voll.web_application.infra.exception.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations {

    // Criar dois usuarios para teste, um com perfil ADMIN e outro com perfil USER usar InMemoryAuthentication para isso
    @Bean
    public UserDetailsService userDetailsService() {

        var user = User.builder()
                .username("user@email.com")
                .password("{noop}user")
                .roles("USER")
                .build();
        var admin = User.builder()
                .username("admin@email.com")
                .password("{noop}admin")
                .roles("ADMIN")
                .build();
        return new org.springframework.security.provisioning.InMemoryUserDetailsManager(user, admin);
    }
}
