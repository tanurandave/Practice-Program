
/*
29) Determine water level status
*/

import java.util.Scanner;

class WaterLevel{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter water level:");
        int n = sc.nextInt();

        if(n < 25){
            System.out.println("Low");
        }
        else if(n < 50){
            System.out.println("Medium");
        }
        else if(n < 75){
            System.out.println("High");
        }
        else{
            System.out.println("Very High");
        }
    }
}
