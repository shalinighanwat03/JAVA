import java.io.*;

public class Sum {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter input 1: ");
        int num1 = Integer.parseInt(br.readLine());
        System.out.print("Enter input 2: ");
        int num2 =Integer.parseInt(br.readLine());
        System.out.println(num1+num2);
    }
}
