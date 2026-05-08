/* 4)Divisible by 5 and 10 
Input: num=50  output: DIVISIBLE
Input: num=73  output:NOT DIVISIBLE */

import java.util.Scanner;
class DivisibleBy5and10Demo{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		if(num%10 == 0 ){
			System.out.println(num +" is Divisible by 10 and 5 ");
		}
		else{
			System.out.println(num +" is not Divisible by 10 and 5 ");
		}
	}
}