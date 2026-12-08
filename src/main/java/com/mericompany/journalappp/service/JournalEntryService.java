package com.mericompany.journalappp.service;

import com.mericompany.journalappp.Entity.JournalEntry;
import com.mericompany.journalappp.Entity.User;
import com.mericompany.journalappp.repository.JournalEntryRepository;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

//    @Transactional
    public void saveEntry(JournalEntry newEntry, String userName){
        try {
        User user = userService.findByUserName(userName);
//        newEntry.setDate(LocalDateTime.now());
       JournalEntry saved = journalEntryRepository.save(newEntry);
       user.getJournalEntries().add(saved);
       userService.saveUser(user);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("this code has thrown an exception");
        }
    }

    public void saveEntry(JournalEntry newEntry){
        //for use in update entry
        journalEntryRepository.save(newEntry);
    }

    public List getAll(){
        return journalEntryRepository.findAll();
    }


    //Optional --> agr value hui to return nhi to null
    public Optional<JournalEntry> findById(ObjectId id){
       return journalEntryRepository.findById(String.valueOf(id));
    }


    public Optional<List<JournalEntry>> findByUserName(String userName){
        User user = userService.findByUserName(userName);
        return Optional.ofNullable(user.getJournalEntries());
    }


//@Transactional
    public boolean deleteById(ObjectId id, String userName){  //journal entry and user mein se same time pe delete karte hai
        boolean removed=false;
        User user = userService.findByUserName(userName);
         removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
        if(removed){
        userService.saveUser(user);
        journalEntryRepository.deleteById(String.valueOf(id));
        }
        return removed;
    }

}
//controller ---> service-----> repository