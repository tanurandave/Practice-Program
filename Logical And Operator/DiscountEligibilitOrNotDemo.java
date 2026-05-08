/* 12)Discount Eligibility  (amount >= 3000 && amount <= 10000 )
Input: amount = 4000 output: ELIGIBLE FOR DISCOUNT
Input: amount=2500 output: NOT ELIGIBLE FOR DISCOUNT */


import java.util.Scanner;
class DiscountEligibilitOrNotDemo{
	public static void main(String [] args){
		System.out.println("Enter Amount : ");
		Scanner sc = new Scanner(System.in);
		int amount = sc.nextInt();
		String res = (amount >= 3000 && amount <= 10000) ? "ELIGIBLE FOR DISCOUNT" : "NOT TELIGIBLE FOR DISCOUNT";
		System.out.println("Result : "+ res);
	}
}
