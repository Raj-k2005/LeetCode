// Title: Kth Smallest Element in a Sorted Matrix
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/

                        count++;
                    }
                }
            }
                    if (matrix[i][j] <= mid) {

            if (count < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
}

