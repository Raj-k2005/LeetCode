// Title: Max Consecutive Ones
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/max-consecutive-ones/

        // return Math.max(max_count, current_count);

        int max_count=0;
        int cur_count=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(nums[i]==1){cur_count++;}
            else{
                max_count=Math.max(max_count,cur_count);
                cur_count=0;
            }
        }
        return Math.max(max_count,cur_count);
    }
}
