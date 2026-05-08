/*
22) Categorize percentage into Grade A+, A, B, C, Fail.
*/

import java.util.Scanner;

class Grade{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter percentage:");
        int p = sc.nextInt();

        if(p >= 90){
            System.out.println("A+");
        }
        else if(p >= 75){
            System.out.println("A");
        }
        else if(p >= 60){
            System.out.println("B");
        }
        else if(p >= 40){
            System.out.println("C");
        }
        else{
            System.out.println("Fail");
        }
    }
}
