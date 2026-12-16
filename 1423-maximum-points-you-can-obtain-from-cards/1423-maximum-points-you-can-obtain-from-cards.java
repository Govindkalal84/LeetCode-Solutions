class Solution {
    public int maxScore(int[] arr, int k) {


    int sum=0;
    int n=arr.length;
      for(int i=0;i<k;i++)
      {
          sum+=arr[i];
      }
      int max=sum;

      for(int i=0;i<k;i++)
      {
          sum-=arr[k-1-i];

          sum+=arr[n-1-i];
           
            max=Math.max(max,sum);
      }

  return max;
    }
}
