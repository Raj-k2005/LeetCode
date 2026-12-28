// Title: Move Zeroes
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/move-zeroes/

        //         nums[left]=temp;
        //         left++;
        //     }
        // }

        int n=nums.length;
        int left=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
            int temp=nums[i];
            nums[i]=nums[left];
            nums[left]=temp;
            left++;
            }
        }

        }

    }

