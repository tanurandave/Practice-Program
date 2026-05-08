/*
Print even numbers (1–20)   using division operator

*/

class EvenDivision{
    public static void main(String[] args){
    
        System.out.println("Even numbers from 1 to 20 are : ");

        for(int i=1; i<=20; i++){
            if((i / 2)*2 == i){
                System.out.println(i + " is an even number.");
            }
        }

    }
}
