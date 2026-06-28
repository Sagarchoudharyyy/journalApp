package com.springboot.jounralApp.service;

import com.springboot.jounralApp.entity.JournalEntry;
import com.springboot.jounralApp.entity.User;
import com.springboot.jounralApp.repository.JournalEntryRepository;
import com.springboot.jounralApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Component
@Slf4j
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username)
    {
        System.out.println("saveEntery"+journalEntry);
        try
            {
                User user=userService.findByUsername(username);
                journalEntry.setDate(LocalDateTime.now());
                JournalEntry saved=journalEntryRepository.save(journalEntry);
                user.getJournalEntries().add(saved);
                userService.saveUser(user);
            }
    catch(Exception e)
    {

            throw new RuntimeException("An error has occured while saving the entry: "+e);
        }
    }

    public void saveEntry(JournalEntry journalEntry)
    {
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getALl()
    {

        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id)
    {

        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String username)
    {
        boolean removed=false;
        try {
            User user = userService.findByUsername(username);
             removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if (removed) {
                userService.saveUser(user);
                journalEntryRepository.deleteById(id);
            }

        }
        catch (Exception e)
        {
           log.error("error occured in journalentry services");
            throw new RuntimeException("An error occured while deleting  the entry. "+e);
        }
        return removed;
    }

}

