class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character,Integer> map=new HashMap<>();

        for(int i=0;i<s.length();i++)
        {
            char c1=s.charAt(i);

            map.put(c1,map.getOrDefault(c1,0)+1);
        }
        for(int i=0;i<s.length();i++)
        {

             char c1=s.charAt(i);
            if(map.get(c1)==1)
            {
                return i;
            }
        }
        return -1;
    }
}