package com.hcl.student;

public class StackTraceDemo {

    public static void main(String[] args) {
        processMarks();
    }

    public static void processMarks() {

        int[] marks = {85, 90, 78};

        // Corrected array index
        System.out.println(marks[2]);
    }
}