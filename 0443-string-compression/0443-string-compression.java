class Solution {
    public int compress(char[] chars) {
        if(chars.length==0) return 0;
        String res="";
        char current=chars[0];
        int count=1;
        for(int i=1;i<chars.length;i++){
            if(chars[i]==current) count++;
            else{
                res+=current;
                if(count!=1) res+=count;
                current=chars[i];
                count=1;
            }
        }
        res+=current;
        if(count!=1) res+=count;
        for(int i=0;i<res.length();i++) chars[i]=res.charAt(i);
        return res.length();
    }
}