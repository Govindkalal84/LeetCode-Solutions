class Solution {
    public int shipWithinDays(int[] arr, int days) {
         
         int i=0;
         int j=0;

         for(int k=0;k<arr.length;k++)
         {
              i=Math.max(i,arr[k]);
              j+=arr[k];
         }
         int ans=j;

         while(i<=j)
         {
            int mid=i+(j-i)/2;
              int sum=0;
              int count=1;

              for(int k=0;k<arr.length;k++)
              {               
               if(sum+arr[k]<=mid)
               {
                   sum+=arr[k];
               }
               else
               {
                   count++;
                   sum=arr[k];
               }
               }
               if(count<=days)
               {
                  ans=mid;
                  j=mid-1;
               }
               else
               {
                i=mid+1;
               }

         }
       
        return ans;
    }
}