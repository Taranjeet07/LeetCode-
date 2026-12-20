class Solution {
    public int maxArea(int[] height) {
        int l=0,r=height.length-1;
        int maxwater=0;

        while(l<r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            int area=h*w;
            maxwater=Math.max(area,maxwater);
            if(height[l]>height[r]){
                r--;

            }
            else{
                l++;
            }
        }
        return maxwater;

        
    }
}