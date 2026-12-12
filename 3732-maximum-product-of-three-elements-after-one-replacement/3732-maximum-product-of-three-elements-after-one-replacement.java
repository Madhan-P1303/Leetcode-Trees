class Solution {
    public long maxProduct(int[] nums) {
        long one=0;
        long two =0;
        for(int num:nums){
            int val=Math.abs(num);
            if(val>=one){
                two=one;
                one=val;
            }
            else if(val>=two){
                two=val;
            }
        }
        return one*two*100000;
    }
}