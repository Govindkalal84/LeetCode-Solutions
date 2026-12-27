class Solution {
    public int[] searchRange(int[] arr, int target) {


       int first=ntg(arr,target);
       int last=ntg2(arr,target);

           return new int[]{first,last};

    }
        static int ntg(int[] arr,int target)
        {
            int ans=-1;
           
           int i=0;
           int j=arr.length-1;

           int[]  arr2=new int[10001];

           while(i<=j)
           {
            int mid=i+(j-i)/2;
             if(arr[mid]==target)
             {
                   ans=mid;
                   j=mid-1;
             }
             else if(arr[mid]>target)
             {
                  j=mid-1;
             }
             else
             {
                i=mid+1;
             }

           }
        return ans;
    }
    static int ntg2(int[] arr,int target)
    {
        int i=0;
        int j=arr.length-1;
         int ans=-1;

         while(i<=j)
         {
            int mid=i+(j-i)/2;

            if(arr[mid]==target)
            {
                ans=mid;
                i=mid+1;
            }
            else if(arr[mid]>target)
            {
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