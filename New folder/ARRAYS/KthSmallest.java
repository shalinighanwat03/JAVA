import java.io.*;
import java.util.*;
//using SORTING
public class KthSmallest {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int [] arr=new int[n];
        String[] parts = br.readLine().split(" ");

        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }

        int k = Integer.parseInt(br.readLine());

        Arrays.sort(arr);
        System.out.println(arr[k-1]);
    }
}
