class Solution {
    public long maximumSubarraySum(int[] arr, int k) {

        int i=0;
        long sum=0;
        long max=0;
        long count=0;
          int[] freq=new int[100001];

        for(int j=0;j<arr.length;j++)
        {
            sum+=arr[j];
            if(freq[arr[j]]==0)
            {
                count++;
            }
             freq[arr[j]]++;

            if(j-i+1>k)
            {
                sum-=arr[i];
                freq[arr[i]]--;
                if(freq[arr[i]]==0)
                {
          count--;
                }
                i++;
            }
            if(j-i+1==k)
            {
                if(count==k)
                {

                max=Math.max(max,sum);
                }
            }
        }
        
return max;
        
    }
}