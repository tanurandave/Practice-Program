/* 11)Teen Age (13–19) 
Input: age=20 output: NOT TEEN AGE
Input: age=17 output: TEEN AGE */

import java.util.Scanner;
class TeenOrNotDemo{
	public static void main(String [] args){
		System.out.println("Enter Age : ");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		String res = (age >= 13 && age <= 17) ? "TEEN AGE" : "NOT TEEN AGE";
		System.out.println("Result : "+ res);
	}
}
