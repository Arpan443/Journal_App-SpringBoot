package com.example.JournalApp.controller;

import com.example.JournalApp.entity.JournelEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class journalentrycontroller {
    private Map<Long, JournelEntry> journalEntries= new HashMap<>();
   @GetMapping
    public List<JournelEntry> getAll(){
       return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public boolean  createEntry(@RequestBody JournelEntry myEntry){
       journalEntries.put(myEntry.getId(),myEntry);
       return true;
    }
     @GetMapping("id/{myId}")
    public JournelEntry getJournalEntryByID(@PathVariable long myId){
       return journalEntries.get(myId);
    }
    @DeleteMapping("id/{myId}")
    public JournelEntry DeleteJournalEntryByID(@PathVariable long myId){
        return journalEntries.remove(myId);
    }
    @PutMapping("id/{id}")
    public JournelEntry updateJournalEntryByID(@PathVariable long id,@RequestBody JournelEntry myEntry){
        return journalEntries.put(id,myEntry);
    }


}
