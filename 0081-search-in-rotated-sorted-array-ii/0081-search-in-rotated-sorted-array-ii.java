class Solution {
    public boolean search(int[] arr, int target) {

          int i=0;
          int j=arr.length-1;

          while(i<=j)
          {
              int mid=i+(j-i)/2;

              if(arr[mid]==target)
              {
                return true;
              }
              if(arr[i]==arr[mid]&&arr[j]==arr[mid])
              {
                 i++;
                 j--;
                 continue;
              }

              if(arr[i]<=arr[mid])
              {

                if(target>=arr[i]&&arr[mid]>target)
                {
                    j=mid-1;
                }
                else
                {
                    i=mid+1;
                }
              }
              else
              {
                if(target>arr[mid]&&target<=arr[j])
                {
                    i=mid+1;
                }
                else
                {
                    j=mid-1;
                }
              }

          }

          return false;
    }
}