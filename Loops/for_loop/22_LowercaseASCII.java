/*

Print All Lower case character ASCII value
ASCII value of a character can be found by typecasting the character to int. For example, (int)'a' will give you the ASCII value of 'a'.
Expected Output:
LowercaseASCII Program

*/

class LowercaseASCII{
    public static void main(String[] args){
        System.out.println("LowercaseASCII Program");
        for(char ch = 'a'; ch <= 'z'; ch++){
            System.out.println(ch + " : " + (int)ch);
        }
        
    }
}
