import java.io.*;
import java.util.*;

//using HEAP
public class kthsmallestHeap {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int [] arr=new int[n];
        String[] parts = br.readLine().split(" ");

        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }

        int k = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b-a);

        for(int num:arr){
            maxHeap.add(num);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
        }

        System.out.println(maxHeap.peek());

        
    }
}
