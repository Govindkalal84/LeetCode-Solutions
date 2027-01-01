class Solution {
    public int[] nextGreaterElement(int[] arr1, int[] arr2) {
        
        HashMap<Integer,Integer> map=new HashMap<>();
        Stack<Integer> st=new Stack<>();

         for(int i=0;i<arr2.length;i++)
         {
            while(!st.isEmpty()&&st.peek()<arr2[i])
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
           for(int i=0;i<arr3.length;i++)
           {
               arr3[i]=map.get(arr1[i]);
           }
           return arr3;
    }
}