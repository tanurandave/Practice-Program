/*
17) Categorize employee designation based on years of experience.
*/

import java.util.Scanner;

class Designation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter years of experience:");
        int exp = sc.nextInt();

        if(exp < 2){
            System.out.println("Junior");
        }
        else if(exp < 5){
            System.out.println("Mid-Level");
        }
        else{
            System.out.println("Senior");
        }
    }
}
