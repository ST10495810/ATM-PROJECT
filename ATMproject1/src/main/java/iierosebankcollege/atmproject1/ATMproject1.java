/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package iierosebankcollege.atmproject1;

/**
 *
 * @author Bongumusa Maseko
 */
import java.util.Scanner;
        
public class ATMproject1 {
    
    public static void main(String[]args) {
       Scanner input = new Scanner (System.in);
               double balance = 150.00;
               int choice;
               double amount;
               
     while(true) {
          System.out.println("\n== ATM MENU ==");
          System.out.println("1.Balance");
          System.out.println("2.Deposite amount");
          System.out.println("3.Withdraw amount");
          System.out.println("Enter Choice: ");
          choice = input.nextInt();
          
          switch (choice) {
          
           case 1:
                   
                  System.out.println("Current balance is:R "+ balance);
                  break;
           case 2:
               System.out.println("insert deposit amount: ");
               amount = input.nextDouble();
               if (amount > 0) {
                   balance += amount;
                   System.out.println("R"+ amount +"successfully deposited");
               } else {
                   System.out.println("invalid amount. ");
                    } 
               break;
               
           case 3:
               System.out.println("insert amount to withdraw: ");
                amount = input.nextDouble();
                if (amount>0 && amount <= balance ) {
                    balance = amount;
                    System.out.println("R" + amount + "successfully withdrawn ");
                }else{
                    System.out.println("invalid amount.");
                }
                    break;
                    
             case 4:
                 System.out.println("Thank you for your use");
                 System.exit(0);
                 
             default: 
                 
                 System.out.println("inavlid input");
                 break;     
          }
     }    
    }
}
