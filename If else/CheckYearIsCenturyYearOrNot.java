/* 6)Check if year is century year or not   A century year is a year that is divisible by 100  */


import java.util.Scanner;
class CheckYearIsCenturyYearOrNot{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Year:");
		int year = sc.nextInt(); 
		
		if(year%100==0){
			System.out.println(year+" Is Century Year");
		}
		else{
			System.out.println(year+" Is Not a Century Year");

		}
	}
}
