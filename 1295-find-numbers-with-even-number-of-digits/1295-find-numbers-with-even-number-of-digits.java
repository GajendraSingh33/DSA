class Solution {
    public int findNumbers(int[] nums) {
        // int evenCount = 0;

        // for(int num : nums){
        //     int len = String.valueOf(num).length();
            
        //     if(len % 2 == 0){
        //         evenCount += 1;
        //     }
        // }
        // return evenCount;

        int count = 0;

        for(int num : nums){
            if((num >= 10 && num <= 99) || (num >= 1000 && num <= 9999) ||(num ==100000)){
                count ++;
            }
        }                               // 1 <= nums.length <= 500  &   1 <= nums[i] <= 105
        return count;
    }
}