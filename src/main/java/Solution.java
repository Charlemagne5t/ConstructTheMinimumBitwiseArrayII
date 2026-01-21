import java.util.List;

class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] res = new int[nums.size()];
        for (int i = 0; i < res.length; i++) {
            int x = nums.get(i);

            for (int j = 0; j < 32; j++) {
                if ((x & (1 << j)) == 0) {
                    if (j == 0) {
                        res[i] = -1;
                    } else {
                        res[i] = x ^ (1 << (j - 1));
                    }
                    break;
                }
            }
        }

        return res;
    }
}