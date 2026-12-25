// Title: Majority Element
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/majority-element/

        // return cand;


        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > nums.length / 2) {
                return num;
            }
        }

        return -1;
    }
}
