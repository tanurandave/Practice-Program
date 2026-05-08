/*
12) Grade Character Input
*/

import java.util.Scanner;

class GradeCharacter{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Grade Character Input");

       char grade = sc.next().charAt(0);

switch (grade) {
    case 'A': System.out.println("Excellent"); break;
    case 'B': System.out.println("Good"); break;
    case 'C': System.out.println("Average"); break;
    default: System.out.println("Poor");
}

    }
}
