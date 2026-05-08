// / 2. Electricity bill calculation based on unit slabs.
// int units = sc.nextInt();

// if(units <= 100)
//     System.out.println("Low Bill");
// else if(units <= 300)
//     System.out.println("Medium Bill");
// else
//     System.out.println("High Bill");
// */

import java.util.Scanner;
class ElectricityBill{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units:");
		int units = sc.nextInt();

		if(units <= 100){
			System.out.println("Low Bill");
		}
		else if(units <= 300){
			System.out.println("Medium Bill");
		}
		else{
			System.out.println("High Bill");
		}
	}
}