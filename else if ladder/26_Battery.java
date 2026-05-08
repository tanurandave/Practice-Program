/*
26) Categorize battery percentage.
*/

import java.util.Scanner;

class Battery{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter battery percentage:");
        int battery = sc.nextInt();

        if(battery <= 10){
            System.out.println("Critical");
        }
        else if(battery <= 30){
            System.out.println("Low");
        }
        else if(battery <= 70){
            System.out.println("Medium");
        }
        else if(battery <= 90){
            System.out.println("High");
        }
        else{
            System.out.println("Full");
        }
    }
}
