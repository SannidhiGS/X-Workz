package com.xworkz.skill;

import com.xworkz.skill.impl.CourseraSkillImpl;

public class SkillRunner {
    public static void main(String[] args) {
        SkillDevelopment skill = new CourseraSkillImpl();
        skill.enrollSkill();
        skill.practiceSkill();
        skill.testSkill();
    }
}
