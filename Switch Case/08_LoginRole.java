/*
8) Login Role
*/

import java.util.Scanner;

class LoginRole{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Login Role");

       String role = sc.next();

switch(role) {
    case "admin": System.out.println("Full Access"); break;
    case "user": System.out.println("Limited Access"); break;
    default: System.out.println("Guest");
}

    }
}
