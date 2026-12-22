class Solution {
public:
    int rob(vector<int>& nums) {
        int n = nums.size();
        if (n == 0) return 0;
        if (n == 1) return nums[0];
        if (n == 2) return max(nums[0], nums[1]);

        int total[105];

        // Case 1: Rob from house 0 to n - 2 (exclude the last house)
        total[0] = nums[0];
        total[1] = max(nums[0], nums[1]);
        for (int i = 2; i < n - 1; ++i) {
            total[i] = max(total[i - 1], total[i - 2] + nums[i]);
        }
        int max1 = total[n - 2];

        // Case 2: Rob from house 1 to n - 1 (exclude the first house)
        total[1] = nums[1];
        total[2] = max(nums[1], nums[2]);
        for (int i = 3; i < n; ++i) {
            total[i] = max(total[i - 1], total[i - 2] + nums[i]);
        }
        int max2 = total[n - 1];

        return max(max1, max2);
    }
};