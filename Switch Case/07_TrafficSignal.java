/*
7) Traffic Signal
*/

import java.util.Scanner;

class TrafficSignal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Traffic Signal");

      String signal = sc.next();

switch(signal) {
    case "red": System.out.println("Stop"); break;
    case "yellow": System.out.println("Wait"); break;
    case "green": System.out.println("Go"); break;
}

    }
}
