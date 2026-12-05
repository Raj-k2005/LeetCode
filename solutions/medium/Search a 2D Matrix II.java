// Title: Search a 2D Matrix II
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/search-a-2d-matrix-ii/

        int r=0,c=n-1;

        while(r<m && c>=0){
            if(matrix[r][c]==target){
                return true;
            }
            else if(matrix[r][c]>target){
                c-=1;
            }
            else{
                r+=1;
            }
        }
        return false;
    }
}
