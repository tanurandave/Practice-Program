/* 2)Check Positive Even Number  (num > 0 && num % 2 == 0 )
Input: num=8   output: POSITIVE EVEN
Input: num=-12 output: NOT POSTIVE EVEN
Input: num=17 output: NOT POSITIVE EVEN */
import java.util.Scanner;
class CheckPositiveEvenDemo {
	public static void main(String[] args){
		System.out.println(" Enter a Number :");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		if(num > 0 && num %2 == 0){
			System.out.println("Number is positive and Even");
		}
		else{
			System.out.println("Not a Even");
		}

	}
}