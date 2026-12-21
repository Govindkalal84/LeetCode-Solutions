class Solution {
    public boolean backspaceCompare(String s, String t) {

       StringBuilder stb1=new StringBuilder();
       StringBuilder stb2=new StringBuilder();


       for(int i=0;i<s.length();i++)
       {
           char c1=s.charAt(i);
           if(c1=='#')
           {
            if(stb1.length()>0)
            {
                stb1.deleteCharAt(stb1.length()-1);
            }
           }
            else
            {
                stb1.append(c1);
            }
           
       }
       for(int i=0;i<t.length();i++)
       {
           char c1=t.charAt(i);
           if(c1=='#')
           {
            if(stb2.length()>0)
            {
                stb2.deleteCharAt(stb2.length()-1);
            }
           }
           else
           {
              stb2.append(c1);
           }
       }
        return stb1.toString().equals(stb2.toString());
    }
}