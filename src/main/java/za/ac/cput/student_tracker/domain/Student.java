package za.ac.cput.student_tracker.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(generator = "student-id")
    @GenericGenerator(name = "student-id", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "student_id")
    protected String studentId;

    @Column(name = "first_name", nullable = false)
    protected String firstName;

    @Column(name = "last_name", nullable = false)
    protected String lastName;

    @Column(name = "email", nullable = false, unique = true)
    protected String email;

    @Column(name = "password", nullable = false)
    protected String password;

    @Column(name = "course")
    protected String course;

    @Column(name = "year_level")
    protected String yearLevel;

    @Column(name = "created_at", updatable = false)
    protected LocalDateTime createdAt;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    protected List<Subject> subjects;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    protected List<Reminder> reminders;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    protected Student() {}

    public Student(Builder builder) {
        this.studentId = builder.studentId;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.password = builder.password;
        this.course = builder.course;
        this.yearLevel = builder.yearLevel;
        this.createdAt = builder.createdAt;
        this.subjects = builder.subjects;
        this.reminders = builder.reminders;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getCourse() { return course; }
    public String getYearLevel() { return yearLevel; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Subject> getSubjects() { return subjects; }
    public List<Reminder> getReminders() { return reminders; }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                ", yearLevel='" + yearLevel + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }

    public static class Builder {
        private String studentId;
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private String course;
        private String yearLevel;
        private LocalDateTime createdAt;
        private List<Subject> subjects;
        private List<Reminder> reminders;

        public Builder setStudentId(String studentId) { this.studentId = studentId; return this; }
        public Builder setFirstName(String firstName) { this.firstName = firstName; return this; }
        public Builder setLastName(String lastName) { this.lastName = lastName; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setPassword(String password) { this.password = password; return this; }
        public Builder setCourse(String course) { this.course = course; return this; }
        public Builder setYearLevel(String yearLevel) { this.yearLevel = yearLevel; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder setSubjects(List<Subject> subjects) { this.subjects = subjects; return this; }
        public Builder setReminders(List<Reminder> reminders) { this.reminders = reminders; return this; }

        public Builder copy(Student student) {
            this.studentId = student.studentId;
            this.firstName = student.firstName;
            this.lastName = student.lastName;
            this.email = student.email;
            this.password = student.password;
            this.course = student.course;
            this.yearLevel = student.yearLevel;
            this.createdAt = student.createdAt;
            this.subjects = student.subjects;
            this.reminders = student.reminders;
            return this;
        }

        public Student build() { return new Student(this); }
    }
}