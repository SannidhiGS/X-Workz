package com.xworkz.filereadandwrite;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileToConsole {
    public static void main(String[] args) {
        String filePath="sanni.txt";
        try (BufferedReader br=new BufferedReader(new FileReader(filePath))){
            String line;
           while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch(IOException e){
            System.out.println("The file not found");

        }
    }
}
