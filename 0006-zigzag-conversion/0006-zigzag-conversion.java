class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 || numRows>s.length()){
            return s;
        }
        StringBuilder[] rows=new StringBuilder[s.length()];
        int curr=0;
        int step=1;
        for(int i=0;i<rows.length;i++){
            rows[i]=new StringBuilder();
        }
        for(char ch:s.toCharArray()){
            rows[curr].append(ch);
            if(curr==0) step=1;
            else if(curr==numRows-1) step=-1;
            curr+=step;
        }
        StringBuilder result=new StringBuilder();
        for(int i=0;i<rows.length;i++)
            result.append(rows[i]);
        return result.toString();
    }
}