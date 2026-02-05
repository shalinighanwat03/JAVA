import java.io.*;

public class SumNatNum {
    public static void main(String[]args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the num: ");
        int n=Integer.parseInt(br.readLine());
        int sum=0;
        int i=1;
        while(i<=n)   {
            sum+=i;
            i++;
        }
        System.out.println(sum);
    }
}
