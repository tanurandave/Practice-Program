// 10)ATM withdrawal: insufficient balance 
import java.util.Scanner;
class Atm{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter balance:");
		int balance = sc.nextInt();

		System.out.println("Enter withdraw amount:");
		int amt = sc.nextInt();

		if(balance >= amt){
			System.out.println("WITHDRAW SUCCESS");
		}
		else{
			System.out.println("INSUFFICIENT BALANCE");
		}
	}
}