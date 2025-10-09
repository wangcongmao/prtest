package demo;

import com.sun.deploy.panel.ITreeNode;

import java.util.Arrays;

public class feibonaq {

    public static void main(String[] args) {

        // dp[i][j]: 前 i 件物品放到容量为 j 的背包中的最大价值
        int[] nums = new int[]{1, 2, 5};
        int sum = Arrays.stream(nums).sum();
        if (sum % 2 == 1) {
            return;
        }

        // dp[i] 背包容量是i
        int[] dp = new int[sum/2+1];

        for (int i = 0; i < dp.length; i++) {
            if (i >= nums[0]) {
                dp[i] = nums[0];
            }
        }

        for (int i = 1; i < nums.length; i++) {

            for (int j = dp.length-1; j >= nums[i]; j++) {
                dp[j] = Math.max(dp[j], dp[j-nums[i]]+nums[i]);
            }

        }

        if (dp[dp.length-1] == sum/2) {
            return;
        }
        return;

    }


}
