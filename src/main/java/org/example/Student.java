package org.example;

import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;

@ToString
@Setter
public class Student {
    private String id;
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    private static int nextId = 1;

    public Student(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }
}
