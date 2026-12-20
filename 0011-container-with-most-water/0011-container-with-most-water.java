class Solution {
    public int maxArea(int[] arr) {

        int i=0;
        int j=arr.length-1;
        int max=0;
       while(i<j)
       {

        int width=Math.min(arr[i],arr[j]);
        int height=(j-i);
        int area=width*height;
        max=Math.max(max,area);

        if(arr[i]<arr[j])
        {
            i++;
        }
        else
        {
            j--;
        }
         
       }
       return max;
    }
}