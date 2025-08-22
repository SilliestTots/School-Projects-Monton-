package airfare;

import java.util.Scanner;

public class Airfare {
    
    static Scanner scan = new Scanner (System.in);
    static int choice, cont;
    static double dist, base, fare, total, sub, economy = 250, business = 500;

    public static double calcfare() {
        base = (choice == 1 ? economy:business);
        total = dist*base;

        if(dist > 1000) {
            total *= 0.9;
        }

        return total;
    }

    public static void main(String[] args) {

       while (true) {
        
        System.out.println("Welcome to the Airfare System!");
        System.out.println("----------------------------------------");
        System.out.print("Enter Distance(km): ");
        dist = scan.nextDouble();

        System.out.println("Select a class: ");
        System.out.println("1. Economy Class");
        System.out.println("2. Business Class");
        System.out.print("Class: ");
        choice = scan.nextInt();
        
        System.out.println("--------------------");
        System.out.println("Fare Breakdown");
        System.out.println("--------------------");

        fare = calcfare();
        if (choice == 1) {

            System.out.println("Distance(km): " +dist);
            System.out.println("Base Fare per km: " +economy);
            sub = dist*economy;
            System.out.printf("Sub-total: %.2f\n", sub);
            if (dist > 1000){
            System.out.println("Discount: 10%");
            } else {
                System.out.println("Discount: None");
            }
            System.out.printf("Total: %.2f\n", fare);

        } else if(choice == 2) {

            System.out.println("Distance(km): " +dist);
            System.out.println("Base Fare per km: " +business);
            sub = dist*business;
            System.out.printf("Sub-total: %.2f\n", sub);
            if (dist > 1000){
            System.out.println("Discount: 10%");
            } else {
                System.out.println("Discount: None");
            }
            System.out.printf("Total: %.2f\n", fare);

        } else {
            System.out.print("Invalid Class. Try Again: ");
            choice = scan.nextInt();
        }

        System.out.println("--------------------");
        System.out.print("Do you want to continue? (1 for Yes, 0 for No): ");
        cont = scan.nextInt();
        if (cont == 0) {
            System.out.println("Thank you for using the Airfare System!");
            break;
        } else if (cont != 1) {
            System.out.println("Invalid choice, exiting.");
            break;
        }

        

       }
       
        
        
    }



}
    

