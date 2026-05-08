/*
25) Determine typing speed category based on WPM.
*/

import java.util.Scanner;

class TypingSpeed{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter WPM:");
        int wpm = sc.nextInt();

        if(wpm < 20){
            System.out.println("Slow");
        }
        else if(wpm < 40){
            System.out.println("Moderate");
        }
        else if(wpm < 60){
            System.out.println("Fast");
        }
        else{
            System.out.println("Expert");
        }
    }
}
