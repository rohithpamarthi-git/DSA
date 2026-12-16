class Solution {
    public int pivotIndex(int[] nums) {
        /* int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            
            if (leftSum == rightSum) {
                return i; 
            }
            
            leftSum += nums[i];
        }

        return -1; */
      int n=nums.length;
      int[] pre=new int[n];
      pre[0]=nums[0];
      for(int i=1;i<n;i++)
      {
        pre[i]=nums[i]+pre[i-1];
      }
      int[] suf=new int[n];
      suf[n-1]=nums[n-1];
      for(int i=n-2;i>=0;i--)
      {
        suf[i]=nums[i]+suf[i+1];
      }
      for(int i=0;i<n;i++)
      {
        if(pre[i]==suf[i])
        {
            return i;
        }
      }
      return -1;
    }
}