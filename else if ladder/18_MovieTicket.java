/*
18) Determine movie ticket price based on age and time slot.
*/

import java.util.Scanner;

class MovieTicket{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = sc.nextInt();

        System.out.println("Enter time slot (1-Morning, 2-Evening):");
        int time = sc.nextInt();

        if(age < 12){
            System.out.println("Price: 100");
        }
        else if(time == 1){
            System.out.println("Price: 150");
        }
        else{
            System.out.println("Price: 200");
        }
    }
}
