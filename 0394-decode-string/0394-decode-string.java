class Solution {
    public String decodeString(String s) {
        
        Stack<Integer> st=new Stack<>();
        Stack<String> st1=new Stack<>();

        String str="";
        int num=0;

        for(int i=0;i<s.length();i++)
        {
            char c1=s.charAt(i);

            if(Character.isDigit(c1))
            {
                num=num*10+(c1-'0');
            }
            else if(c1=='[')
            {
                  st.push(num);
                  st1.push(str); 
                  num=0;
                  str="";
            }
            else if(c1==']')
            {
                int count=st.pop();
                String prev=st1.pop();

                for(int j=0;j<count;j++)
                {
                    prev+=str;
                }
                   str=prev;
            }
            else
            {
                str=str+c1;
            }
        }
        return str;
    }
}