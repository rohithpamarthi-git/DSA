class Solution {
    public int largestAltitude(int[] gain) {
        int[] arr=new int[1+gain.length];
        arr[0]=0;
        for(int i=1;i<arr.length;i++)
        {
            arr[i]=arr[i-1]+gain[i-1];
        }
        int max=0;
        for(int j=0;j<arr.length;j++)
        {
            if(arr[j]>max)
            {
                max=arr[j];
            }
        }
        return max;
    }
}