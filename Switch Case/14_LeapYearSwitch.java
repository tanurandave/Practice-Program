/*
14) Leap Year using switch
*/

import java.util.Scanner;

class LeapYearSwitch{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Leap Year using switch");

        int choice = sc.nextInt();

        switch(choice){
            case 1:
                System.out.println("Option 1 Selected");
                break;

            case 2:
                System.out.println("Option 2 Selected");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
