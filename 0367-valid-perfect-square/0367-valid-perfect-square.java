class Solution {
    public boolean isPerfectSquare(int n) {

        int i=1;
        int j=n;

        while(i<=j)
        {
            int mid=i+(j-i)/2;

            long square=(long)mid*mid;

            if(square==n)
            {
                return true;
            }
            else if(square<n)
            {
                i=mid+1;
            }
            else
            {
                j=mid-1;
            }
        }
        return false;
    }
}