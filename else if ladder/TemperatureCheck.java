/* 4 Classify temperature as cold, normal, hot, very hot.

int temp = sc.nextInt();

if(temp < 10)
    System.out.println("Cold");
else if(temp <= 25)
    System.out.println("Normal");
else if(temp <= 35)
    System.out.println("Hot");
else
    System.out.println("Very Hot");
*/

import java.util.Scanner;
class TemperatureCheck{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter temperature:");
		int temp = sc.nextInt();

		if(temp < 10){
			System.out.println("Cold");
		}
		else if(temp <= 25){
			System.out.println("Normal");
		}
		else if(temp <= 35){
			System.out.println("Hot");
		}
		else{
			System.out.println("Very Hot");
		}
	}
}