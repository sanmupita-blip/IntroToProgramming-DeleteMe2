package org.example;

import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;

@ToString
@Setter
public class Course {
    private String id;
    private String name;
    private ArrayList<Student> students = new ArrayList<>();

    private static int nextId = 1;

    public Course(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }
}


