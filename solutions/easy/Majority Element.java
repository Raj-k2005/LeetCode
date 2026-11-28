// Title: Majority Element
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/majority-element/

        //     else{
        //         count--;
        //     }
        // }
        // return cand;

        
        for(int i=0;i<nums.length;i++){
            if(count==0){
                cand=nums[i];
            }
            if(cand==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        return cand;
    }
