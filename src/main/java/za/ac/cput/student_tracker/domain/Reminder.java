package za.ac.cput.student_tracker.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminder")
public class Reminder {
    @Id
    @GeneratedValue(generator = "reminder-id")
    @GenericGenerator(name = "reminder-id", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "reminder_id")
    protected String reminderId;

    @Column(nullable = false)
    protected String title;

    protected String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    protected ReminderType type;

    @Column(name = "due_date", nullable = false)
    protected LocalDateTime dueDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    protected Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    protected Subject subject;

    @Column(name = "created_at", updatable = false)
    protected LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    protected Reminder() {}

    public Reminder(Builder builder) {
        this.reminderId = builder.reminderId;
        this.title = builder.title;
        this.description = builder.description;
        this.type = builder.type;
        this.dueDate = builder.dueDate;
        this.student = builder.student;
        this.subject = builder.subject;
        this.createdAt = builder.createdAt;
    }

    public enum ReminderType {
        ASSIGNMENT, SUBMISSION, EXAM
    }

    // Getters
    public String getReminderId() { return reminderId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public ReminderType getType() { return type; }
    public LocalDateTime getDueDate() { return dueDate; }
    public Student getStudent() { return student; }
    public Subject getSubject() { return subject; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Reminder{" +
                "reminderId='" + reminderId + '\'' +
                ", title='" + title + '\'' +
                ", type=" + type +
                ", dueDate=" + dueDate +
                ", createdAt=" + createdAt +
                '}';
    }

    public static class Builder {
        private String reminderId;
        private String title;
        private String description;
        private ReminderType type;
        private LocalDateTime dueDate;
        private Student student;
        private Subject subject;
        private LocalDateTime createdAt;

        public Builder setReminderId(String reminderId) { this.reminderId = reminderId; return this; }
        public Builder setTitle(String title) { this.title = title; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setType(ReminderType type) { this.type = type; return this; }
        public Builder setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; return this; }
        public Builder setStudent(Student student) { this.student = student; return this; }
        public Builder setSubject(Subject subject) { this.subject = subject; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Builder copy(Reminder reminder) {
            this.reminderId = reminder.reminderId;
            this.title = reminder.title;
            this.description = reminder.description;
            this.type = reminder.type;
            this.dueDate = reminder.dueDate;
            this.student = reminder.student;
            this.subject = reminder.subject;
            this.createdAt = reminder.createdAt;
            return this;
        }

        public Reminder build() { return new Reminder(this); }
    }
}