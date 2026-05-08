// WAP to print only sum of odd factors in a given number

import java.util.Scanner;
class SumOfOddFactorial{
    public static void main(String[] args){
        System.out.println("SumOfOddFactorial Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= num; i++){
            if(num % i == 0 && i % 2 != 0){
                sum += i;
            }
        }
        System.out.println("Sum of odd factors of " + num + " is: " + sum);
    }
}