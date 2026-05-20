package spring.security.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // This annotation basically tells that we're going to create beans inside this class
@EnableWebSecurity // This annotation tells that we're going to give our own implementation. Without this, Spring uses default security settings.
public class SecurityConfig {

    // SecurityFilterChain is a chain of security filters. Every incomming HTTP request passes through these filters.
    // While creating this bean internally we're configuring BasicAuthenticationFilter
    @Bean
    public SecurityFilterChain basicAuth(HttpSecurity http){
        http
            .authorizeHttpRequests(auth ->
                auth
                .requestMatchers("/hello").permitAll()
                .requestMatchers("/user/**").permitAll()
                .anyRequest().authenticated())
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        return new UserService();
    }

    // As we're configuring everything on our own we need to configure the AuthenticationManager and DaoAuthenticationProvider.
    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(daoAuthenticationProvider);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    
}
