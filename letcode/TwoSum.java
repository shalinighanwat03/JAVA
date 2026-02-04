import java.util.*;

public class TwoSum {

    public static int[] TwoSum(int[] nums , int target){
       
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i<nums.length; i++){
            int diff = target - nums[i];

            if(map.containsKey(diff)){
                return new int[]{map.get(diff) , i};
            }
            map.put(nums[i] , i);
        }
        return new int[]{};
    }
    
    public static int[] twoSumBruteForce(int [] nums , int target){
        for(int i=0;i<=nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i] + nums[j ]== target){
                    return new int [] {i,j};
                }
            }
        }
        return new int[]{};
    }
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();

        int [] nums = new int[n];

        System.out.println("Enter the " + n + "elements");
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }

        System.out.print("Enter target : ");
        int target = sc.nextInt();

        //int [] result = TwoSum(nums , target);

        int [] result = twoSumBruteForce(nums , target);

        System.out.println("output indices are : " + Arrays.toString(result));
         if (result.length == 2) {
            System.out.println("Values: " + nums[result[0]] + " + " + nums[result[1]] + " = " + target);
        } else {
            System.out.println("No valid pair found.");
        }
    }
}
