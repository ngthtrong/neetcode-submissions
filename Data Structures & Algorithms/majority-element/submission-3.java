class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int rs = 0;
        for (int num : nums) {
            if (count == 0)
                rs = num;
            if (rs == num)
                count++;
            else
                count--;
        }
        return rs;
    }
}