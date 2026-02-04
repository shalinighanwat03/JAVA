import java.io.*;

public class MaxElement {
    
    public static void main(String[]args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int [] arr = new int[n];

        String[] parts = br.readLine().split(" ");

        for(int i = 0 ;i<n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }

        int max = arr[0];
        for(int i =1; i< arr.length;i++){
            if(arr[i] > max){
                max=arr[i];
            }
        }
        System.out.println("max number is : " +max);
    }
}
