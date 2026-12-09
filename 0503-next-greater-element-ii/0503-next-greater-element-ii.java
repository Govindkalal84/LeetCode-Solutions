class Solution {
    public int[] nextGreaterElements(int[] arr) {

        int n=arr.length;

        int[] arr1=new int[n];

        Arrays.fill(arr1,-1);

        Stack<Integer> st=new Stack<>();

        for(int i=0;i<2*n;i++)
        {
            int idx=i%n;

            while(!st.isEmpty()&&arr[idx]>arr[st.peek()])

            {
                int a=st.pop();
                arr1[a]=arr[idx];
            }
            if(i<n)
            {
                st.push(idx);
            }
        }
        return arr1;
    }
}