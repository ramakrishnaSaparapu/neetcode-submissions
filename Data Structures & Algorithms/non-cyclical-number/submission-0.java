class Solution {
    public boolean isHappy(int n) {
        int slow=n, fast=sumofSqaures(n);
        while(slow!=fast){
            fast=sumofSqaures(fast);
            fast=sumofSqaures(fast);
            slow=sumofSqaures(slow);
        }
        return fast==1;
    }
        private int sumofSqaures(int n){
            int output=0;
        while(n!=0){
            output+=(n%10)*(n%10);
            n/=10;
        }
        return output;
        }
    
}
