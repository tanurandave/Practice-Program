// 12)Check if number is divisible by lastdigit or not

import java.util.Scanner;
class DivisibleByLastDigit{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int last = num%10;
		if(num%last == 0 && last !=0){
			System.out.println(" It is divisible by last digit");
		}
		else{
			System.out.println(" It is Not divisible by last digit");
		}	
	}
}