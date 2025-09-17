package com.xworkz.yoga;

import com.xworkz.yoga.impl.DailyYogaImpl;

public class YogaRunner {
    public static void main(String[] args) {
        YogaSession session = new DailyYogaImpl();
        session.startSession();
        session.changeDifficulty();
        session.logFeedback();
    }
}
