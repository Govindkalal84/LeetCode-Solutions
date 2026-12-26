class Solution {
    public boolean carPooling(int[][] trips, int capacity) {

            int[] arr=new int[100001];

            for(int i=0;i<trips.length;i++)
            {
                 int passengers=trips[i][0];
                 int from=trips[i][1];
                 int to=trips[i][2];

                 arr[from]+=passengers;
                 arr[to]-=passengers;
            }   
                  
                  int currentpassengers=0;
             for(int i=0;i<arr.length;i++)
             {
                   currentpassengers+=arr[i];
                   if(currentpassengers>capacity)
                   {
                         return false;
                   }
             }
             return true;
    }
}