
/* 1)Check Number Between 10 and 50 
Input num=25  output:- IN RANGE
Input num=60 output: OUT OF RANGE */

import java.util.Scanner;
class InRangeOrOut{
    public static void main(String[] args) {
	System.out.println("Enter a number:");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        String result=(num > 10 && num < 50) ? "IN RANGE" : "OUT OF RANGE";
        System.out.println(result);
    }
}