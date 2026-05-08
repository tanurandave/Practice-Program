/* 28. WAP to print  factors sum of given number
 
*/ 
import java.util.Scanner;
class FactorSum{
    public static void main(String[] args){
        System.out.println("FactorSum Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= num; i++){
            if(num % i == 0){
                sum += i;
            }
        }
        System.out.println("Factors sum of " + num + " is: " + sum);
    }
}