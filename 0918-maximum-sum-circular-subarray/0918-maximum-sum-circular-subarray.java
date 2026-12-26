class Solution {
    public int maxSubarraySumCircular(int[] arr) {
      int n=arr.length;

      int sum=arr[0];
      int max=arr[0];
      int maxkad=arr[0];

      int min=arr[0];
      int minkad=arr[0];

      for(int i=1;i<arr.length;i++)
      {
         sum+=arr[i];

         max=Math.max(arr[i],arr[i]+max);
          maxkad=Math.max(maxkad,max);

          min=Math.min(arr[i],min+arr[i]);
          minkad=Math.min(minkad,min);
      }

          if(maxkad<0)
          {
            return maxkad;
          }


      

          return Math.max(maxkad,sum-minkad);
    }
}