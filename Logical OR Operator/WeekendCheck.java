// 7)Weekend Check  (day == 6 || day == 7 )

import java.util.Scanner;
class WeekendCheck{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number of week day:");
		int day = sc.nextInt(); 
		String res = (day ==6 || day ==7)
                ? "Weedkend "
                : "Not weekend";
		System.out.println(res);	
	}
}