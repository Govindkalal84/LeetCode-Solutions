class Solution {
    public boolean isPalindrome(String s) {
       
       int i=0;
       int j=s.length()-1;

       while(i<j)
       {

        while(i<j&&!Character.isLetterOrDigit(s.charAt(j)))
        {
            j--;
        }
        while(i<j&&!Character.isLetterOrDigit(s.charAt(i)))
        {
            i++;
        }
              char c1=Character.toUpperCase(s.charAt(i));
              char c2=Character.toUpperCase(s.charAt(j));
              if(c1!=c2)
              {
                return false;
              }
              i++;
              j--;
       }
       return true;
    }
}