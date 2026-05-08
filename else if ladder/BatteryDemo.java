// 13. Determine salary increment percentage based on performance rating.

import java.util.Scanner;
class BatteryDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter battery %:");
		int b = sc.nextInt();

		if(b <= 10){
			System.out.println("Critical");
		}
		else if(b <= 30){
			System.out.println("Low");
		}
		else if(b <= 70){
			System.out.println("Medium");
		}
		else if(b <= 90){
			System.out.println("High");
		}
		else{
			System.out.println("Full");
		}
	}
}