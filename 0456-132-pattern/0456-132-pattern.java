class Solution {
    public boolean find132pattern(int[] arr) {
      
           Stack<Integer> st=new Stack<>();      
            int second=Integer.MIN_VALUE;         
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]<second)
            {
                return true;
            }
            while(!st.isEmpty()&&st.peek()<arr[i])
            {
                second=st.pop();

            }
            st.push(arr[i]);
        }
        return false;
    }
}