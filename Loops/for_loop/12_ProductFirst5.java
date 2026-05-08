/*
Product of first 5 numbers
*/

class ProductFirst5{
    public static void main(String[] args){
        System.out.println("ProductFirst5 Program");
        int product = 1;
        for(int i = 1; i <= 5; i++){
            product = product * i;
        }
        System.out.println("Product of first 5 numbers is: " + product);
    }
}
