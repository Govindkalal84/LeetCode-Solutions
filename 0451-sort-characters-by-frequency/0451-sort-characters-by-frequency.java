class Solution {
    public String frequencySort(String s) {
        
       HashMap<Character,Integer> map=new HashMap<>();

       for(int i=0;i<s.length();i++)
       {
            char c=s.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
       }
         PriorityQueue<Character> pq=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));

         for(char key:map.keySet())
         {
            pq.add(key);
         }
         StringBuilder stb=new StringBuilder();

         while(!pq.isEmpty())
         {
            char c3=pq.poll();
            for(int i=0;i<map.get(c3);i++)
            {

               stb.append(c3);
            }
         }
         return stb.toString();
    }
}