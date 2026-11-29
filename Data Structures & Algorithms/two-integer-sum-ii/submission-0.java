class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0;
        int j=numbers.length-1;
        while(i<j){
            if(numbers[i]+numbers[j]==target)
                break;
            else if(numbers[i]+numbers[j] < target)
                i++;
            else
                j--;
        }
        int k=0;
        int[] result=new int[2];
        
            result[0] = numbers[i];
            result[1] = numbers[j];
        
        return result;
    }
}
