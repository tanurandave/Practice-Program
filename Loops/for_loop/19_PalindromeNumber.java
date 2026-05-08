/*
Check palindrome number 
Write a program to check if a number is a palindrome using for loop.
Example:
Input: 12321
Output: 12321 is a palindrome number

*/
import java.util.Scanner;
class PalindromeNumber{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        int original = n;
        int reversed = 0;
        for(int i = n; i != 0; i = i / 10){
            reversed = reversed * 10 + i % 10;
        }
        if(original == reversed){
            System.out.println(original + " is a palindrome number");
        } else {
            System.out.println(original + " is not a palindrome number");
        }
    }
}
