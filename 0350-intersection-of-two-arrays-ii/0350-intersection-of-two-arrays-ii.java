class Solution {
    public int[] intersect(int[] arr1, int[] arr2) {

        HashMap<Integer, Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();

        for(int i=0;i<arr1.length;i++)
        {
            map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
        }
        
        for(int i=0;i<arr2.length;i++)
        {
            if(map.containsKey(arr2[i]))
            {
                list.add(arr2[i]);
                map.put(arr2[i],map.getOrDefault(arr2[i],0)-1);
                
                if(map.get(arr2[i])==0)
                {
                   map.remove(arr2[i]);
                }

            }
        }
        int[] arr3=new int[list.size()];

        for(int i=0;i<list.size();i++)
        {
            arr3[i]=list.get(i);
        }
        return arr3;

    }
}