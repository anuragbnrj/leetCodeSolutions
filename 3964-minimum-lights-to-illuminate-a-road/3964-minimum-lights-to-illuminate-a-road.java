class Solution {
    public int minLights(int[] lights) {
        int size = lights.length;
        int[] csum = new int[size + 1];

        for (int i = 0; i < size; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(size, i + v + 1);

                csum[left] += 1;
                csum[right] -= 1;
            }

        }

        for (int i = 1; i < size; i++) {
            csum[i] = csum[i - 1] + csum[i];
        }
        System.out.println(Arrays.toString(csum));

        int currStreak = 0;
        int ans = 0;
        for (int i = 0; i < size; i++) {
            if (csum[i] == 0) {
                currStreak += 1;
                if (currStreak == 3) {
                    ans += 1;
                    currStreak = 0;
                }
            } else {
                if (currStreak > 0) {
                    ans += 1;
                }
                currStreak = 0;
            }
        }
        if (currStreak > 0) {
            ans += 1;
        }

        return ans;
    }
}