package za.ac.cput.student_tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import za.ac.cput.student_tracker.domain.Reminder;
import za.ac.cput.student_tracker.service.IReminderService;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    private final IReminderService reminderService;

    @Autowired
    public ReminderController(IReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @GetMapping("getAll")
    public ResponseEntity<List<Reminder>> getAllReminders() {
        List<Reminder> reminders = reminderService.getAll();
        return ResponseEntity.ok(reminders);
    }
}

