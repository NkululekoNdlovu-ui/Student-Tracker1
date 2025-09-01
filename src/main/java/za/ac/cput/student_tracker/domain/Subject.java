package za.ac.cput.student_tracker.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import java.time.LocalDateTime;

@Entity
@Table(name = "subject")
public class Subject {
    @Id
    @GeneratedValue(generator = "subject-id")
    @GenericGenerator(name = "subject-id", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "subject_id")
    protected String subjectId;

    @Column(nullable = false)
    protected String name;

    protected String description;

    @Column(columnDefinition = "DECIMAL(5,2) default 0.00")
    protected Double term1 = 0.0;

    @Column(columnDefinition = "DECIMAL(5,2) default 0.00")
    protected Double term2 = 0.0;

    @Column(columnDefinition = "DECIMAL(5,2) default 0.00")
    protected Double term3 = 0.0;

    @Column(columnDefinition = "DECIMAL(5,2) default 0.00")
    protected Double term4 = 0.0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    protected Student student;

    @Column(name = "created_at", updatable = false)
    protected LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    protected Subject() {}

    public Subject(Builder builder) {
        this.subjectId = builder.subjectId;
        this.name = builder.name;
        this.description = builder.description;
        this.term1 = builder.term1;
        this.term2 = builder.term2;
        this.term3 = builder.term3;
        this.term4 = builder.term4;
        this.student = builder.student;
        this.createdAt = builder.createdAt;
    }

    // Getters
    public String getSubjectId() { return subjectId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getTerm1() { return term1; }
    public Double getTerm2() { return term2; }
    public Double getTerm3() { return term3; }
    public Double getTerm4() { return term4; }
    public Student getStudent() { return student; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Subject{" +
                "subjectId='" + subjectId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", term1=" + term1 +
                ", term2=" + term2 +
                ", term3=" + term3 +
                ", term4=" + term4 +
                ", createdAt=" + createdAt +
                '}';
    }

    public static class Builder {
        private String subjectId;
        private String name;
        private String description;
        private Double term1 = 0.0;
        private Double term2 = 0.0;
        private Double term3 = 0.0;
        private Double term4 = 0.0;
        private Student student;
        private LocalDateTime createdAt;

        public Builder setSubjectId(String subjectId) { this.subjectId = subjectId; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setTerm1(Double term1) { this.term1 = term1; return this; }
        public Builder setTerm2(Double term2) { this.term2 = term2; return this; }
        public Builder setTerm3(Double term3) { this.term3 = term3; return this; }
        public Builder setTerm4(Double term4) { this.term4 = term4; return this; }
        public Builder setStudent(Student student) { this.student = student; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Builder copy(Subject subject) {
            this.subjectId = subject.subjectId;
            this.name = subject.name;
            this.description = subject.description;
            this.term1 = subject.term1;
            this.term2 = subject.term2;
            this.term3 = subject.term3;
            this.term4 = subject.term4;
            this.student = subject.student;
            this.createdAt = subject.createdAt;
            return this;
        }

        public Subject build() { return new Subject(this); }
    }
}