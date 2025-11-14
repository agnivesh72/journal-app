package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.api.response.WeatherResponse;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.UserService;
import net.engineeringdigest.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private net.engineeringdigest.journalApp.utilis.JwtUtil jwtUtil;

    @Autowired
    private UserService userService;


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDb = userService.findByUserName(userName);
        if (userInDb == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        // Only update username if provided
        if (user.getUserName() != null && !user.getUserName().trim().isEmpty()) {
            userInDb.setUserName(user.getUserName().trim());
        }

        // Only update password if client provided a new password
        if (user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
            // Encode and set new password
            userInDb.setPassword(passwordEncoder.encode(user.getPassword().trim()));
        }

        // Save using repository or a service method that does NOT double-encode.
        userRepository.save(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody Map<String, String> payload) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userInDb = userService.findByUserName(username);

        if (userInDb == null) {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }

        String oldPassword = payload.get("oldPassword");
        String newPassword = payload.get("newPassword");
        String confirmPassword = payload.get("confirmPassword");


        if (oldPassword == null || newPassword == null || confirmPassword == null ||
                oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            return new ResponseEntity<>("All password fields are required", HttpStatus.BAD_REQUEST);
        }


        if (!passwordEncoder.matches(oldPassword, userInDb.getPassword())) {
            return new ResponseEntity<>("Old password is incorrect", HttpStatus.UNAUTHORIZED);
        }


        if (!newPassword.equals(confirmPassword)) {
            return new ResponseEntity<>("New passwords do not match", HttpStatus.BAD_REQUEST);
        }


        if (passwordEncoder.matches(newPassword, userInDb.getPassword())) {
            return new ResponseEntity<>("New password cannot be the same as the old one", HttpStatus.BAD_REQUEST);
        }


        userInDb.setPassword(passwordEncoder.encode(newPassword.trim()));
        userRepository.save(userInDb);

        return new ResponseEntity<>("Password updated successfully", HttpStatus.OK);
    }




    @DeleteMapping
    public ResponseEntity<?> deleteUserById(@RequestBody User user)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> greeting()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");
        String greeting = "";
        if(weatherResponse != null)
        {
            greeting = ", weather feels like " + weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("Hi " + authentication.getName() + greeting, HttpStatus.OK);
    }

}
