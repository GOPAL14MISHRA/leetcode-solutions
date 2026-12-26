class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(ans.size()>0 && ans.get(ans.size()-1)==bulbs.get(i)){
                ans.remove(ans.size()-1);
                continue;
            }
            ans.add(bulbs.get(i));
        }
        return ans;
    }
}