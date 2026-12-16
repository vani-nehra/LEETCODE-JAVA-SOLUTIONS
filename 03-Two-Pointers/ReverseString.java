public class ReverseString
{
    public static void isReverse(char[] s) {
    int i = 0;
    int j = s.length - 1;
    char temp;
    while(i<j){
        temp = s[i];
        s[i] = s[j];
        s[j] = temp;

        i = i + 1;
        j = j - 1;
    }
 }

public static void main(String a[]){
    char[] s = {'h' ,'e' , 'l' , 'l' , 'o'};
    isReverse(s);
    System.out.println(s);
}
}