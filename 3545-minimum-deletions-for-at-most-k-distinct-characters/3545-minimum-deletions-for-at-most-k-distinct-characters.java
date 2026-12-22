class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character ,Integer>hm=new HashMap<>();
        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int distinct=hm.size();
        if(distinct<=k)
        {
            return 0;
        }
        ArrayList<Integer>l=new ArrayList<>(hm.values());
        Collections.sort(l);
        int remove=distinct-k;
        int ans=0;
        for(int i=0;i<remove;i++){
            ans+=l.get(i);
        }
        return ans;
    }
}
