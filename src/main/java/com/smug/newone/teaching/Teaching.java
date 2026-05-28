package com.smug.newone.teaching;

import com.smug.newone.student.SchoolClass;
import com.smug.newone.teacher.Teacher;
import com.smug.newone.subject.Subject;
import jakarta.persistence.*;

import java.util.Objects;


@Entity
@Table(name = "teaching", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"teacher_id", "class_id","sublect_id"})
})
public class Teaching {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teaching_id;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private SchoolClass schoolClass;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject; // The link is here!

    public Teaching() {}

    public Teaching(Teacher teacher, SchoolClass schoolClass, Subject subject) {
        this.teacher = teacher;
        this.schoolClass = schoolClass;
        this.subject = subject;
    }

    public Long getTeaching_id() {
        return teaching_id;
    }


    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public void setSchoolClass(SchoolClass schoolClass) {
        this.schoolClass = schoolClass;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Teaching teaching = (Teaching) o;
        return Objects.equals(teaching_id, teaching.teaching_id) && Objects.equals(teacher, teaching.teacher) && Objects.equals(schoolClass, teaching.schoolClass) && Objects.equals(subject, teaching.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(teaching_id, teacher, schoolClass, subject);
    }
}
