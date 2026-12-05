package Arrays;
import java.util.Scanner;

public class code2_sumofele {
    public static void main(String[]args){

        int [] arr = new int[5];

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Element of array: ");

        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.print("Array is: ");
        for(int num : arr){
            System.out.print(num + " ");
        }

        int count = 0;
        for(int i =0;i<arr.length;i++){
            count = count +arr[i];
        }
        System.out.println("");
        System.out.print("Count is: " + count);

    }
}
