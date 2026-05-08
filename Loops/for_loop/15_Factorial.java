/*
 Factorial of a number 
    Factorial of a number is the product of all the integers from 1 to that number.
    For example, the factorial of 5 is 1*2*3*4*5 = 120.
*/
import java.util.Scanner;
class Factorial{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        int factorial = 1;
        for(int i = 1; i <= n; i++){
            factorial = factorial * i;
        }
        System.out.println("Factorial of " + n + " is: " + factorial);
    }
}
