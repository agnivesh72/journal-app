package net.engineeringdigest.journalApp.service;
// controller ---> service ---> repository

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//@Service is same as @Component as both are used to create bean, though when a business logic is defined in a class
// i.e. Service class, we use @Service to define to someone that its a service class.
@Component
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //slf4j is an abstraction through which logback is used.
    //Instead of line below we use @Slf4j
//    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    public boolean saveNewUser(User user) {
        try {
            //
            if (user.getPassword() != null && user.getPassword() != "") {
                String pwd = user.getPassword();

                // bcrypt-encoded passwords start with "$2a$", "$2b$", or "$2y$"
                if (!pwd.startsWith("$2a$") && !pwd.startsWith("$2b$") && !pwd.startsWith("$2y$")) {
                    user.setPassword(passwordEncoder.encode(pwd));
                }
            } else {
                // ⚠️ Don't overwrite password if nothing is provided
                User existing = userRepository.findByUserName(user.getUserName());
                if (existing != null) {
                    user.setPassword(existing.getPassword());
                }
            }


            if (user.getRoles() == null || user.getRoles().isEmpty()) {
                user.setRoles(Arrays.asList("USER"));
            }

            userRepository.save(user);
            return true;

        } catch (Exception e) {
            log.error("Error occurred while saving user {} :", user.getUserName(), e);
            return false;
        }
    }


    public void saveUser(User user){
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }

    public void deleteById(String id){
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }

    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepository.save(user);
    }
}
