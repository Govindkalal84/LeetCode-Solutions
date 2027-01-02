class Solution {
    public String removeKdigits(String num, int k) {
       Stack<Character> st=new Stack<>();

       for(int i=0;i<num.length();i++)
       {
        char c= num.charAt(i);
           while(!st.isEmpty()&&k>0&&st.peek()>c)
           {
                  st.pop();
                  k--;
           }
           st.push(c);  
       }
         while(k>0)
         {
            st.pop();
            k--;
         }
            StringBuilder stb=new StringBuilder();
            while(!st.isEmpty())
            {
                stb.append(st.pop());
            }
               stb.reverse();
               int i=0;
               while(i<stb.length()&&stb.charAt(i)=='0')
               {
                i++;
               }
                String ans=stb.substring(i);

            return  ans.isEmpty()?"0":ans;
    }
}
