class Solution {
    public boolean isPerfectSquare(int num) {
        long l=1;
        long h=num;
        while(l<=h){
            long mid=(l+h)/2;
            long sq=mid*mid;
            if(sq==num){
                return true;
            }
            else if(sq<num){
                l=mid+1;
            }
            else h=mid-1;
        }
        return false;
    }
}