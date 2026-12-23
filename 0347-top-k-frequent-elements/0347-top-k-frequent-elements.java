class Solution {
    public int[] topKFrequent(int[] arr, int k) {

           HashMap<Integer,Integer> map=new HashMap<>();

           for(int i=0;i<arr.length;i++)
           {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
           }
             PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
            
            for(int key:map.keySet())
            {
                pq.add(key);
            }
            int[] arr2=new int[k];

            for(int i=0;i<k;i++)
            {
                arr2[i]=pq.poll();
            }
         
           return arr2;
    }
}