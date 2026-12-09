package utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {

    public String[] readData(String path, int length) { //Metode til String[]
        File file = new File(path);
        String [] data = new String[length];
        try{
            Scanner scan = new Scanner(file);
            scan.nextLine();//skip header

            int counter = 0;
            while(scan.hasNextLine()){
                String s = scan.nextLine();
                data[counter] = s;
                counter++;
            }
        }catch (FileNotFoundException e){

        }
        return data;
    }

    public ArrayList<String> readData(String path, boolean skipHeader){ //Metode til ArrayList<String>
        File file = new File(path);
        ArrayList<String> data = new ArrayList<>();
        try {
            Scanner scan = new Scanner(file);
            if (skipHeader) {
                scan.nextLine();//skip header
            }
            while(scan.hasNextLine()){

                String s = scan.nextLine();
                data.add(s);

            }
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("der findes kun 2 værdier pr. række");
        }
        return data;
    }

    public void saveData(ArrayList<String> data, String path, String header){
        File file = new File(path);
        try {
            FileWriter writer = new FileWriter(file);
            writer.write(header+"\n");
            for(String s: data){
                writer.write(s+"\n");
            }
            writer.close();
        }catch (IOException e){
            System.out.println("filen blev ikke fundet");
        }
    }
}