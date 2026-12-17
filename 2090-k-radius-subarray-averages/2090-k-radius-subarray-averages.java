class Solution {
    public int[] getAverages(int[] arr, int k) {

        int n=arr.length;
        int[] arr1=new int[n] ;
        Arrays.fill(arr1,-1);      
        int size=2*k+1; 
        long sum=0;
        int i=0;
        for(int j=0;j<arr.length;j++)
        {
            sum+=arr[j];

            if(j-i+1>size)
            {
                sum-=arr[i];
                i++;
            }
            if(j-i+1==size)
            {
                   int cen=j-k;
                   arr1[cen]=(int)(sum/size);
            }
        }
        return arr1;
    }
}