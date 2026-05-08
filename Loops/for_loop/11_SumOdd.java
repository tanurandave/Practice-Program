/*
Sum of first 10 odd numbers

*/

class SumOdd{
    public static void main(String[] args){
        System.out.println("SumOdd Program");
        int sum = 0;
        // for(int i = 1; i <= 10; i++){
        //     sum = sum + (2 * i - 1);
        // }
        for(int i = 1; i <= 19; i += 2){
            sum = sum + i;
        }
        System.out.println("Sum of first 10 odd numbers is: " + sum);
    }
}
