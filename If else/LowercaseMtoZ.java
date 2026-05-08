// 14)Check if character is lowercase and between 'm'–'z' 

import java.util.Scanner;
class LowercaseMtoZ{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter character:");
		char ch = sc.next().charAt(0);

		if(ch >= 'a' && ch <= 'z'){
			if(ch >= 'm' && ch <= 'z'){
				System.out.println("VALID (m-z)");
			}
			else{
				System.out.println("LOWERCASE BUT NOT IN RANGE");
			}
		}
		else{
			System.out.println("NOT LOWERCASE");
		}
	}
}