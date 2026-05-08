import java.util.Scanner;
class  NumberToChar{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number between 65 to 122 :");
		int sal = sc.nextInt();
		char start = 'A';
		char newValue =  start +sal ; 
		if (sal > 64 && sal < 123){
			System.out.println(newValue);
		}
		else{
			System.out.println("number nit tak");
		}
	}
}
