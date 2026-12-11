class Solution {
    public int[] dailyTemperatures(int[] arr) {

        int n=arr.length;
        int[] arr2=new int[n];

        Stack<Integer> st=new Stack<>();

        for(int i=0;i<arr.length;i++)
        {
            while(!st.isEmpty()&&arr[i]>arr[st.peek()])
            {
            int idx=st.pop();
            arr2[idx]=i-idx;
            }
            st.push(i);
        } 
        return arr2;
    }
}