class Solution {
    public boolean checkSubarraySum(int[] arr, int k) {

        HashMap<Integer,Integer> map=new HashMap<>();

        int sum=0;
        map.put(0,-1);

        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];

            int res=sum%k;

            if(map.containsKey(res))
            {
                if(i-map.get(res)>=2)
                {

                return true;
                }
            }
            else
            {
                 map.put(res,i);
            }

        }
            return false;


    }
}