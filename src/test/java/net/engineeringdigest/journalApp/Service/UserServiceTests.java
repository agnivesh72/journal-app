package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

//    @BeforeAll: Sare tests ke pehle bss ek bar code chlado
//    @BeforeEach : This annotation means that the below code must be run before every test each & every time.
//    Similarly, @AfterAll & @AfterEach
//    void SetUp(){
//
//    }

    @Disabled //To disable a test
    @Test
    public void testFindByUserName() {
        assertNotNull(userRepository.findByUserName("akshit"));
    }

    @Disabled
    @Test
    public void testIfJournalEntriesAreEmpty(){
        User user = userRepository.findByUserName("ram");
        assertTrue(!user.getJournalEntries().isEmpty());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1, 2",
            "2, 10, 12",
            "3, 3, 6"
    })
    public void test (int a, int b, int expected){
        assertEquals(expected, a + b);
    }
}
