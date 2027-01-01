// Title: Sort Colors
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/sort-colors/

        while(mid<=high){
            if(nums[mid]==0){
                nums[mid]=nums[low];
                nums[low]=0;
                mid++;
                low++;
            }
            else if(nums[mid]==1){mid++;}
            else{
                nums[mid]=nums[high];
        int rs=nums.length;
        int n=rs;
        int low=0,mid=0,high=n-1;
        // }
        //     }
                nums[high]=2;
                high--;
            }
        }
    }
}
