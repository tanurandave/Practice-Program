/*
20) Classify blood pressure level (Low, Normal, High).
*/

import java.util.Scanner;

class BloodPressure{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter BP:");
        int bp = sc.nextInt();

        if(bp < 90){
            System.out.println("Low");
        }
        else if(bp <= 120){
            System.out.println("Normal");
        }
        else{
            System.out.println("High");
        }
    }
}
