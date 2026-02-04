import java.io.*;
import java.util.*;

public class LeftRotate {

    static void reverse(int[]arr, int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    static void rotateLeft(int[] arr , int k){
        int n = arr.length;
        k=k%n;

        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
        reverse(arr, 0,n-1);
    }
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n= Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        String[] parts = br.readLine().split(" ");
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int k = Integer.parseInt(br.readLine());
        rotateLeft(arr,k);
        System.out.println("The left rotation array is : "+Arrays.toString(arr));
    }
}
