class Solution {
    //[1,2,3,4]
    // s
    //.      e
    // s = 4
    // e = 1
    public void rev(int[] nums, int start, int end)
    {
        while(start<=end)
        {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start = start+1;
            end = end-1;
        }
    }

    public void rotate(int[] nums, int k)   //T : O(N)
    {                                       //S : O(1)
        // [1 2 3 4 5 6 7]
        // -------- ------
        // [7 6 5 4 3 2 1]
        //  5 6 7 1 2 3 4

        //n = 7
        //k = 14
        int n = nums.length;
        if(k % n == 0)
        {
            return;
        }

        k = k % n;

        rev(nums, 0, nums.length-1);
        rev(nums, 0, k-1);
        rev(nums, k, nums.length-1);
    }
}