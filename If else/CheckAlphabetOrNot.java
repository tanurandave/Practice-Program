// 1)WAP to check given character is alphabet or not


import java.util.Scanner;
class CheckAlphabetOrNot{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter character:");
		char ch = sc.next().charAt(0); 
		if(ch >= 65 && ch <= 122){
			System.out.println("Character");
		}		
		else{
			System.out.println("Not Character");
		}		
	}
}
