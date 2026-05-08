 /* 6)Character Uppercase Check 
Input: ch=’A’  output: UPPERCASE
Input: ch=’i’   output: NOT UPPERCASE  */

import java.util.Scanner;
class  CharacterUppercaseCheckDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character :");
		char ch = sc.next().charAt(0);
		if(ch >= '6' && ch <= '9'){
			System.out.println("UPPER CASE");
		}
		else{
			System.out.println("NOT UPPER CASE");
		}
	}
}
