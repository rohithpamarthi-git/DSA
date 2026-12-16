class Solution {
    public int returnToBoundaryCount(int[] nums) {
       int n=nums.length;
      int[] pre=new int[n];
      pre[0]=nums[0];
      for(int i=1;i<n;i++)
      {
        pre[i]=nums[i]+pre[i-1];
      }
      int count=0;
      for(int num:pre)
      {
        if(num==0)
        {
            count++;
        }
      }
      return count;

    }
}