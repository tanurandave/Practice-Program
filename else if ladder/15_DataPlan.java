/*
15) Determine data plan category based on GB usage.
*/

import java.util.Scanner;

class DataPlan{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter GB usage:");
        int gb = sc.nextInt();

        if(gb < 5){
            System.out.println("Basic Plan");
        }
        else if(gb < 20){
            System.out.println("Standard Plan");
        }
        else{
            System.out.println("Unlimited Plan");
        }
    }
}
