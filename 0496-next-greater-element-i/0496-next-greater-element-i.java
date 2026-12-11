class Solution {
    public int[] nextGreaterElement(int[] arr1, int[] arr2) {

        Stack<Integer> st=new Stack<>();
        HashMap<Integer,Integer> map=new HashMap<>();


        for(int i=0;i<arr2.length;i++)
        {
            while(!st.isEmpty()&&arr2[i]>st.peek())
            {
                int a=st.pop();
                map.put(a,arr2[i]);
            }
            st.push(arr2[i]);
        }

            while(!st.isEmpty())
            {
                map.put(st.pop(),-1);
            }

                int[] arr3=new int[arr1.length];

                for(int i=0;i<arr1.length;i++)
                {
                    arr3[i]=map.get(arr1[i]);
                }
            
           return arr3;    
    }
}