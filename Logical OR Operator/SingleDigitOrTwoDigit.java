// 5)Single Digit OR Two Digit 

import java.util.Scanner;
class SingleDigitOrTwoDigit{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt(); //(Math.abs(num) <= 99)
		String res = (num>=0 && num <100)
                ? "SINGLE OR TWO DIGIT"
                : "MORE THAN TWO DIGITS";
		System.out.println(res);	
	}
}