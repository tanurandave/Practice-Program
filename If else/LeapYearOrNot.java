// 3)WAP to check given year is leap year or not


import java.util.Scanner;
class LeapYearOrNot{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Year:");
		int year = sc.nextInt(); 
		if((year % 4 == 0 && year%100 != 0) || year%400 == 0 ){
			System.out.println(year +" Leap Year");
		}	
		else{
			System.out.println(year +" Not Leap Year");
		}	
	}
}
