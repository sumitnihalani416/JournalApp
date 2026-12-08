package com.mericompany.journalappp.service;

import com.mericompany.journalappp.Entity.User;
import com.mericompany.journalappp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class UserService {

    private static final Logger logger=LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder= new BCryptPasswordEncoder();

    //saving the password of user in encrypted form in DB
    public void saveNewEntry(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
        } catch (Exception e) {
            log.info("gadadfgdafgadfg");
            log.warn("fddfd");
            log.error("gfdf");
            throw new RuntimeException(e);
        }
    }

    public void saveUser(User user){
       userRepository.save(user);
    }

    public List getAll(){
        return userRepository.findAll();
    }
    //Optional --> agr value hui to return nhi to null
    public Optional<User> findById(ObjectId id){
       return userRepository.findById(id);
    }

    public void deleteEntry(String userName){
        userRepository.deleteByUserName(userName);
    }

    public User findByUserName(String userName ){
        return (User) userRepository.findByUserName(userName);
    }

    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(user);
    }
}
//controller ---> service-----> repository