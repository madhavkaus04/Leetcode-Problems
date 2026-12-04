class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int a=0,b=0,c1=0,c2=0;
        for(int n:nums){
            if(c1>0&&n==a) c1++;
            else if(c2>0&&n==b) c2++;
            else if(c1==0){
                a=n;
                c1=1;
            }else if(c2==0){
                b=n;
                c2=1;
            }else{
                c1--;
                c2--;
            }
        }
        c1=0;
        c2=0;
        for(int n:nums){
            if(n==a) c1++;
            else if(n==b) c2++;
        }
        List<Integer> res=new ArrayList<>();
        if(c1>nums.length/3) res.add(a);
        if(c2>nums.length/3) res.add(b);
        return res;  
    }
}