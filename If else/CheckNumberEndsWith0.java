// 4)Check number ends with 0 


import java.util.Scanner;
class CheckNumberEndsWith0{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int num = sc.nextInt(); 
		
		if(num%10==0){
			System.out.println(num+" Number ends with 0");
		}
		else{
			System.out.println(num+" Number Not ends with 0");

		}
	}
}
