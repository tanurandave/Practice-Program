// 22)WAP to check  given number is even or not, without using % //operator

import java.util.Scanner;
class EvenWithoutMod{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();

		if((num / 2) * 2 == num){
			System.out.println("EVEN");
		}
		else{
			System.out.println("ODD");
		}
	}
}