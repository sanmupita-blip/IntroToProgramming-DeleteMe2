package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;

@ToString
@Setter
@Getter
public class Course {
    private String id;
    private String name;
    private ArrayList<Student> students;

    private static int nextId = 1;

    public Course(String name) {
        this.students = new ArrayList<>();
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }

    public String toSimplifiedString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}


