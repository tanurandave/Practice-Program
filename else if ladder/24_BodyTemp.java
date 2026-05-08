/*
24) Determine body temperature status.
*/

import java.util.Scanner;

class BodyTemp{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter temperature:");
        int temp = sc.nextInt();

        if(temp < 35){
            System.out.println("Hypothermia");
        }
        else if(temp <= 37){
            System.out.println("Normal");
        }
        else if(temp <= 39){
            System.out.println("Fever");
        }
        else{
            System.out.println("High Fever");
        }
    }
}
