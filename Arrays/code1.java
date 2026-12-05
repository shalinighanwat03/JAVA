package Arrays;

public class code1 {

    public static void main(String[]args){

        int [] arr = new int[5];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        System.out.println(arr);
        System.out.println(arr.length);

        //Array traversal
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        //enhanced for loop
        for (int num : arr){
            System.out.print(num + " ");
        }
    }
}
