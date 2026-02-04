import java.io.*;
import java.util.*;

public class ReverseArray {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int [] arr = new int[n];

        String[] parts = br.readLine().split(" ");

        for(int i = 0;i<n;i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        int start=0;
        int end=arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
        System.out.println("arr is : "+ Arrays.toString(arr));
    }
}
