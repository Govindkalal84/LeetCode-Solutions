class Solution {
    public int minDays(int[] arr, int m, int k) {


        int i=1;
        int j=0;


        for(int t=0;t<arr.length;t++)
        {
            j=Math.max(j,arr[t]);
        }
        int ans=-1;
        while(i<=j)
        {
            int mid=i+(j-i)/2;

            int count=0;
            int flower =0;

            for(int t=0;t<arr.length;t++)
            {
                if(arr[t]<=mid)
                {
                    flower++;

                    if(flower==k)
                    {
                        count++;
                        flower=0;
                    }
                }
                else
                {
                    flower=0;
                }
            }
                if(count>=m)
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