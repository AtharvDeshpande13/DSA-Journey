// Weather the number is Prime or Not Using Recursion
import java.util.Scanner;
public class primeOrNot{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        Solution s1 = new Solution();
        System.out.println(s1.Prime(x));
    }
}

class Solution{
    public String Prime(int x){
        int count = 0;
        for(int i=1; i*i<=x; i++){
            if(x%i==0){
                count ++;
                if((x/i)!=i){
                    count++;
                }
            }
        }
        if(count == 2){
            return "Prime";
        }
        else{
            return "Not Prime";
        }
    }
}