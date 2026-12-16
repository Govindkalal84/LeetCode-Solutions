class Solution {
    public int maxSatisfied(int[] arr, int[] arr1, int k) {

      int total=0;
        for(int i=0;i<arr1.length;i++)
        {
            if(arr1[i]==0)
            {

            total+=arr[i];
            }
        }


        int sum=0;
        int i=0;
        int max=0;

        for(int j=0;j<arr1.length;j++)
        {
            if(arr1[j]==1)
            {
                sum+=arr[j];
            }
            if(j-i+1>k)
            {
                if(arr1[i]==1)
                {
                    sum-=arr[i];
                }
                i++;

            }
              if(j-i+1==k)
              {
               max= Math.max(max,sum);
              }
        }
    return total+max;
    }
}
