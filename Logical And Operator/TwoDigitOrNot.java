/* 7)Two Digit Number  (num >= 10 && num <= 99) 
Input: num=45 output: TWO DIGIT
Input: num=999 output: IT IS NOT TWO DIGIT  */

import java.util.Scanner;
class TwoDigitOrNot{
	public static void main(String [] agrs){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();

		if(num >= 10 && num <= 99){
			System.out.println(num+" is Two Digit");
		}
		else{
			System.out.println(num + " IT IS NOT TWO DIGIT");
		}
	}
}