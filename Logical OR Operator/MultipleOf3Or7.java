// 4)Multiple of 3 OR 7 


import java.util.Scanner;
class MultipleOf3Or7 {
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		String res = (num % 3 == 0 || num%7 ==0) ? "Multiple of 3 OR 7"  : "NOT Multiple of 3 OR 7 ";
		System.out.println(res);	
	}
}