class Solution {
    public int[] nextGreaterElements(int[] arr1) {
          
          int n=arr1.length;

          int[] arr2=new int[n];
          Arrays.fill(arr2,-1);
          Stack<Integer> st=new Stack<>();

          for(int i=0;i<2*n;i++)
          {
            int idx=i%n;

            while(!st.isEmpty()&&arr1[idx]>arr1[st.peek()])
            {
                int a=st.pop();
                arr2[a]=arr1[idx];
            }
            if(i<n)
            {
                st.push(idx);
            }

          }

         return arr2;
    }
}
