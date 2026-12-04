class Solution {
    public int[] movesToStamp(String stamp, String target) {
        int m=stamp.length(),n=target.length();
        char[] t=target.toCharArray();
        boolean[] visited=new boolean[n];
        List<Integer> res=new ArrayList<>();
        boolean changed=true;
        while(changed){
            changed=false;
            for(int i=0;i<=n-m;i++){
                if(visited[i]) continue;
                boolean match=true,replace=false;
                for(int j=0;j<m;j++){
                    if(t[i+j]!='?'&&t[i+j]!=stamp.charAt(j)){
                        match=false;
                        break;
                    }
                    if(t[i+j]!='?') replace=true;
                }
                if(match&&replace){
                    visited[i]=true;
                    changed=true;
                    res.add(i);
                    for(int j=0;j<m;j++) t[i+j]='?';
                }
            }
        }
        for(char c:t) if(c!='?') return new int[0];
        int[] ans=new int[res.size()];
        for(int i=0;i<res.size();i++) ans[i]=res.get(res.size()-1-i);
        return ans;  
    }
}