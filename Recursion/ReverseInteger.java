// Reversing an Integer 
import java.util.Scanner;
public class ReverseInteger {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Solution s1 = new Solution();
        System.out.println(s1.revNum(num));

    }
    
}

class Solution{
    public int revNum(int x){
        long rev = 0;
        while(x!=0){
            int lastDig = x%10;
            rev = (rev*10)+lastDig;
            x = x/10;
        }
        if(rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE){
            return 0;
        }
        
        
        else{
            return (int)rev;
        }
    }
}