class Solution {
    public int maxArea(int[] heights) {
        if (heights == null || heights.length == 0)
        return 0;

        int l=0,r=heights.length-1;
        int leftMax=heights[l],rightMax=heights[r],res=0;
        while(l<r){
            
            res=Math.max(res,Math.min(heights[l],heights[r])*(r-l));
            if(heights[l] <= heights[r]){
                l++;
                
            }
            else{
                r--;
                
            }
        }
        return res;
    }
}
