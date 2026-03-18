package org.example.jwtdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JwtDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(JwtDemoApplication.class, args);
    }
    //    @Bean
//    public SecurityFilterChain mySecurityFilterChain(HttpSecurity http){
//        http.authorizeHttpRequests(
//                (auth)->auth
//                        .requestMatchers("/hello/all").permitAll()
//                        .requestMatchers("/hello/admin").hasRole("ADMIN")
//                        .requestMatchers("/hello/user").hasRole("USER")
//                        .anyRequest().authenticated())
//                .formLogin(Customizer.withDefaults());
//            return http.build();
//
//    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        return new MyUserService(passwordEncoder);
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
