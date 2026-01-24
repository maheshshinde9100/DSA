// https://leetcode.com/problems/monotonic-array/
/*An array is monotonic if it is either monotone increasing or monotone decreasing.
An array nums is monotone increasing if for all i <= j, nums[i] <= nums[j]. An array nums is monotone decreasing if for all i <= j, nums[i] >= nums[j].
Given an integer array nums, return true if the given array is monotonic, or false otherwise.
Example 1:
Input: nums = [1,2,2,3]
Output: true
Example 2:
Input: nums = [6,5,4,4]
Output: true
  */
class Easy1 {
    public boolean isMonotonic(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        boolean inc = true;
        boolean dec = true;
        for (int i = 0; i < nums.length; i++) {
            if(!stack.isEmpty()) {
                if(nums[i] > nums[stack.peek()]) {
                    dec = false;   
                }
                if(nums[i] < nums[stack.peek()]) {
                    inc = false;
                }
            }
            stack.push(i);
        }
        return inc || dec;
    }
}
