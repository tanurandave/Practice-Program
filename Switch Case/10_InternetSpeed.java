/*
10) Internet Speed
*/

import java.util.Scanner;

class InternetSpeed{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Internet Speed");

       int speed = sc.nextInt();

switch(speed / 10) {
    case 0: System.out.println("Slow"); break;
    case 1: System.out.println("Moderate"); break;
    case 2: System.out.println("Fast"); break;
    default: System.out.println("Ultra Fast");
}

    }
}
