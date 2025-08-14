package org.example;

import org.w3c.dom.ls.LSOutput;

import javax.swing.*;
import java.util.Scanner;

public class CoffeeMachine {

    public static void main(String[] args) {

        System.out.println(" List Of available Items\n 1.Coffee\n 2.Tea\n 3.Milk\n 4.Hot Water\n 5.Lemon Tea \n 6.Exit");
        System.out.println("Select choice from above list(1-6):");
        Scanner scan = new Scanner(System.in);
        int choice=scan.nextInt();

        switch (choice){
            case 1  :
                System.out.println("You selected <Coffee> from the list \n Your <Coffee> is Ready");
                break;
            case 2 :
                System.out.println("You selected <Tea> from the list \n Your <Tea> is Ready");
                break;
            case 3  :
                System.out.println("You selected <Milk> from the list \n Your <Milk> is Ready");
                break;
            case 4  :
                System.out.println("You selected <Hot Water> from the list \n Your <Hot Water> is Ready");
                break;
            case 5  :
                System.out.println("You selected <Lemon Tea> from the list \n Your <Lemon Tea> is Ready");
                break;
            case 6  :
                System.out.println("Thank you for using this Machine, Good Bye");
                break;
            default:
                System.out.println("Invalid Choice. Please select valid option from list");
                System.out.println(" List Of available Items\n 1.Coffee\n 2.Tea\n 3.Milk\n 4.Hot Water\n 5.Lemon Tea \n 6.Exit");
                System.out.println("Select choice from above list(1-6):");
                Scanner scan1 = new Scanner(System.in);
                 choice =scan.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("You selected <Coffee> from the list \n Your <Coffee> is Ready");
                        break;
                    case 2:
                        System.out.println("You selected <Tea> from the list \n Your <Tea> is Ready");
                        break;
                    case 3:
                        System.out.println("You selected <Milk> from the list \n Your <Milk> is Ready");
                        break;
                    case 4:
                        System.out.println("You selected <Hot Water> from the list \n Your <Hot Water> is Ready");
                        break;
                    case 5:
                        System.out.println("You selected <Lemon Tea> from the list \n Your <Lemon Tea> is Ready");
                        break;
                    case 6:
                        System.out.println("Thank you for using this Machine, Good Bye");
                        break;
                    default:
                        System.out.println("Invalid Choice. Please select valid option from list.");
                }

        }




    }
}
