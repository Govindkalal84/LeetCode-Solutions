class Solution {
    public int[] dailyTemperatures(int[] arr) {

         Stack<Integer> st=new Stack<>();

         int n=arr.length;
         int[] arr2=new int[n];

         for(int i=0;i<arr.length;i++)
         {
            while(!st.isEmpty()&&arr[st.peek()]<arr[i])
            {
                 int idx=st.pop();
                 arr2[idx]=i-idx;
            }
            st.push(i);
         }
         return arr2;
    }
}