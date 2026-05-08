// WAP to find base to the power 

import java.util.Scanner;
class BaseOfPower{
    public static void main(String[] args){
        System.out.println("BaseOfPower Program");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        int result = 1;
        
        for(int i = 1; i <= power; i++){
            result *= base;
        }
        System.out.println(base + " to the power of " + power + " is: " + result);
    }
}