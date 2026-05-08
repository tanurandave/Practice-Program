// 6)Invalid Marks  (marks < 0 || marks > 100 )

import java.util.Scanner;
class InvalidMarksOrNot{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int marks = sc.nextInt(); 
		String res = (marks >= 0 && marks <= 100)
                ? "Not Invalid Marks"
                : " Invalid Marks";
		System.out.println(res);	
	}
}
