package com.springboot.jounralApp.service;

import com.springboot.jounralApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTests {

   @Autowired
    private UserRepository userRepository;

    @Test
    @Disabled
    public void TestFindByUserName()
    {
        assertNotNull(userRepository.findByUsername("vipul"));
    }


    @ParameterizedTest
    @CsvSource({
        "1,2,3",
            "2,4,6",
            "3,5,8"
    })
    public void testParameter(int a, int b, int expected)
    {

        assertEquals(expected,a+b);
    }
}
