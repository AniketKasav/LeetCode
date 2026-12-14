class Solution {
    public boolean isPalindrome(int n) {
        int rev=0;
		int temp=n;
		
	  while(n!=0){
		  if(n<0) return false;
		  rev=rev*10+n%10;
		  n/=10;
	  }
		
		return temp==rev;
    }
}