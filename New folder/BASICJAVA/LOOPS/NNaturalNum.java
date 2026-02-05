import java.io.*;

public class NNaturalNum {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the Number: ");
        int n = Integer.parseInt(br.readLine());
        int i=1;
        while(i<=n) {
            System.out.println(i);
            i++;
        }
    }
}
