import java.io.*;
import java.util.*;

public class RightRotation {

    static void reverse(int[] arr , int l, int r){
        while(l < r){
            int t=arr[l];
            arr[l]=arr[r];
            arr[r]=t;
            l++;
            r--;
        }
    }

    static void rotateRight(int[] arr , int k){
        int n=arr.length;
        k=k % n;  //handle k>n

        reverse(arr, 0, n-1);// rotate array [5 4 3 2 1]
        reverse(arr, 0, k-1);//reverse only k [4 5 3 2 1]
        reverse(arr, k, n-1);//reverse rem [4 5 1 2 3]
    }
    public static void main(String[]args)throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        String[] parts = br.readLine().split(" ");

        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        
        int k = Integer.parseInt(br.readLine());

        rotateRight(arr , k);
        System.out.println("Write rotate array: "+ Arrays.toString(arr));
    }
}
