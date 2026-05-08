// 15. Determine mobile recharge bonus based on recharge amount.
import java.util.Scanner;
class RechargeBonus{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter recharge amount:");
		int amt = sc.nextInt();

		if(amt >= 500){
			System.out.println("Bonus: 20%");
		}
		else if(amt >= 200){
			System.out.println("Bonus: 10%");
		}
		else{
			System.out.println("No Bonus");
		}
	}
}