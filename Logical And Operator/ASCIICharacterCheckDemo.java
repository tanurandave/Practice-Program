/* 14)ASCII Character Check 
Input:  ch=’A’ output:- ASCII 
Input ch=’\u0902’ output: NOT ASCII */


import java.util.Scanner;
class ASCIICharacterCheckDemo 
{
	public static void main(String args[]){
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter character: ");
        char ch = sc.next().charAt(0);

        String res = (ch <= 127) ? "ASCII" : "NOT ASCII";

        System.out.println("Result: " + res);
	}
}
