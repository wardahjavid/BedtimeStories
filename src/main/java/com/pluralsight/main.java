package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Please enter the name of the file. ");
        String fileName = console.nextLine();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;
            int lineNumber = 1;
            System.out.println("Reading story: " + fileName + ".");

            while ((line = reader.readLine()) != null) {
                System.out.printf("%04d. %s%n", lineNumber, line);
                lineNumber++;
            }

            console.close();

        } catch (Exception e) {
            System.out.println("Error reading file this file " + fileName);
        }



    }
}
