class Solution {
    public List<List<String>> groupAnagrams(String[] str) {

          HashMap<String,List<String>>map=new HashMap<>();

            for(int i=0;i<str.length;i++)
            {
                char[] arr=str[i].toCharArray();
                Arrays.sort(arr);

                String s=new String(arr);
                if(!map.containsKey(s))
                {
                    map.put(s,new ArrayList<>());
                }
                 map.get(s).add(str[i]);

            }
            return new ArrayList<>(map.values());
        }
    
}