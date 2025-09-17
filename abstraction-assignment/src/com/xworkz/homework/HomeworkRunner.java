// File: HomeworkRunner.java
package com.xworkz.homework;

import com.xworkz.homework.impl.GoogleClassroomImpl;

public class HomeworkRunner {
    public static void main(String[] args) {
        HomeworkManager manager = new GoogleClassroomImpl();
        manager.uploadHomework();
        manager.checkDeadline();
        manager.submitHomework();
    }
}
