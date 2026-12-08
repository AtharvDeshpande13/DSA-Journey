// Reversing an Array using Recursion
import java.util.Scanner;
public class reverseArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter The numbr of elemens in array : ");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements : ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        reverse(arr,0);

        for(int i : arr){
            System.out.println(i+" ");
        }

    }   
    static void reverse(int[] arr, int x){
            if(x>=arr.length/2){
                return;
            }
            
                int temp = arr[x];
                arr[x] = arr[arr.length-1-x];
                arr[arr.length-1-x] = temp;
                reverse(arr,x+1);

            
            

        } 
}

