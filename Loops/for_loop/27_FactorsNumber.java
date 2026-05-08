// WAP to print factors of given number
import java.util.Scanner;
class FactorsNumber{
    public static void main(String[] args){
        System.out.println("FactorsNumber Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Factors of " + num + " are: ");
        for(int i = 1; i <= num; i++){
            if(num % i == 0){
                System.out.println(i);
            }
        }
    }
}