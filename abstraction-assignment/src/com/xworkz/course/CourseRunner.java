// File: CourseRunner.java
package com.xworkz.course;

import com.xworkz.course.impl.UdemyCourseImpl;

public class CourseRunner {
    public static void main(String[] args) {
        OnlineCourse course = new UdemyCourseImpl();
        course.startCourse();
        course.submitQuiz();
        course.getCertificate();
    }
}
