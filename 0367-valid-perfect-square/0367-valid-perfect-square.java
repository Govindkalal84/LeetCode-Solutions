class Solution {
    public boolean isPerfectSquare(int n) {

          int i=1;
          int j=n;
          

          while(i<=j)
          {
             int mid=i+(j-i)/2;

             long sq=(long)mid*mid;

             if(sq==n)
             {
                return true;
             }
             else if(sq>n)
             {
                 j=mid-1;
             }
             else
             {
                i=mid+1;
             }

          }
 return false;
    }
}