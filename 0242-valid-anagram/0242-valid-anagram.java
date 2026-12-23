class Solution {
    public boolean isAnagram(String s, String t) {

         HashMap<Character,Integer> map=new HashMap<>();

         if(s.length()!=t.length())
         {
            return false;
         }

         for(int i=0;i<s.length();i++)
         {
            char c1=s.charAt(i);
            map.put(c1,map.getOrDefault(c1,0)+1);
         }
         for(int i=0;i<t.length();i++)
         {
            char c2=t.charAt(i);
             if(map.containsKey(c2))
             {
                map.put(c2,map.getOrDefault(c2,0)-1);

                if(map.get(c2)==0)
                {
                    map.remove(c2);
                }
             }
             else
             {
                return false;
             }
         }
         return true;
    }
}