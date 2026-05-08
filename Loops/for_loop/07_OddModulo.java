/*
Print odd number (1-10)using % operator

*/

class OddModulo{
    public static void main(String[] args){
        System.out.println("Odd numbers from 1 to 10:");
        for(int i =1; i<=10; i++){
            if(i % 2 != 0){
                System.out.println(i);
            }
        }
    }
}
