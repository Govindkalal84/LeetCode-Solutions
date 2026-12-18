class Solution {
    public int numSubarraysWithSum(int[] arr, int goal) {
        return ntg(arr,goal)-ntg(arr,goal-1);

    }
static int ntg(int[] arr,int goal)
{
      if (goal < 0) {
            return 0;
        }
        int i=0;
        int sum=0;
        int count=0;
        for(int j=0;j<arr.length;j++)
        {
            sum+=arr[j];

            while(sum>goal)
            {
                sum-=arr[i];
            i++;
            }
          count+=(j-i+1);
        }
   return  count;
    }
}