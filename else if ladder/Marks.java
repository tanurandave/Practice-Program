// 10. Marks classification
// int marks = sc.nextInt();

// if(marks < 35)
//     System.out.println("Fail");
// else if(marks < 60)
//     System.out.println("Pass");
// else if(marks < 75)
//     System.out.println("First Class");
// else
//     System.out.println("Distinction");

import java.util.Scanner;
class Marks{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks:");
		int m = sc.nextInt();

		if(m < 35){
			System.out.println("Fail");
		}
		else if(m < 60){
			System.out.println("Pass");
		}
		else if(m < 75){
			System.out.println("First Class");
		}
		else{
			System.out.println("Distinction");
		}
	}
}