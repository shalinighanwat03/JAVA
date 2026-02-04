import java.io.*;

public class CountEvenNum {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int [] arr = new int[n];

        String [] parts = br.readLine().split(" ");
        for(int i = 0; i < n ; i++){
            arr[i] = Integer.parseInt(parts[i]);
        }
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }
        System.out.println("Count of even numbers is : " + count);
    }
}
