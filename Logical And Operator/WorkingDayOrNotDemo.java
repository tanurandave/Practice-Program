/* 10)Working Day (1–5)  (condition day >= 1 && day <= 5 )
Input: day= 3  output: working day
Input: day= 8 output: NOT WORKING DAY */
import java.util.Scanner;
class WorkingDayOrNotDemo{
	public static void main(String [] args){
		System.out.println("Enter 1 to 7 days in Number : ");
		Scanner sc = new Scanner(System.in);
		int day = sc.nextInt();
		String res = (day >= 1 && day <= 5) ? "Working Day" : "Not Working Day";
		System.out.println("Result : "+ res);
	}
}
