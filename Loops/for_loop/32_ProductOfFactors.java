//32.  WAP to print product of factors in a given number

import java.util.Scanner;
class ProductOfFactors{
    public static void main(String[] args){
        System.out.println("ProductOfFactors Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int product = 1;
        for(int i = 1; i <= num; i++){
            if(num % i == 0){
                product *= i;
            }
        }
        System.out.println("Product of factors of " + num + " is: " + product);
    }
}












