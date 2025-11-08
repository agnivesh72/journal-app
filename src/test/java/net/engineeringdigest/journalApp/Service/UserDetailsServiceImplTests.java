package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Disabled;

import java.util.Arrays; // <-- ADD THIS IMPORT

import static org.mockito.Mockito.when;

@SpringBootTest
public class UserDetailsServiceImplTests {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }

    @Disabled
    @Test
    void loadUserByUserNameTest() {
        // --- THIS IS THE FIX ---
        // Create a mock User entity using the no-args constructor and setters
        User mockUser = new User();
        mockUser.setUserName("ram");
        mockUser.setPassword("snsjdnsand");
        // We must initialize roles, or user.getRoles().toArray() will fail
        mockUser.setRoles(Arrays.asList("ROLE_USER"));
        // --- END OF FIX ---

        // Mock the repository to return the user
        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(mockUser);

        // Call the service method
        UserDetails user = userDetailsService.loadUserByUsername("ram");

        // Validate
        Assertions.assertNotNull(user);
        Assertions.assertEquals("ram", user.getUsername());
    }
}