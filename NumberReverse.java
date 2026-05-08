/*
Reverse number without using String
Example: input= 45678  output=87654
 */
public class NumberReverse {
    public static void main(String[] args) {
        long l = 232090987;
        long reverse=0;
        while(l!=0){
            reverse=reverse * 10 + (l%10);
            l /= 10;
        }
        System.out.println(reverse);
    }
}
