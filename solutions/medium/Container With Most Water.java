// Title: Container With Most Water
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/container-with-most-water/



             int n=height.length;
        int left=0,right=n-1;
        int maxArea=0;

        while(left<=right){
            int h=Math.min(height[left], height[right]);
            int w=right-left;
            int area=h*w;
            maxArea=Math.max(maxArea, area);
            if(height[left]  <  height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
