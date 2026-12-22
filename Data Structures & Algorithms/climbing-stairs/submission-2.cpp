class Solution {
public:
    int climbStairs(int n) {
        int num[50];
        for (int i = 1; i <= n; ++i) num[i] = 0;
        num[1] = 1; num[2] = 2;
        for (int i = 3; i <= n; ++i) num[i] = num[i-1] + num[i-2];
        return num[n];
    }
};
