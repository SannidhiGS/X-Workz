package com.xworkz.compile;

import java.io.FileReader;
import java.io.IOException;

class FileNotFound{
    public static void main(String[] args) {
        System.out.println("Main Started");
        try {
            FileReader file = new FileReader("CompileRunner.java");
            //file.close();
        }
        catch (IOException e){
            System.out.println("Error occurred: " + e.getMessage());
        }
        System.out.println("Main Ended");
    }
}
