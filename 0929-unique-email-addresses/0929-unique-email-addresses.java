class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set=new HashSet<>();
        for(String email:emails){
            int at=email.indexOf('@');
            String local=email.substring(0,at);
            String domain=email.substring(at);
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<local.length();i++){
                char ch=local.charAt(i);
                if(ch=='+') break;
                if(ch=='.') continue;
                sb.append(ch);
            }
            String newMail=sb.toString()+domain;
            set.add(newMail);
        }
        return set.size();
    }
}