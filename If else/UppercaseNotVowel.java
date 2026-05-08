// 13)Check if character is uppercase but not a vowel 

import java.util.Scanner;
class UppercaseNotVowel{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character: ");
		char ch = sc.next().charAt(0);
		if(ch >= 65 && ch >= 90 ){
			
			if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
			System.out.println("Character is upper case and not vowel");
			}else{
System.out.println("Character vowel");
			}
		}
		else{
			System.out.println("Character is not upper case");
		}
	}
}