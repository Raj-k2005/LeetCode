// Title: Split Array Largest Sum
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/split-array-largest-sum/

            int sum=0;
            int pieces=1;
            for(int num : nums){
                if(sum + num > mid){
                    sum=num;
                    pieces++;
                }
                else{
                    sum+=num;
                }
            }
            if(pieces>k){
                start=mid+1;
            }
            else{
                end=mid;
            }
        }
        return end;
    }
