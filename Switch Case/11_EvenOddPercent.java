/*
11) Even or Odd using switch with %
*/

import java.util.Scanner;

class EvenOddPercent{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Even or Odd using switch with %");

        int n = sc.nextInt();

switch (n % 2) {
    case 0:
        System.out.println("Even");
        break;
    case 1:
        System.out.println("Odd");
        break;
}

    }
}
