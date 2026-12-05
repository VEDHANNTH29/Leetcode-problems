class Solution {
    public int subtractProductAndSum(int n) {
        int multi=1;
        int sum=0;
        while(n!=0){
            int digit=n%10;
            multi*=digit;
            sum+=digit;
            n=n/10;
        }
        int res=multi-sum;
        return res;
    }
}