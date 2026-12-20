class Solution {
    public int numberOfSubstrings(String s) {

       int[] freq= new int[3];
       int n=s.length();


      int i=0;
      int count=0;
        for(int j=0;j<s.length();j++)
        {
            char c=s.charAt(j);
               freq[c-'a']++;
              while(freq[0]>0&&freq[1]>0&&freq[2]>0)
              {
                  count+=(n-j);
                  char c2=s.charAt(i);
                    freq[c2-'a']--;
                    i++;
              }
        }
       
     return count;
        
    }
}