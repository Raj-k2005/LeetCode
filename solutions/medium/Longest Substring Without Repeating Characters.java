// Title: Longest Substring Without Repeating Characters
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/

        //     map.put(ch, right);
        //     maxLen=Math.max(maxLen, right-left+1);
        // }
        // return maxLen;

             Map<Character, Integer> map=new HashMap<>();
        int left=0;
        int maxLen=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);

            if(map.containsKey(ch)){
                left=Math.max(left, map.get(ch)+1);
            }
            map.put(ch, right);
            maxLen=Math.max(maxLen, right-left+1);
        }
        return maxLen;
    }
