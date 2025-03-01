package org.pankaj.clientapp;
import java.util.Scanner;

public class BillingApplication {

	static 
	static Scanner in = new Scanner(System.in);
	public static void main(String[] args) {
		
		
		do {
			System.out.println("1 : Customer master");
			System.out.println("2 : Admin Master");
			System.out.println("3 : Exit")
			int choice = in.nextInt();
			
			switch(choice) {
			case 1:
				customerMenu();
				break;
			case 2:
				adminMenu();
				break;
			case 3:
				break;
			default:
				System.out.println("Wrong Choice !");
				System.out.println("Pleas Re-Enter a choice");
			}
			
		}while(true);
	}
	
	public static void customerMenu() {}
	public static void adminMenu() {}

}
