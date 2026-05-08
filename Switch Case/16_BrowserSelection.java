/*
16) Browser Selection
*/

import java.util.Scanner;

class BrowserSelection{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Browser Selection");

        String browser = sc.next();

switch (browser) {
    case "chrome": System.out.println("Opening Chrome"); break;
    case "firefox": System.out.println("Opening Firefox"); break;
    case "edge": System.out.println("Opening Edge"); break;
    default: System.out.println("Unknown browser");
}

    }
}
