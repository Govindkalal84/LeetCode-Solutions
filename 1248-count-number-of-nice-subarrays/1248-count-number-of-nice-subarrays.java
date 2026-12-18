class Solution {

    public int numberOfSubarrays(int[] arr, int k) {
       return ntg(arr,k)-ntg(arr,k-1);
    }

    static int ntg(int[] arr, int k) {

        if (k < 0) {
            return 0;
        }
        int i = 0;
        int max = 0;
        int count=0;
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] % 2 != 0) {
                count++;
            }
            while (count > k) {
                if (arr[i] % 2 != 0) {
                    count--;
                }
                i++;
            }
            max+=(j - i + 1);
        }
        return max;
    }
}