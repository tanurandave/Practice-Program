/*
18) HTTP Method operation
*/

import java.util.Scanner;

class HTTPMethod{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: HTTP Method operation");

       String method = sc.next();

switch (method) {
    case "GET": System.out.println("Read"); break;
    case "POST": System.out.println("Create"); break;
    case "PUT": System.out.println("Update"); break;
}

    }
}
