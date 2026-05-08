/*
21) Determine eligibility for scholarship based on marks and income.
*/

import java.util.Scanner;

class Scholarship{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks:");
        int marks = sc.nextInt();

        System.out.println("Enter income:");
        int income = sc.nextInt();

        if(marks > 80 && income < 300000){
            System.out.println("Eligible");
        }
        else{
            System.out.println("Not Eligible");
        }
    }
}
