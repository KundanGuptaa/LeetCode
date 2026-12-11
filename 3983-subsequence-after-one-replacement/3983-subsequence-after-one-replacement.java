class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n= s.length();
        int m=t.length();
        if(n>m){
            return false;
        }
        int[] pref=new int[n];
        Arrays.fill(pref,-1);
        int j=0;
        for(int i=0;i<n && j<m;j++){
            if(s.charAt(i)==t.charAt(j)){
                pref[i]=j;
                i++;
            }
        }
        int[] stuff=new int[n];
        Arrays.fill(stuff,-1);
        j=m-1;
        for(int i=n-1;i>=0 && j>=0;j--){
            if(s.charAt(i)==t.charAt(j)){
                stuff[i]=j;
                i--;
            }
        }
        for(int i=0;i<n;i++){
            int leftEnd=(i==0)?-1:pref[i-1];
            if(i>0 && leftEnd==-1){
                continue;
            }
            int rightStart=(i==n-1)?m:stuff[i+1];
            if(i<n-1 && rightStart==-1){
                continue;
            }
            if(leftEnd+1<rightStart){
                return true;
            }
        }
        return false;
    }
}