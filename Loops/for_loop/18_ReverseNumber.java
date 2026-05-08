/*
Reverse number
Write a program to reverse a number using for loop.
Example:
Input: 1234
Output: 4321

*/
import java.util.Scanner;
class ReverseNumber{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        int reversed = 0;
        for(int i = n; i != 0; i = i / 10){
            reversed = reversed * 10 + i % 10;
        }
        System.out.println("Reversed number: " + reversed);
    }
}
