//package com.mericompany.journalappp.service;
//
//import com.mericompany.journalappp.repository.UserRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@SpringBootTest
//public class UserServiceTests {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @ParameterizedTest
//    @ValueSource(strings = {
//            "sumit",
//            "kamal",
//            "hello"
//    })
//    public void testFindByUserName(String name){
//        assertNotNull(userRepository.findByUserName(name),"failed for: " +name);
//    }
//}
