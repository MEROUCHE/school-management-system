package com.smug.newone.student;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "schoolclasses")
public class SchoolClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long class_id;

    private String className;
    private Integer year;
    private String classRoomNbr;

    @OneToMany(mappedBy = "schoolClass",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Student> students;

    public SchoolClass() {}

    public SchoolClass(String className, Integer year, String classRoomNbr, List<Student> students) {
        this.className = className;
        this.year = year;
        this.classRoomNbr = classRoomNbr;
        this.students = students;
    }

    public Long getClass_id() {
        return class_id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getClassRoomNbr() {
        return classRoomNbr;
    }

    public void setClassRoomNbr(String classRoomNbr) {
        this.classRoomNbr = classRoomNbr;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SchoolClass that = (SchoolClass) o;
        return Objects.equals(class_id, that.class_id) && Objects.equals(className, that.className) && Objects.equals(year, that.year) && Objects.equals(classRoomNbr, that.classRoomNbr) && Objects.equals(students, that.students);
    }

    @Override
    public int hashCode() {
        return Objects.hash(class_id, className, year, classRoomNbr, students);
    }
}