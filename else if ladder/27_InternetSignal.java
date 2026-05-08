/*
27) Determine internet signal strength.
*/

import java.util.Scanner;

class InternetSignal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter speed:");
        int speed = sc.nextInt();

        if(speed < 5){
            System.out.println("No Signal");
        }
        else if(speed < 20){
            System.out.println("Weak");
        }
        else if(speed < 50){
            System.out.println("Good");
        }
        else{
            System.out.println("Strong");
        }
    }
}
