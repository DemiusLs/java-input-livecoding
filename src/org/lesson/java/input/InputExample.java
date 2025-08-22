package org.lesson.java.input;

import java.util.Scanner;


public class InputExample {
    
    public static void main(String[] args) throws Exception {
       
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci una stringa da stampare");

        String stringaInserita = input.nextLine();

        System.out.println(stringaInserita);
        
    }
}

