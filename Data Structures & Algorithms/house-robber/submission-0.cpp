class Solution {
public:
    int rob(vector<int>& nums) {
        int total[105];
        for (int i = 0; i <= 100; ++i) total[i] = 0;
        int ans = 0;
        for (int i = 0; i < nums.size(); ++i){
            if (i <= 1) total[i] = nums[i];
            else {
                int mx = 0;
                for (int j = i-2; j >= 0; --j){
                    mx = max(mx, total[j]);
                }
                total[i] = mx + nums[i];
            }
            ans = max(ans, total[i]);
        }
        return ans;
    }
};
