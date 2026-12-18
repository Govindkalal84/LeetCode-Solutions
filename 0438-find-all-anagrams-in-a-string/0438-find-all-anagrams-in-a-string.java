class Solution {
    public List<Integer> findAnagrams(String s, String p) {

       int[] freq1=new int[128];
       int[] freq2=new int[128];
       int k=p.length();
       int n=s.length();
       List<Integer> list=new ArrayList<>();
       

         for(int i=0;i<p.length();i++)
         {
            char c=p.charAt(i);
            freq1[c]++;
         }
         int i=0;
        for(int j=0;j<s.length();j++)
        {
            char c1=s.charAt(j);
            freq2[c1]++;
            if(j-i+1>k)
            {
                char c2=s.charAt(i);
                freq2[c2]--;
                i++;
            }
            if(j-i+1==k)
            {
                if(Arrays.equals(freq1,freq2))
                {
                    list.add(i);
                }
            }
        }
        return list;
    }
}