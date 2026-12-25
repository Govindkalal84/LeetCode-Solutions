class Solution {
    public int subarraysDivByK(int[] arr, int k) 
    { 
          HashMap<Integer,Integer> map=new HashMap<>();

           map.put(0,1);
           int sum=0;
           int count=0;
          for(int i=0;i<arr.length;i++)
          {
             sum+=arr[i];
            int res=sum%k;
            if(res<0)
            {
                res+=k;
            }
            
            if(map.containsKey(res))
            {
                count+=map.get(res);
            }
            map.put(res,map.getOrDefault(res,0)+1);
          }
          return count;
    }
}