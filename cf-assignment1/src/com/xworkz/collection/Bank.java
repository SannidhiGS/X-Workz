package com.xworkz.collection;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Bank {
    private int id;
    private String name;
    private String branch;
    private String ifsc;
}
