/*
19) Determine penalty based on late submission days.
*/

import java.util.Scanner;

class Penalty{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter late days:");
        int days = sc.nextInt();

        if(days == 0){
            System.out.println("No Penalty");
        }
        else if(days <= 5){
            System.out.println("Low Penalty");
        }
        else{
            System.out.println("High Penalty");
        }
    }
}
