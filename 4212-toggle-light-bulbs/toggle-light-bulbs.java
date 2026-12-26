class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set=new HashSet<>();
        for(Integer bulb:bulbs){
           if(!set.add(bulb)){
            set.remove(bulb);
           }
        }
        List<Integer> ans=new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
    }
}