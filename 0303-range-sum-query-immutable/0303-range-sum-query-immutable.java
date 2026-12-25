class NumArray {

  int[] arr1;
    public NumArray(int[] arr) {
     int n=arr.length;
      arr1=new int[n];
      int sum=0;
      for(int i=0;i<arr.length;i++)
      {
        sum+=arr[i];
        arr1[i]=sum;
      }
         
    }
    
    public int sumRange(int left, int right) {

        if(left==0)
        {
          return  arr1[right];
        }
        return arr1[right]-arr1[left-1];
        
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */