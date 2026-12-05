package Patterns.SlidingWindow;

//leetcode 209 : minimum size subarray sum

public class MinimumSizeSubArraySum {
    public static void main(String[] args) {
        int[] arr = new int[]{
          2,3,1,2,4,3  
        };
        int target = 7;
        //expected output : 2    //---> [4,3] (length of the subarray)
        System.out.println(minSizeSubArrSum(arr, target));
    }
    static int minSizeSubArrSum(int[] arr,int target){ // sum>=target
        int j = 0;
        int i = 0;
        int currentSum = 0;
        int minLengh = Integer.MAX_VALUE;
        while(j<arr.length){
            currentSum+=arr[j];
            if(currentSum >= target){
                minLengh = Math.min(minLengh, j-i+1 );
                currentSum -= arr[i];
                i++;
            }
            j++;
        }

        if(minLengh==Integer.MAX_VALUE){
            return 0;
        }

        return minLengh; 
    }
}
