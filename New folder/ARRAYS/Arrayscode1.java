import java.io.*;

public class Arrayscode1 {
    
    public static void main(String[]args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        //size of array
        //Reads a line (string) and converts it to integer.
        int n = Integer.parseInt(br.readLine());

        //creates an integer array with size n
        int [] arr = new int[n];

        //readLine() reads entire line as String, so we must split it.
        String [] parts = br.readLine().split(" ");

        //Loop through input values and convert them to integers
        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        //Prints all array elements.
        for(int i = 0 ;i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}


