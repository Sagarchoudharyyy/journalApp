package com.springboot.jounralApp.repository;

import com.springboot.jounralApp.entity.JournalEntry;
import com.springboot.jounralApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends MongoRepository<User, ObjectId>{
    User findByUsername(String username);


    void deleteUserById(String name);
}
