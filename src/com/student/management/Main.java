package com.student.management;

public class Main {
    public static void main(String[] args) {

        StudentManager sm = new StudentManager();

        sm.add(new Student(1, "An", 8.5));
        sm.add(new Student(2, "Binh", 9.2));
        sm.add(new Student(3, "Cuong", 7.8));

        // BEFORE
        System.out.println("Before:");
        sm.display();

        // SORT
        sm.sortByScore();

        // RANKING
        sm.ranking();

        // SEARCH (Linear)
        Student s = sm.findById(2);
        if (s != null) {
            System.out.println("\nFound ID 2: " + s.name);
        }

        // SEARCH BY NAME
        sm.searchByName("An");

        // TOP STUDENT
        Student top = sm.findTopStudent();
        System.out.println("\nTop student: " + top.name);

        // BINARY SEARCH
        Student[] arr = sm.toArray();
        Student bs = sm.binarySearch(arr, 2);

        if (bs != null) {
            System.out.println("Binary Search Found: " + bs.name);
        }
    }
}