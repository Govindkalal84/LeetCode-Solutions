class Solution {
    public int maxSubarrayLength(int[] arr, int k) {
     
        HashMap<Integer,Integer> map=new HashMap<>();

     int i=0;
     int count=0;
     int max=0;
          
     for(int j=0;j<arr.length;j++)
     {
              map.put(arr[j],map.getOrDefault(arr[j],0)+1);
            while(map.get(arr[j])>k)
            {
                
                 map.put(arr[i],map.getOrDefault(arr[i],0)-1);
                i++;
            }
              max=Math.max(max,j-i+1);
     }
      return max;
    }
}