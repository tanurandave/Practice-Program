//WAP to print product of odd digit in a g given number
import java.util.Scanner;

class ProductOfOddDigitInNumber{
    public static void main(String[] args){
        System.out.println("ProductOfOddDigitInNumber Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int product = 1;
       for(int i = n; i != 0; i = i / 10){

            int digit = i % 10;

            if(digit % 2 != 0){

                product = product * digit;

            }
        }
        System.out.println("Product of odd digits of " + n + " is: " + product);
    }
}