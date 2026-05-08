/*
16) Determine insurance premium slab based on age group.
*/

import java.util.Scanner;

class Insurance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age:");
        int age = sc.nextInt();

        if(age < 25){
            System.out.println("High Premium");
        }
        else if(age <= 50){
            System.out.println("Medium Premium");
        }
        else{
            System.out.println("Low Premium");
        }
    }
}
