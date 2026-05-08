// 9)Check login where:  username correct  password wrong 


import java.util.Scanner;
class CheckLoginDemo{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter User Name : ");
		String username = sc.next();
		System.out.println("Enter Password : ");		
		String password = sc.next();
		String correctUser = "admin";
		String correctPass = "1234";

		if(username.equals(correctUser)){
    			if(!password.equals(correctPass)){
        			System.out.println("PASSWORD WRONG");
    			} else {
        			System.out.println("LOGIN SUCCESS");
   			 }
		} else {
    			System.out.println("USERNAME WRONG");
		}
	}
}

