class Solution {
    public int evalRPN(String[] arr) {

          Stack<Integer> st=new Stack<>();

          for(int i=0;i<arr.length;i++)
          {
              String s=arr[i];

              if(s.equals("*")||s.equals("/")||s.equals("+")||
                 s.equals("-"))
                 {
                    int ans=0;
                    int a=st.pop();
                    int b=st.pop();


                    if(s.equals("*"))
                    {
                        ans=a*b;
                    }
                    else if(s.equals("-"))
                    {
                        ans=b-a;
                    }
                    else if(s.equals("/"))
                    {
                        ans=b/a;
                    }
                    else if(s.equals("+"))
                    {
                        ans=a+b;
                    }
                      st.push(ans);
                 }
                 else
                 {
                    st.push(Integer.parseInt(s));
                 }
                
          } 
          return st.peek();
    }
}