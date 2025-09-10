package com.xworkz.lokasabha.politician;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class Politician {
    private int politicianId;
    private String name;
    private String party;
    private String state;
    private String constituency;
    private int age;
}
