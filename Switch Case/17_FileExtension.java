/*
17) File Extension Type
*/

import java.util.Scanner;

class FileExtension{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: File Extension Type");

        String file = sc.next();

switch (file) {
    case ".jpg": System.out.println("Image"); break;
    case ".mp4": System.out.println("Video"); break;
    case ".txt": System.out.println("Text File"); break;
    default: System.out.println("Unknown");
}

    }
}
