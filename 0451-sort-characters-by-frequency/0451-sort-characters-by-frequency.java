class Solution {
    public String frequencySort(String s) {
        
      HashMap<Character,Integer> map=new HashMap<>();

      StringBuilder stb=new StringBuilder();

      for(int i=0;i<s.length();i++)
      {
         char c1=s.charAt(i);

          map.put(c1,map.getOrDefault(c1,0)+1);
      } 
          PriorityQueue<Character> pq=new PriorityQueue<>((a,b)-> map.get(b)-map.get(a));
             for(char c:map.keySet())
             {
                 pq.add(c);
             }

             while(!pq.isEmpty())
             {
                 char c1=pq.poll();
         for(int i=0;i<map.get(c1);i++)
         {
                stb.append(c1);
         }
             }
              return stb.toString();
    }
}