// 31. WAP to check given number is perfect square or not

import java.util.Scanner;
class PerfectSquareOrNot{
    public static void main(String[] args){
        System.out.println("PerfectSquareOrNot Program");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isPerfectSquare = false;
        for(int i = 1; i <= num; i++){
            if(i * i == num){
                isPerfectSquare = true;
                break;
            }
        }
        if(isPerfectSquare){
            System.out.println(num + " is a perfect square.");
        } else {
            System.out.println(num + " is not a perfect square.");
        }
    }
}