class Solution {
    public int[] nextGreaterElements(int[] arr) {

          Stack<Integer> st=new Stack<>();

         int n=arr.length;
        int[] arr2=new int[n];
         Arrays.fill(arr2,-1);

         for(int i=0;i<2*n;i++)
         {
            int idx=i%n;

            while(!st.isEmpty()&&arr[idx]>arr[st.peek()])
            {
                int a=st.pop();
                arr2[a]= arr[idx];
            }
            if(i<n)
            {
                st.push(idx);
            }
            
         }
         return arr2;
    }
}
