// 3)Check Negative OR Odd  (num < 0 || num % 2 != 0 )


import java.util.Scanner;
class CheckNegativeOrOdd {
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		String res = (num % 2 != 0 || num< 0) ? "Odd OR Negative"
                : "NOT Odd OR Non Negative";
		System.out.println(res);	
	}
}