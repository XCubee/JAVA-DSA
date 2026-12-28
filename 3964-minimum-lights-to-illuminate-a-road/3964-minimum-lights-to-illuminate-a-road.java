class Solution {
    public int minLights(int[] lights) {
    int n = lights.length;
    int[] diff = new int[n + 1];
    for (int i = 0; i < n; i++) {
    int v = lights[i];
    if (v > 0) {
    int left = Math.max(0, i - v);
    int right = Math.min(n - 1, i + v);
    diff[left]++;
    diff[right + 1]--;
    }
    }
    boolean[] visible = new boolean[n];
    int covering = 0;
    for (int i = 0; i < n; i++) {
    covering += diff[i];
    visible[i] = covering > 0;
    }
    int answer = 0;
    int i = 0;
    while (i < n) {
    if (visible[i]) {
    i++;
    } else {
    answer++;
    i += 3;
    }
    }
    return answer;
    }
    }
