package com.xworkz.collection;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Trainee {
    private int id;
    private String name;
    private String course;
    private String trainerName;

    public Trainee(int id,String name,String course,String trainerName){
        this.id=id;
        this.name=name;
        this.course=course;
        this.trainerName=trainerName;
    }

    public  String toString(){
        return "Trainee{id:"+this.id+ "name: "+this.name +"course" + this.course+ " trainerName "+this.trainerName +"}";
    }
}
