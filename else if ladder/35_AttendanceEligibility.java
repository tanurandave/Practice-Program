
/*
35) Attendance-based eligibility
*/

import java.util.Scanner;

class AttendanceEligibility{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value:");
        int n = sc.nextInt();

        if(n < 25){
            System.out.println("NOt Eligible");
        }
        else if(n < 50){
            System.out.println(" not Eligible");
        }
        else if(n < 75){
            System.out.println(" not Eligible");
        }
        else{
            System.out.println("Eligible");
        }
    }
}
