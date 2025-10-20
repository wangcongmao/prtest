package demo;

import cn.hutool.cache.impl.LRUCache;

import java.lang.annotation.ElementType;
import java.util.*;
import java.util.concurrent.*;
import java.util.prefs.BackingStoreException;

public class eg1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        int[] nums = new int[]{1,2,3};

        int left = 0;
        int right = nums.length - 1;

        // 123
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[right]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return;



    }

}
