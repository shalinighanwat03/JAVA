import java.io.*;

public class SumOfArray {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int [] arr = new int[n];

        String[] parts = br.readLine().split(" ");
        
        for(int i = 0; i< n;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum = sum + arr[i];
        }

        System.out.println("Sum Of all elements in array is : "+ sum);
    }
}
