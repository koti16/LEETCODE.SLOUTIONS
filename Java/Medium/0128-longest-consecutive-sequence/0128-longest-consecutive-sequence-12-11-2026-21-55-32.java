import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        // Step 1: Store all numbers
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Check each UNIQUE number
        for (int num : set) {

            // num is the beginning of a sequence
            if (!set.contains(num - 1)) {

                // Step 3: Count consecutive numbers
                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                // Step 4: Update maximum
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}