package com.xworkz.filereadandwrite;
import java.io.FileWriter;
import java.io.IOException;
public class WriteToFile {
    public static void main(String[] args) {
        String fileName="sanni.txt";
        String content="Hi guyz,I am writing my first content here";

        try{
            FileWriter writer=new FileWriter(fileName);
            writer.write(content);
            writer.close();
            System.out.println("The content succesfully written in the file");
        }
        catch (IOException e){
            e.printStackTrace();
            System.out.println("Getting error while writing the content in the file");
        }
    }
}
