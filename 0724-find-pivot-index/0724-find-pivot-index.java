class Solution {
    public int pivotIndex(int[] arr) {

      int total=0;
      for(int i=0;i<arr.length;i++)
      {
         total+=arr[i];
      }

        int sum=0;
        int left=0;
      for(int i=0;i<arr.length;i++)

      {
        sum+=arr[i];
        if(left==total-arr[i]-left)
        {
        return i;
        }
        left+=arr[i];
      }
      return -1;
    }
}