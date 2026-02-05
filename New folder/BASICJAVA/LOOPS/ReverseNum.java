import java.io.*;

public class ReverseNum {
    public static void main(String[]args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the Number; ");
        int num = Integer.parseInt(br.readLine());  //136
        int revNum=0;

        while(num!=0){
            int rem=num%10;   //6
            revNum=(revNum*10)+rem;
            num=num/10;
            // System.out.print(rem);
        }
        System.out.println(revNum);
    }    
}
