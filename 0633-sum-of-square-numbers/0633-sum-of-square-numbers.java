class Solution {
    public boolean judgeSquareSum(int c) {
        for(long a=0;a*a<=c;a++){
            long b=c-a*a;
            long left=0;
            long right=b;
            while(left<=right){
                long mid=left+(right-left)/2;
                if(mid*mid==b)
                    return true;
                else if(mid*mid<b)
                    left=mid+1;
                else
                 right=mid-1;    
            }
        }
        return false;
    }
}