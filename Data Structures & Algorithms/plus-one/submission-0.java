class Solution {
    public int[] plusOne(int[] digits) {
        int j = digits.length-1;
        while (j >=0) {
            if(digits[j]<9){
                digits[j]++;
                return digits;
            }
            digits[j]=0;
            j--;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
