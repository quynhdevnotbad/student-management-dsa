package com.student.management;

public class StudentManager {
    Node head = null;

    // =====================
    // ADD (Linked List)
    // =====================
    public void add(Student s) {
        Node newNode = new Node(s);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // =====================
    // DISPLAY
    // =====================
    public void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.data.id + " | " +
                    temp.data.name + " | " +
                    temp.data.score);
            temp = temp.next;
        }
    }

    // =====================
    // CONVERT LINKED LIST -> ARRAY
    // =====================
    public Student[] toArray() {
        int size = 0;
        Node temp = head;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        Student[] arr = new Student[size];
        temp = head;
        int i = 0;

        while (temp != null) {
            arr[i++] = temp.data;
            temp = temp.next;
        }

        return arr;
    }

    // =====================
    // QUICK SORT (FROM ASM)
    // =====================
    public void sortByScore() {
        Student[] arr = toArray();
        quickSort(arr, 0, arr.length - 1);

        System.out.println("\nAfter sorting (DESC by score):");
        for (Student s : arr) {
            System.out.println(s.id + " | " + s.name + " | " + s.score);
        }
    }

    private void quickSort(Student[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(Student[] arr, int low, int high) {
        double pivot = arr[high].score;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].score > pivot) { // DESC
                i++;
                Student temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Student temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // =====================
    // RANKING
    // =====================
    public void ranking() {
        Student[] arr = toArray();
        quickSort(arr, 0, arr.length - 1);

        int rank = 1;

        System.out.println("\nRanking:");

        for (int i = 0; i < arr.length; i++) {
            if (i > 0 && arr[i].score < arr[i - 1].score) {
                rank = i + 1;
            }

            System.out.println("Rank " + rank + ": " + arr[i].name);
        }
    }

    // =====================
    // LINEAR SEARCH (ASM BASIC)
    // =====================
    public Student findById(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.id == id) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    // =====================
    // SEARCH BY NAME
    // =====================
    public void searchByName(String name) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + temp.data.name);
            }
            temp = temp.next;
        }
    }

    // =====================
    // FIND TOP STUDENT
    // =====================
    public Student findTopStudent() {
        Node temp = head;
        if (temp == null) return null;

        Student max = temp.data;

        while (temp != null) {
            if (temp.data.score > max.score) {
                max = temp.data;
            }
            temp = temp.next;
        }

        return max;
    }

    // =====================
    // BINARY SEARCH (ADVANCED)
    // =====================
    public Student binarySearch(Student[] arr, int targetId) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid].id == targetId) {
                return arr[mid];
            } else if (arr[mid].id < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }
}