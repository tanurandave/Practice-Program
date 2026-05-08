/*
Product of first 5 odd numbers
1*3*5*7*9 = 945
*/

class ProductOdd{
    public static void main(String[] args){
        System.out.println("ProductOdd Program");
        int product = 1;
       
        // for(int i=1; i<=9; i+=2){
        //     product *= i;
        // } 
        for(int i=1; i<=5; i++){
            product *= (2*i - 1);
        }  
        System.out.println("Product of first 5 odd numbers is: " + product);
    }
}
