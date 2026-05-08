/* 1)Check Number is Less than 10 OR Greater than 50 
Input:- num=60 output : within Range
Input:- num 25  output: NOT IN RANGE  */


import java.util.Scanner;
class LessThan10OrGreaterThan50{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		String res = (num < 10 || num > 50) ? "With in Range" : "Not in Range";
		System.out.println(res);	
	}
}