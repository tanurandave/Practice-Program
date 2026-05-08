/*
CountDigits program
Write a program to count the number of digits in a given integer.
Input: 12345
Output: 5

*/
import java.util.Scanner;
class CountDigits{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = scanner.nextInt();
        int count = 0;
        // while(n != 0){
        //     n = n / 10;
        //     count++;
        // }
        for(int i = n; i != 0; i = i / 10){
            count++;
        }
        System.out.println("Number of digits: " + count);
    }
}
