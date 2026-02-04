import java.io.*;
import java.util.*;

public class MoveAllZerosEnd {

    static void moveZeros(int[] arr){
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] !=0){
                arr[index]=arr[i];
                index++;
            }
        }
        while(index<arr.length){
            arr[index]=0;
            index++;
        }
    }
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        String[] parts = br.readLine().split(" ");
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }

        moveZeros(arr);
        System.out.println(Arrays.toString(arr));
    }
}
