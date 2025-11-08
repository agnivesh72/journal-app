package net.engineeringdigest.journalApp.config;

import net.engineeringdigest.journalApp.filter.JwtFilter;
import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

// Random Note :-
// Use @Component when:
//You just need a class to be picked up and injected automatically.
//It's a simple, standard object like a service or controller.

// Use @Bean when:
//You need manual creation, custom parameters, or complex setup logic.
//You're integrating third-party libraries that aren't annotated with Spring annotations.

// ********* Spring Security *********
// 1. Spring Security is a powerful and highly customizable security framework that is often used in Spring Boot
// applications to handle authentication and authorization.

// 2. Once the dependency is added, Spring Boot's auto-configuration feature will automatically apply security to the
// application.

// 3. By default, Spring Security uses HTTP Basic Authentication. The client sends an Authorization header:
//Authorization: Basic <encoded-string>
//The server decodes the string, extracts the
//username and password, and verifies them. If
//they're correct, access is granted. Otherwise, an
//"Unauthorized" response is sent back.

//4. Encoding credentials are combined into a string like username:password which is then encoded using Base64.

// 5. By default, all endpoints will be secured. Spring security will generate a default user with a random password
// that is printed in the console logs on startup.

// 6. @EnableWebSecurity: This signals Spring to enable its web security support and tells it that we are going to
// customize it. This is what makes your application secured. It is used in conjunction with @Configuration.

// 7. The HttpSecurity class is used to configure security for HTTP requests, such as authentication, authorization,
// CSRF, CORS, and more. It's part of the Java DSL for configuring Spring Security.

// 8. http.authorizeHttpRequests() tells spring security to start authorizing requests.

// 9. When you log in with Spring Security, it manages your authentication across multiple requests, despite HTTP being
// stateless.

// 10. Some applications do mix Basic Authentication with session management for various reasons. This isn't standard
// behavior and requires additional setup and logic. In such scenarios, once the user's credentials are verified via
// Basic Authentication, a session might be established, and the client is provided a session cookie. This way, the
// client won't need to send the Authorization header with every request, and the server can rely on the session cookie
// to identify the authenticated user.

//        Session Creation: After successful authentication, an HTTP session is formed. Your authentication details are
//        stored in this session.

//        Session Cookie: A JSESSIONID cookie is sent to your browser, which gets sent back with subsequent requests,
//        helping the server recognize your session.

//        SecurityContext: Using the JSESSIONID, Spring Security fetches your authentication details for each request.

//        Session Timeout: Sessions have a limited life. If you're inactive past this limit, you're logged out.

//        Logout: When logging out, your session ends, and the related cookie is removed.

//        Remember-Me: Spring Security can remember you even after the session ends using a different persistent cookie
//        (typically have a longer lifespan).

// 10. In essence, Spring Security leverages sessions and cookies, mainly JSESSIONID, to ensure you remain authenticated
// across requests

@Configuration
@EnableWebSecurity
// @Profile("") is used to tell which beans are to be made dev or prod. tune ek springsecprod bhi bnaya tha jo delete
// krdia h aur usme sari request authenticate krdi thi.
public class SpringSecurity {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Telling all endpoints to spring security.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(request -> request
                        // ✅ Let all OPTIONS (preflight) requests pass freely
                        .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // ✅ Let login and signup APIs open
                        .antMatchers("/public/**").permitAll()
                        // ✅ Authenticated endpoints
                        .antMatchers("/journal/**", "/user/**").authenticated()
                        // ✅ Admin endpoints
                        .antMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                // ✅ No sessions for JWT
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // ✅ Add JWT filter
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }


//  Spring Security will use your custom UserDetailsService implementation to load user details (like username,
//  password, roles).

    //  passwordEncoder(passwordEncoder()) tells Spring Security to use a password encoder (like BCrypt) to verify user
//  passwords security.
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 👇 Must match exactly your frontend origin
        configuration.setAllowedOrigins(Arrays.asList("http://127.0.0.1:5500"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Accept", "Origin", "X-Requested-With"));
        configuration.setExposedHeaders(Arrays.asList("Authorization"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }


}

