// Title: Ransom Note
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/ransom-note/

        // }
        // for(char c:ransomNote.toCharArray()){
        //     if(count[c-'a']==0){
        //         return false;
        //     }
        //     count[c-'a']--;
        // }
        // return true;
          int[] count=new int[26];
        for(char c:magazine.toCharArray()){
            count[c-'a']++;
        }
        for(char c:ransomNote.toCharArray()){
            if(count[c-'a']==0){
                return false;
            }
            count[c-'a']--;
        }
        return true;
    }
