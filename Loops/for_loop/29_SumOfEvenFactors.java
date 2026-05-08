// WAP to print only sum of even factors in a given number
import java.util.Scanner;
class SumOfEvenFactors{ 
    public static void main(String[] args){
        System.out.println("SumOfEvenFactors Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= num; i++){
            if(num % i == 0 && i % 2 == 0){
                sum += i;
            }
        }
        System.out.println("Sum of even factors of " + num + " is: " + sum);
    }
}