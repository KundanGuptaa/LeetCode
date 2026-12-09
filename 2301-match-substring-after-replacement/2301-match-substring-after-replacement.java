class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=s.length();
        int m=sub.length();
        if(m>n){
            return false;
        }
        boolean[][] canReplace =new boolean[128][128];
        for(int c=0;c<128;c++){
            canReplace[c][c]=true;
        }
        for(char[] map: mappings){
            canReplace[map[0]][map[1]]=true;
        }
        for(int i=0;i<=n-m;i++){
            boolean matched=true;
            for(int j=0;j<m;j++){
                if(!canReplace[sub.charAt(j)][s.charAt(i+j)]){
                    matched=false;
                }
            }
            if(matched){
                return true;
            }
        }
        return false;
    }
}