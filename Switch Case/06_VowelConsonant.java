/*
6) Write a program to print vowel or consonant using switch.
*/

import java.util.Scanner;

class VowelConsonant{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter character:");
        char ch = sc.next().charAt(0);

        switch(ch){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A':
            case 'E':
            case 'I':
            case 'O':
            case 'U':
                System.out.println("Vowel");
                break;

            default:
                System.out.println("Consonant");
        }
    }
}
