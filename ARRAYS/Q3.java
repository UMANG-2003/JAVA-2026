class Solution {
    public int findKthLargest(int[] nums, int k) {
        int max = nums[0];
        int min = nums[0];
        for (int n : nums) {
            if (n > max)
                max = n;
            else if (n < min)
                min = n;
        }

        int[] freq = new int[max - min + 1];
        for (int n : nums) {
            freq[n - min]++;
        }

        int temp = 0;
        for (int i = freq.length - 1; i >= 0; i--) {
            temp += freq[i];
            if (temp >= k) {
                return i + min; 
            }
        }
        return -1;
    }
}