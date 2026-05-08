// 11)Check if difference of two numbers is exactly 1 

import java.util.Scanner;
class DifferenceOne{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter two numbers:");
		int a = sc.nextInt();
		int b = sc.nextInt();

		if(Math.abs(a - b) == 1){
			System.out.println("DIFFERENCE IS 1");
		}
		else{
			System.out.println("NOT 1");
		}
	}
}