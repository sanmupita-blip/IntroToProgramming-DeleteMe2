package org.example;

import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;

@Setter
public class Student {
    private String id;
    private String name;
    private ArrayList<Course> courses;

    private static int nextId = 1;

    public Student(String name) {
        this.courses = new ArrayList<>();
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }

    public void registerCourse(Course course) {
        courses.add(course); // add the course to the student
        course.getStudents().add(this);
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", courses=[";

        for (Course course : courses) {
            message += course.toSimplifiedString() + ", ";
        }

        message += "]";

        return message;
    }
}
