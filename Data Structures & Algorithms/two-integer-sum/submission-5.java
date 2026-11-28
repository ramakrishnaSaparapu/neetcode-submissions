class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        int[] temp=Arrays.copyOf(nums,nums.length);
        Arrays.sort(temp);
        while(i<j){
            if(temp[i]+temp[j]==target)
                break;
            else if(temp[i]+temp[j] < target)
                i++;
            else
                j--;
        }
        int k=0;
        int[] result=new int[2];
        while(k<nums.length){
            if(nums[k]==temp[i]){
                result[0]=(k);
                break;
            }
            else
                k++;
        }
        k=nums.length-1;
        while(k>=0){
            if(nums[k]==temp[j]){
                result[1]=(k);
                break;
            }
            else
                k--;
        }
        if(result[0] > result[1]){
            int t = result[0];
            result[0] = result[1];
            result[1] = t;
        }
        return result;
    }
}
