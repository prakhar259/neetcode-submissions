class Solution {
    public int maxArea(int[] heights) {

        int area = Integer.MIN_VALUE;

        int left =0 ;
        int right = heights.length -1;

        while(right > left){
            int height = Math.min(heights[left],heights[right]);
            int newArea =  height * (right - left);
            area = Math.max(area, newArea);
            if(heights[left] > heights[right]){
                right --;
            }
        
            else{
                left++;
            }
        }
        return area;
    }
}
