// 7)Check if char is digit but not '0' 

import java.util.Scanner;
class CheckDigitNotZero{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
       	       System.out.print("Enter a character: ");
               char ch = sc.next().charAt(0);

               if (ch >= '1' && ch <= '9') {
                    System.out.println("Digit but not 0");
               } else {
                    System.out.println("Not a digit OR it is 0");
        	}
	}
}
