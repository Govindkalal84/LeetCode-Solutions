class Solution {
    public int minEatingSpeed(int[] arr, int h) {

        int i = 1;
        int j = 0;

        for (int k = 0; k < arr.length; k++) {
            j = Math.max(j, arr[k]);
        }

        int ans = j;

        while (i <= j) {
        long hours = 0;
            int mid = i + (j - i) / 2;

            for (int k = 0; k < arr.length; k++) {

                hours += ((long) arr[k] + mid - 1) / mid;
            }

                if(hours<=h)
                {
                    ans=mid;
                    j=mid-1;
                }
                else
                {
                    i=mid+1;
                }

            
        }
        return ans;
    }
}