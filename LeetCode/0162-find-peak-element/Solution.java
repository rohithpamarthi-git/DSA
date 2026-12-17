class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;

        
        if (n == 1) {
            return 0;
        }

        
        if (nums[0] > nums[1]) {
            return 0;
        }
        if (nums[n - 1] > nums[n - 2]) {
            return n - 1;
        }
        int l = 0;
        int r = l + 1;

        while (r < n - 1) {
            if (nums[r] > nums[l] && nums[r] > nums[r + 1]) {
                return r;
            }
            l++;
            r++;
        }

        return -1;
    }
}