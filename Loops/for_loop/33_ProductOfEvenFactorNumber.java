// 33. WAP to print product of even digit in a given number
import java.util.Scanner;
class ProductOfEvenFactorNumber{
    public static void main(String[] args){
        System.out.println("ProductOfEvenFactorNumber Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int product = 1;
       for(int i = n; i != 0; i = i / 10){

            int digit = i % 10;

            if(digit % 2 == 0){

                product = product * digit;

            }
        }
        System.out.println("Product of even digits of " + n + " is: " + product);
    }
}