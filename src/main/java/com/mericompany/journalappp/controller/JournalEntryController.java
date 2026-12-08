package com.mericompany.journalappp.controller;

import com.mericompany.journalappp.Entity.JournalEntry;
import com.mericompany.journalappp.Entity.User;
import com.mericompany.journalappp.service.JournalEntryService;
import com.mericompany.journalappp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
    @RequestMapping("/journal")//mapping
public class JournalEntryController {

        //spring mein JournalEntryService ka instance ban gaya aur voh repository ko call karega
        @Autowired
        private JournalEntryService journalEntryService;

        @Autowired
        private UserService userService;


        @GetMapping
        public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//getvalues from the journal entry map(table)
            String userName = authentication.getName();
            User user = userService.findByUserName(userName);
            List<JournalEntry> all = user.getJournalEntries();
            if (all != null && !all.isEmpty()) {
                return new ResponseEntity<>(all, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        @PostMapping
        public ResponseEntity<?> createEntry(@RequestBody JournalEntry myjournal){
            try {
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//getvalues from the journal entry map(table)
                String userName = authentication.getName();
            journalEntryService.saveEntry(myjournal,userName);
            return new ResponseEntity<>(myjournal,HttpStatus.CREATED);
            }
            catch (Exception e) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        }

        @GetMapping("id/{myId}")
        public ResponseEntity<?> getjournalEntryByID(@PathVariable ObjectId myId){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//getvalues from the journal entry map(table)
            String userName = authentication.getName();
            User user = userService.findByUserName(userName);
            List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
            if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry= journalEntryService.findById(myId);
            if(journalEntry.isPresent()){
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        @DeleteMapping("id/{myId}")
        public ResponseEntity<?> deletejournalEntryById(@PathVariable ObjectId myId){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//getvalues from the journal entry map(table)
            String userName = authentication.getName();
            boolean removed = journalEntryService.deleteById(myId, userName);
            if (removed){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        @PutMapping("id/{id}")
        public  ResponseEntity<?> updatejournalEntryById(
                @PathVariable ObjectId  id,
                @RequestBody JournalEntry updatedEntry){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//getvalues from the journal entry map(table)
            String userName = authentication.getName();
            User user = userService.findByUserName(userName);
            List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());

            if(!collect.isEmpty()){
                Optional<JournalEntry> journalEntry= journalEntryService.findById(id);
                if(journalEntry.isPresent()){
                    JournalEntry oldEntry = getJournalEntry(updatedEntry, journalEntry);
                    journalEntryService.saveEntry(oldEntry);
                return new ResponseEntity<>(oldEntry,HttpStatus.OK);
                }
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    private static JournalEntry getJournalEntry(JournalEntry updatedEntry, Optional<JournalEntry> journalEntry) {
        JournalEntry  oldEntry= journalEntry.get();
        oldEntry.setTitle(
                updatedEntry.getTitle()!=null && !updatedEntry.getTitle().equals("")
                        ? updatedEntry.getTitle()
                        :oldEntry.getTitle() );
        oldEntry.setContent(
                updatedEntry.getContent()!=null && !updatedEntry.getContent().equals("")
                        ? updatedEntry.getContent()
                        :oldEntry.getContent());
        return oldEntry;
    }
}
