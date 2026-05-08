/* 13) Digit Check  (ch >= '0' && ch <= '9' )

Input: ch=’5’  output: DIGIT
Input: ch=;’T’ output: NOT DIGIT  */


import java.util.Scanner;
class DigitOrNotDemo{
	public static void main(String [] args){
		System.out.println("Enter digit : ");
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		String res = (ch >='0' && ch <= '9') ? "DIGIT" : "NOT DIGIT";
		System.out.println("Result : "+ res);
	}
}
