class Solution {
    public String removeDuplicateLetters(String s) {

        Stack<Character> st=new Stack<>();


        int[] freq=new int[128];
        boolean[] visted=new boolean[128];

        for(int i=0;i<s.length();i++)
        {
            char c1=s.charAt(i);
              freq[c1]++;
        }

        for(int i=0;i<s.length();i++)
        {
            char c2=s.charAt(i);

            freq[c2]--;
            if(visted[c2])
            {
                continue;
            }
            while(!st.isEmpty()&&st.peek()>c2&&freq[st.peek()]>0)
            {
                char remove=st.pop();
                visted[remove]=false;

            }
            st.push(c2);
            visted[c2]=true;
        }
        StringBuilder stb=new StringBuilder();

        while(!st.isEmpty())
        {
            stb.append(st.pop());
        }
        
        return stb.reverse().toString();
    }
}