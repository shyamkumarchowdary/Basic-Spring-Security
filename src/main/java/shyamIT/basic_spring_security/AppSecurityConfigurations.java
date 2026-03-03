package shyamIT.basic_spring_security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AppSecurityConfigurations {

    @Bean
    public SecurityFilterChain security(HttpSecurity http){
        http.authorizeHttpRequests((req)-> req
                        .requestMatchers("/contact")
                        .permitAll()
                        .anyRequest()
                        .authenticated())
                        .formLogin(Customizer.withDefaults())
                        .httpBasic(Customizer.withDefaults());
    return http.build();
    }
}
