import java.io.*;

public class SecondSmallest {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int [] arr = new int[n];
        String[] parts = br.readLine().split(" ");

        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        int smaller=Integer.MAX_VALUE;
        int secondSmallest=Integer.MAX_VALUE;

        //{10,20,30,40}=>20
        for(int i =0;i<arr.length;i++){
            if(arr[i]<smaller){
                secondSmallest=smaller;
                smaller=arr[i];
            }else if(arr[i]<secondSmallest && arr[i] != smaller){
                secondSmallest=arr[i];
            }
        }
        if(secondSmallest == Integer.MAX_VALUE){
            System.out.println("No second smallest");
        }else{
            System.out.println(secondSmallest);
        }
    }
}
