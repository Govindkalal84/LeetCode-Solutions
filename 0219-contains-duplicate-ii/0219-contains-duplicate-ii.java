class Solution {
    public boolean containsNearbyDuplicate(int[] arr, int k) {

        HashMap<Integer,Integer> map=new HashMap<>();

       int i=0;

       for(int j=0;j<arr.length;j++)
       {
        while(j-i>k)
        {
           map.remove(arr[i]);
           i++;
        }
         if(map.containsKey(arr[j]))
         {
            return true;
         }
         map.put(arr[j],map.getOrDefault(arr[j],0)+1);

       
    }
        return false;
}
}