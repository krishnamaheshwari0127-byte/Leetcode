class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        // Start at 1 because the first element is always unique
        int insertIndex = 1; 

        for (int i = 1; i < nums.length; i++) {
            // If the current element is different from the previous one,
            // it's a new unique element.
            if (nums[i] != nums[i - 1]) {
                nums[insertIndex] = nums[i];
                insertIndex++;
            }
        }

        // insertIndex represents the count of unique elements (k)
        return insertIndex;
    }
}