/*
Print All uppercase character ASCII value
ASCII value of A is 65 and Z is 90. So, we will print all the characters from 65 to 90 using a for loop.
Expected Output:
UppercaseASCII Program
A: 65
B: 66
C: 67


*/

class UppercaseASCII{
    public static void main(String[] args){
        System.out.println("UppercaseASCII Program");
        for(int i = 65; i <= 90; i++){
            System.out.println((char)i + ": " + i);
        }
    }
}
