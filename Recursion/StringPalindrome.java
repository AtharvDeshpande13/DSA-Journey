// Check weather the string is Palindrome or not using ecursion
import java.util.Scanner;
public class StringPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String  : ");
        String str = sc.nextLine();
        System.out.println(check(str, 0, str.length()-1));
    }

    public static boolean check(String str, int i, int j){
        if(i>=str.length()/2){
            return true;
        }
        if(str.charAt(i)!=str.charAt(j)){
            return false;
        }
        return check(str,i+1,j-1);
    }
}
