/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package firstjavaproject;

import java.util.Scanner;

/**
 *
 * @author Adam
 */
public class FirstJavaProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your ID: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Enter correct data type");
            scanner.next();
            System.out.print("Enter your ID: ");
        }
        int ID = scanner.nextInt();   
        scanner.nextLine();
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your Age: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Enter correct data type");
            scanner.next();
            System.out.print("Enter your ID: ");
        }
        int age = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter your gender: ");
        String gender = scanner.nextLine();
        
   
        System.out.printf("This is an Invoice.\n|ID: %d   |Age: %d   |Name: %S   |Gender: %S\n", ID, age, name, gender);
    }
    
}
