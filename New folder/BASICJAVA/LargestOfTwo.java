import java.io.*;

public class LargestOfTwo {
   public static void main(String[]args)throws IOException{
    BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("Enter input 1: ");
    int num1=Integer.parseInt(br.readLine());
    System.out.print("Enter input 2: ");
    int num2=Integer.parseInt(br.readLine());

    if (num1>num2){
        System.out.print(num1 + " is greater then " + num2);
    }else{
        System.out.print(num2 + " is greater then " + num1);
    }
   } 
}
