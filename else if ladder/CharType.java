// 9. WAP to check whether character is uppercase, Lowercase ,Digit or none
// char ch = sc.next().charAt(0);

// if(ch >= 'A' && ch <= 'Z')
//     System.out.println("Uppercase");
// else if(ch >= 'a' && ch <= 'z')
//     System.out.println("Lowercase");
// else if(ch >= '0' && ch <= '9')
//     System.out.println("Digit");
// else
//     System.out.println("Special Character");

import java.util.Scanner;
class CharType{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter character:");
		char ch = sc.next().charAt(0);

		if(ch >= 'A' && ch <= 'Z'){
			System.out.println("Uppercase");
		}
		else if(ch >= 'a' && ch <= 'z'){
			System.out.println("Lowercase");
		}
		else if(ch >= '0' && ch <= '9'){
			System.out.println("Digit");
		}
		else{
			System.out.println("Special Character");
		}
	}
}