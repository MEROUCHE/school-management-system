package com.smug.newone.grade;
import com.smug.newone.student.SchoolClass;
import com.smug.newone.student.Student;
import com.smug.newone.subject.Subject;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "grades",uniqueConstraints = {@UniqueConstraint(columnNames = {"student_id","subject_id","class_id"})})
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double score;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private SchoolClass schoolClass;

    public Grade() {
    }

    public Grade(Double score, Student student, Subject subject, SchoolClass schoolClass) {
        this.score = score;
        this.student = student;
        this.subject = subject;
        this.schoolClass = schoolClass;
    }

    public Long getId() {
        return id;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public void setSchoolClass(SchoolClass schoolClass) {
        this.schoolClass = schoolClass;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Grade grade = (Grade) o;
        return Objects.equals(id, grade.id) && Objects.equals(score, grade.score) && Objects.equals(student, grade.student) && Objects.equals(subject, grade.subject) && Objects.equals(schoolClass, grade.schoolClass);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, score, student, subject, schoolClass);
    }
}
