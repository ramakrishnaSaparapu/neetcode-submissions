class Solution {
    public int missingNumber(int[] nums) {
        int total=0;
        for(int i=0;i<=nums.length;i++)
            total+=i;
        int result=0;
        for(int num:nums)
            result=result+num;

return total-result;

    }
}
