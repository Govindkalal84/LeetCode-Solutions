class Solution {
    public boolean isValid(String s) {



        Deque<Character> dq=new ArrayDeque<>();


        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);


            if(ch=='('||ch=='{'||ch=='[')
            {
                dq.push(ch);
            }
            else
            {
                if(dq.isEmpty())
                {
                    return false;
                }
                char top=dq.pop();
                  if(ch=='}'&&top!='{'||ch==']'&&top!='['||ch==')'&&top!='(')
                  {
                      return false;
                  }
            }

        }
        return dq.isEmpty();
        
    }
}