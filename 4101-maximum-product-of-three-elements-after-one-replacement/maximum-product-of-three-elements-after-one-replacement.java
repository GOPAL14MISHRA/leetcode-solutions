class Solution {
    public long maxProduct(int[] nums) {
        long largest=Long.MIN_VALUE;
        long secondLargest=Long.MIN_VALUE;

        long smallest=Long.MAX_VALUE;
        long secondSmallest=Long.MAX_VALUE;
        for(int num:nums){
            if(num>largest){
                secondLargest=largest;
                largest=num;
            }
            else if( num>secondLargest){
               secondLargest=num;
            }

            if(num<smallest){
                secondSmallest=smallest;
                smallest=num;
            }else if( num<secondSmallest){
                secondSmallest=num;
            }
        }
        long pair=Math.max(largest*secondLargest,smallest*secondSmallest);
        return Math.max(pair,Math.abs(largest*smallest))*100000;
    }
}