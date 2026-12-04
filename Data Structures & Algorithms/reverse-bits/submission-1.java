class Solution {
    public int reverseBits(int n) {
         int output = 0;
       for(int i=0;i<32;i++){
        int bit=(n>>i)&1;
        output+=(bit<<(31-i));
       }
       return output;
    }
}
