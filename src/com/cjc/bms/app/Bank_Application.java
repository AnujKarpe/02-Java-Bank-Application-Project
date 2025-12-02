package com.cjc.bms.app;

import java.util.Scanner;

import com.cjc.bms.service.impl.SBI;
import com.cjc.bms.servicee.RBI;

public class Bank_Application {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		RBI rbi = new SBI();
		
		System.out.println("*****************Welcome in our Bank********************");
		System.out.println("Enter 1 for Create Account");
		System.out.println("Enter 2 for View Account Details");
		System.out.println("Enter 3 for Deposite Money");
		System.out.println("Enter 4 for Withdrwal Money");
		System.out.println("Enter 5 for Check Balance ");
		System.out.println("Enter 6 for Exit");
		System.out.println("=============================================");
		
		System.out.println("Enter Choice Here.....!!");
		int ch = sc.nextInt();
		
		switch (ch) {
		
		case 1: 
			rbi .createAccount();
			break;	
        case 2: 
        	rbi.showDetails();
			break;
		case 3:
            rbi.depositeMoney();
			break;
        case 4: 
        	rbi.withdrawlMoney();
			break;
        case 5: 
        	rbi.checkBalance();
			break;	
        case 6: 
			System.out.println("Thanks for Banking With us.. Visit Again");
			System.exit(0);
			break;
			
        default: 
			System.out.println("!!!....Wrong input Provided....!!!");
			break;
			
		}
				
	}
		
}






