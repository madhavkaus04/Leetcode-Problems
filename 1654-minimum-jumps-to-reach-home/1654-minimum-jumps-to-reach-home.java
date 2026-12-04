class Solution {
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        Set<Integer> set=new HashSet<>();
        for(int num:forbidden) set.add(num);
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{0,0,0});
        Set<String> visited=new HashSet<>();
        visited.add("0,0");
        int limit=6000;
        while(!q.isEmpty()){
            int[] curr=q.poll();
            int pos=curr[0],steps=curr[1],back=curr[2];
            if(pos==x) return steps;
            int next=pos+a;
            if(next<=limit&&!set.contains(next)&&!visited.contains(next+",0")){
                visited.add(next+",0");
                q.offer(new int[]{next,steps+1,0});
            }
            next=pos-b;
            if(back==0&&next>=0&&!set.contains(next)&&!visited.contains(next+",1")){
                visited.add(next+",1");
                q.offer(new int[]{next,steps+1,1});
            }
        }
        return -1; 
    }
}