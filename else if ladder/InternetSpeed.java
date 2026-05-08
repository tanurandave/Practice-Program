// 14. Classify marks into Fail (<35), Pass, First Class, Distinction.
import java.util.Scanner;
class InternetSpeed{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter speed:");
		int speed = sc.nextInt();

		if(speed < 5){
			System.out.println("Slow");
		}
		else if(speed < 20){
			System.out.println("Moderate");
		}
		else if(speed < 50){
			System.out.println("Fast");
		}
		else{
			System.out.println("Ultra Fast");
		}
	}
}