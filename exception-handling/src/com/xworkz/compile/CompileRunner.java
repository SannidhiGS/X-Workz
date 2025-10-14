package com.xworkz.compile;

public class CompileRunner {
    public static void main(String[] args) {
        System.out.println("Main Started");
        try{
            Class.forName("com.xworkz.compile.CompileRunner");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
            System.out.println("System not found");
        }
    }
}
