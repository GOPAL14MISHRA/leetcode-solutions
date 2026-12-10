class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = operations.length;
        int m = nums.length;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<m;i++){
            mpp.put(nums[i],i);
        }
        for (int i = 0; i < n; i++) {
           int oldval=operations[i][0];
           int newval=operations[i][1];

           int index=mpp.get(oldval);
           nums[index]=newval;
           mpp.remove(oldval);
           mpp.put(newval,index);
        }
        return nums;
    }
}