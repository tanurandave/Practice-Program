// 5)Check if two numbers have same last digit 

import java.util.Scanner;
class CheckTwoNumberHaveSameLastDigitOrNot{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int num1 = sc.nextInt(); 
		System.out.println("Enter Second Number:");
		int num2 = sc.nextInt(); 
		
		if(num1 % 10 == num2 % 10){
			System.out.println(num1 +" and "+num2+" Has "+" Last digit is same");
		}
		else{
			System.out.println(num1 +" and "+num2+" Has "+" Last digit is Not same");

		}
	}
}
