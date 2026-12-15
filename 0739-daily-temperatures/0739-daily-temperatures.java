class Solution {
    public int[] dailyTemperatures(int[] arr) {

        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        
        int[] arr1=new int[n];
        
        for(int i=0;i<arr.length;i++)
        {
            while(!st.isEmpty()&&arr[i]>arr[st.peek()])
            {
                   int idx=st.pop();
                   arr1[idx]=i-idx;
            }
            st.push(i);
        }
         return arr1;
    }
}