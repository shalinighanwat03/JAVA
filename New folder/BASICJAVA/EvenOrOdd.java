import java.io.*;

public class EvenOrOdd {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter number: ");
        int num =Integer.parseInt(br.readLine());
        if(num % 2 ==0){
            System.out.println("the numer is even");
        }else{
            System.out.print("the numver is odd");
        }
    }
}
