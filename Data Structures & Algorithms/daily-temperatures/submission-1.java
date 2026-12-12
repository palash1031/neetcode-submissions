class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        ans[n-1] = 0;
        int maxval = temperatures[n-1];

        for (int i = n-2; i >= 0; i--) {
            if (temperatures[i] < temperatures[i+1]) {
                ans[i] = 1;
            } else {
                if (temperatures[i] >= maxval) {
                    ans[i] = 0;
                } else {
                    int j = i+1;
                    while (temperatures[i] >= temperatures[j]) {
                        j += ans[j];
                    }
                    ans[i] = j-i;
                }
            }
            maxval = Math.max(maxval, temperatures[i]);
        }
        return ans;
    }
}