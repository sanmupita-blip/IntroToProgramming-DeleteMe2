package org.example;

public class Main {
    static void main() {
        Student student = new Student("Mike");
        System.out.println(student);

        Course course = new Course("java");
        System.out.println(course);

        student.registerCourse(course);

        System.out.println(student);        // toString
    }
}

/*

command
cd: change directory
ls: list, or display  unhidden files/directories
ls -a: list akk files/directories

0a. created git repo (public)
0b. created a project locally

1.git pull (obligated if work in group)
2.git get add (print to the claude)
3.git commit (self explaining comment)
4.git push (launch the rocket)

* git clone (download the entire git repo)
8 git status (shows which fields are added ot modified)

git Bahs
Linix  wave current path
directeory user account
pwd

c:
users/wangy?

cd Downloads/untitled

cd : change directory
ls list
/ folders
no / normal fileds

scr/ other fields are hidden
-a pls show me all the fields

echo: cretated a file quicky and write this was a string in a file readme.md
# one
## twp

echo "# IntroToProgramming-DeleteMe2" >> README.md thats the tittled
git init created a folder
. everything (not target)
wehn exectued java is a binary code, so target contains all the banary conetem (tranaltions form your code)
gititnore that is not gonna be uptade

master = Main

        System.out.println(student); // the code chrass tipically error (Stack)
        Error is seroius

        need to check the class look like tostring
        is a vanilla which print the three fields also print a student (print a student to String)
        infite paradox
        Stack is a piece memory (So memory contains stack)
        stack exploited

        Soltuions is to have two toString
        vinilla version
        and simplified version
 */

