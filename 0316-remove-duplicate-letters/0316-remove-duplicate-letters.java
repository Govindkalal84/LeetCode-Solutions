class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> st=new Stack<>();

           int[] freq=new int[128];
            boolean[] visited=new boolean[128];

           for(int i=0;i<s.length();i++)
           {
                char c=s.charAt(i);
                freq[c]++;
           }

         for(int i=0;i<s.length();i++)
         {
              char c=s.charAt(i);
                  freq[c]--;
                   if(visited[c])
                   {
                       continue;
                   }
              while(!st.isEmpty()&&st.peek()>c&&freq[st.peek()]>0)
              {
                  char removed =st.pop();
                   visited[removed]=false;
              }
              st.push(c);
                visited[c]=true;
         }
           StringBuilder stb=new StringBuilder();
             while(!st.isEmpty())
             {
                 stb.append(st.pop());
             }
             
            return stb.reverse().toString();
    }
}