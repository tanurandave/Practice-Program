// 3)Check Negative Odd Number 
import java.util.Scanner;
class NegativeOddDemo{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number Aman :");
		int num = sc.nextInt();
		if(num < 0 && num %2 != 0){
			System.out.println("Not Negative and  Odd Number ");
		}
		else{
			System.out.println("Postive and Even Number ");
		}
	}
}