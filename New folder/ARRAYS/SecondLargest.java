import java.io.*;

public class SecondLargest {
  public static void main(String[]args)throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int n = Integer.parseInt(br.readLine());
    int [] arr = new int[n];

    String [] parts = br.readLine().split(" ");

    for(int i = 0; i< n;i++){
        arr[i] = Integer.parseInt(parts[i]);
    }
    int largest = Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            secondLargest=largest;
            largest=arr[i];
        }else if(arr[i] > secondLargest && arr[i] != largest){
            secondLargest=arr[i];
        }
    }
    if(secondLargest == Integer.MIN_VALUE){
        System.out.println("No second largets value");
    }else{
        System.out.println(secondLargest);
    }
  }  
}


// Input	        Output
// [5]	            No second largest
// [7, 7, 7]	    No second largest
// [5, 10]	        5
