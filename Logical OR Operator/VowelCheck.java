// 8) Vowel Check (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u' )

import java.util.Scanner;
class VowelCheck{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter character:");
		char ch = sc.next().charAt(0); 
		String res = (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                ? "Vowel "
                : "Not Vowel";
		System.out.println(res);	
	}
}
