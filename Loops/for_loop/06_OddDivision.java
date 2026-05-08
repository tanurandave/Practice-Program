/*
Print odd numbers (1–20 )using division operator
*/

class OddDivision{
    public static void main(String[] args){
        System.out.println("Odd numbers from 1 to 20:");
        for(int i=1; i<=20; i++){
            if((i / 2)*2 != i){
                System.out.println(i + " is an odd number.");
            }
        }
    }
}
