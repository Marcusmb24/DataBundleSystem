package com.mycompany.databundlesystem;
import java.util.Scanner;

public class DataBundleSystem {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double balance;
        double bundlePrice;
        double remainingBalance;
        
        System.out.println("Enter your airtime balance:");
        balance = input.nextDouble();
        
        System.out.println("Enter the price of the data bundle:");
        bundlePrice = input.nextDouble();
        
        if (balance <= 0) {
            System.out.println("Invalid balance");
        } 
        else if (balance >= bundlePrice) {
            remainingBalance = balance - bundlePrice;
            System.out.println("Purchase successful");
            System.out.println("Remaining balance: R" + remainingBalance);
            
            if (remainingBalance > 50) {
                System.out.println("You qualify for a bonus offer!");
            }
        } 
        else {
            System.out.println("Insufficient funds");
        }
    }
}