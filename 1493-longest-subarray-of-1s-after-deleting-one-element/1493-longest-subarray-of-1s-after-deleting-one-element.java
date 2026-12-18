class Solution {
    public int longestSubarray(int[] arr) {

       int i=0;
       int count=0;
       int max=0;
       for(int j=0;j<arr.length;j++)
       {
          if(arr[j]==0)
          {
            count++;
          }
          while(count>1)
          {
                 if(arr[i]==0)
                 {
                    count--;
                 }
                 i++;
          }
             max=Math.max(max,j-i);
       }
       return max;
    }
}