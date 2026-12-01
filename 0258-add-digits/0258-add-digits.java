class Solution {
    public int addDigits(int num) {
       int a=num;
       boolean flag=true;
    while(flag){
      int sum=0;
       while(a!=0){
         int digit=a%10;
         sum+=digit;
         a/=10;
       }
        a=sum;
        if(a<10){
            flag=false;
            break;
        }
    }
     return a;
  }
}