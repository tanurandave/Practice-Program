// 11. Age based ticket price
// int age = sc.nextInt();

// if(age < 12)
//     System.out.println("Child Ticket");
// else if(age <= 60)
//     System.out.println("Adult Ticket");
// else
//     System.out.println("Senior Citizen Discount");

import java.util.Scanner;
class Ticket{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age:");
		int age = sc.nextInt();

		if(age < 12){
			System.out.println("Child Ticket");
		}
		else if(age <= 60){
			System.out.println("Adult Ticket");
		}
		else{
			System.out.println("Senior Citizen");
		}
	}
}