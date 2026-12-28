package org.example;

public class Main {
    public static void main(String[] args) {

        Student s = new Student("Pragti", 20);

        System.out.println(s.getName());
        System.out.println(s.getAge());

        s.setAge(21);

        System.out.println(s.getAge());
    }
}