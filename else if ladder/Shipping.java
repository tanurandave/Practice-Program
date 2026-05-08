/* 6.Determine shipping charges based on weight slabs.

*/
import java.util.Scanner;
class Shipping{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter weight:");
		int weight = sc.nextInt();

		if(weight <= 5){
			System.out.println("Low Charge");
		}
		else if(weight <= 20){
			System.out.println("Medium Charge");
		}
		else{
			System.out.println("High Charge");
		}
	}
}