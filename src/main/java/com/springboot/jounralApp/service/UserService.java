package com.springboot.jounralApp.service;


import com.springboot.jounralApp.entity.JournalEntry;
import com.springboot.jounralApp.entity.User;
import com.springboot.jounralApp.repository.UserRepository;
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

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();


    public boolean saveNewEntry(User user)
    {
        try{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("User"));
            userRepository.save(user);
            return true;
        }
        catch(Exception e)
        {
            log.info("haaaahahahahaaaaaaaaaaa!!!!!");
            log.warn("haaaahahahahaaaaaaaaaaa!!!!!");
            log.error("haaaahahahahaaaaaaaaaaa!!!!!");
//            log.error("error occured for {}",user.getUsername(), e);
//            logger.debug("haaaahahahahaaaaaaaaaaa!!!!!");
//            logger.trace("haaaahahahahaaaaaaaaaaa!!!!!");



        return false;
        }

    }

    public void saveUser(User user)
    {
        userRepository.save(user);
    }

    public List<User> getALl()
    {
        return userRepository.findAll();
    }

    public Optional<User> findById(ObjectId id)
    {
        return userRepository.findById(id);
    }

    public void deleteById(ObjectId id)
    {
        userRepository.deleteById(id);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}

