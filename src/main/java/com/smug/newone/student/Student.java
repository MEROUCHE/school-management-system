package com.smug.newone.student;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long student_id;

    private String fname;
    private String lname;
    private LocalDate db;
    private String pb;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private SchoolClass schoolClass;

    public Student() {}

    public Student(String fname, String lname, LocalDate db, String pb,SchoolClass schoolClass) {
        this.fname = fname;
        this.lname = lname;
        this.db = db;
        this.pb = pb;
        this.schoolClass = schoolClass;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public void setStudent_id(Long student_id) {
        this.student_id = student_id;
    }

    public void setSchoolClass(SchoolClass schoolClass) {
        this.schoolClass = schoolClass;
    }

    public Long getStudent_id() {
        return student_id;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public LocalDate getDb() {
        return db;
    }

    public void setDb(LocalDate db) {
        this.db = db;
    }

    public String getPb() {
        return pb;
    }

    public void setPb(String pb) {
        this.pb = pb;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return student_id == student.student_id && Objects.equals(fname, student.fname) && Objects.equals(lname, student.lname) && Objects.equals(db, student.db) && Objects.equals(pb, student.pb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student_id, fname, lname, db, pb);
    }
}