/* 7. Determine loan eligibility based on salary range
 */
import java.util.Scanner;
class Loan{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter salary:");
		int salary = sc.nextInt();

		if(salary >= 50000){
			System.out.println("Eligible");
		}
		else if(salary >= 30000){
			System.out.println("Partially Eligible");
		}
		else{
			System.out.println("Not Eligible");
		}
	}
}