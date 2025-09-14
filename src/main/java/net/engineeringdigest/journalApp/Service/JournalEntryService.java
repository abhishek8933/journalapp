package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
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
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    UserService userService;

   private static final Logger logger= LoggerFactory.getLogger(JournalEntryService.class);

    @Transactional
    public void SaveEntry(JournalEntry journalEntry, String username){
        try {
            User user=userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved=journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.SaveUser(user);
        } catch (Exception e) {
            logger.info("Logging info "+e);
            throw new RuntimeException(e);
        }

    }
    public JournalEntry SaveEntry(JournalEntry journalEntry){
       journalEntryRepository.save(journalEntry);
        return journalEntry;
    }
    public List<JournalEntry> getEntries(){
        return journalEntryRepository.findAll();
    }
    public Optional<JournalEntry> getEntryById(ObjectId myId){
        return journalEntryRepository.findById(myId);
    }

    @Transactional
    public boolean deleteById(ObjectId myId, String username){
        boolean removedJournal=false;
        try {
            User user=userService.findByUserName(username);
            System.out.println("user--->"+user);
             removedJournal= user.getJournalEntries().removeIf(x->x.getId().equals(myId));
            if(removedJournal) {
                userService.SaveUser(user);
                journalEntryRepository.deleteById(myId);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return removedJournal;

    }

    public JournalEntry saveEntry(JournalEntry oldEntry) {
        return null;
    }


    public List<JournalEntry> findByUsername(String username){
        return null;
    }
}
