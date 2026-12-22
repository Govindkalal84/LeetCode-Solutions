class Solution {
    public boolean containsNearbyDuplicate(int[] arr, int k) {

           Set<Integer> set=new HashSet<>();

       int i=0;
       
        for(int j=0;j<arr.length;j++)
        {
       if(j-i>k)
       {
            set.remove(arr[i]);
            i++;
       }
           if(set.contains(arr[j]))
           {
              return true;
           }
         set.add(arr[j]);
        }
        return false;
}
}