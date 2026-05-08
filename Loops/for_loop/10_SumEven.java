/*
Sum of first 10 even numbers

*/

class SumEven{
    public static void main(String[] args){
        System.out.println("SumEven Program");
        int sum = 0;
    //     for(int i = 1; i <= 20; i++){
    //         if(i % 2 == 0){
    //         sum = sum + (i);  
    //         }  
    //   }
        for(int i = 1; i <= 10; i++){
            sum = sum + (2 * i);
        }
        System.out.println("Sum of first 10 even numbers is: " + sum);

    }
}
