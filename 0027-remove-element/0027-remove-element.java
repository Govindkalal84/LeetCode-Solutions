class Solution {
    public int removeElement(int[] arr, int k) {

      int i=0;
      for(int j=0;j<arr.length;j++)
      {
        if(arr[j]!=k)
        {
           arr[i]=arr[j];
        i++;
        }
      }
      return i;
}
}