public class ValidPalindrome{
    public static boolean isPalindrome(String s)
    {
        int i= 0;
        int j = s.length()-1;

        while(i<j){
            char left = s.charAt(i);
            char right = s.charAt(j);
            if(!Character.isLetterOrDigit(left)){
                i = i+1;
                continue;
            }
            if(!Character.isLetterOrDigit(right)){
                j=j-1;
                continue;
            }
            if(Character.toLowerCase(left)!=Character.toLowerCase(right)){
                return false;
            }
            i = i+1;
            j = j-1;
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("race a car"));
    }
}
