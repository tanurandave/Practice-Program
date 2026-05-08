/*
Prime numbers
Write a program to check if a number is prime using for loop.
Example:
Input: 7
Output: 7 is a prime number
*/
import java.util.Scanner;
class PrimeNumber{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        boolean isPrime = true;
        for(int i = 2; i <= n/2; i++){
            if(n % i == 0){
                isPrime = false;
                break;
            }
        }
        if(isPrime){
            System.out.println(n + " is a prime number");
        } else {
            System.out.println(n + " is not a prime number");
        }
    }
}
