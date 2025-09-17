package com.xworkz.skill.impl;

import com.xworkz.skill.SkillDevelopment;

public class CourseraSkillImpl implements SkillDevelopment {

    @Override
    public void enrollSkill() {
        System.out.println("Enrolling in skill course on Coursera...");
    }

    @Override
    public void practiceSkill() {
        System.out.println("Practicing skill on Coursera...");
    }

    @Override
    public void testSkill() {
        System.out.println("Testing skill on Coursera...");
    }
}
