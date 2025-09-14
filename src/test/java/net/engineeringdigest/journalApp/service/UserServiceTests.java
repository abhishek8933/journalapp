package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.repository.UserEntryRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Disabled
public class UserServiceTests {

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "ram",
            "ram1",
            "ram2",
            "ram3"
    })
    public void testFindByUsername(String name){
        assertNotNull(userEntryRepository.findByUsername(name),"Failed for name "+name);
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "2,2,4",
            "12,4,16"
    })
    public void test(int a,int b,int expected){
        assertEquals(expected,a+b);
    }

}
