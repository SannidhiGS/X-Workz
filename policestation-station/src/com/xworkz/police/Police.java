package com.xworkz.police;

import constant.Gender;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Police {


    private int policeId;
    private String policeName;
    private String rank;
    private String department;
    private Gender gender;
    private int age;

}
