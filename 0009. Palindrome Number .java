class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int temp=x;
        if(x<0){
            return false;
        }
        while(temp!=0){
            int t=temp%10;
            rev=(rev*10)+t;
            temp/=10;
        }

        return (rev==x);
    }
}
