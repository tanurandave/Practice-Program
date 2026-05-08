// 20)Check if char is digit AND even 

import java.util.Scanner;
class DigitAndEven{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter character:");
		char ch = sc.next().charAt(0);

		if(ch >= '0' && ch <= '9'){
			if((ch % 2) == 0){
				System.out.println("DIGIT EVEN");
			}
			else{
				System.out.println("DIGIT BUT ODD");
			}
		}
		else{
			System.out.println("NOT DIGIT");
		}
	}
}