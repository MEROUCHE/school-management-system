package com.smug.newone.teacher;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teacher_id;

    private String fname;
    private String lname;
    private LocalDate db;
    private String pb;

    public Teacher() {}

    public Teacher(String fname, String lname, LocalDate db, String pb) {
        this.fname = fname;
        this.lname = lname;
        this.db = db;
        this.pb = pb;
    }

    public Long getTeacher_id() {
        return teacher_id;
    }

    public void setTeacher_id(Long teacher_id) {
        this.teacher_id = teacher_id;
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
        Teacher teacher = (Teacher) o;
        return Objects.equals(teacher_id, teacher.teacher_id) && Objects.equals(fname, teacher.fname) && Objects.equals(lname, teacher.lname) && Objects.equals(db, teacher.db) && Objects.equals(pb, teacher.pb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(teacher_id, fname, lname, db, pb);
    }
}
