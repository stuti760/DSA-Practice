class Solution {
    void getLPS(String s, int[] lps) {
        int pre = 0, suff = 1;
        int n = s.length();

        while (suff < n) {
            if (s.charAt(pre) == s.charAt(suff)) {
                lps[suff] = pre + 1;
                pre++;
                suff++;
            } else {
                if (pre == 0)
                    suff++;
                else
                    pre = lps[pre - 1];
            }
        }
    }

    void matchStr(String s, String temp, int[] lps, java.util.List<Integer> k) {
        int first = 0, second = 0;
        int n = s.length(), m = temp.length();

        while (first < n) {
            if (s.charAt(first) == temp.charAt(second)) {
                first++;
                second++;

                if (second == m) {
                    k.add(first - second);
                    second = lps[second - 1];
                }
            } else {
                if (second == 0)
                    first++;
                else
                    second = lps[second - 1];
            }
        }
    }

    public java.util.List<Integer> beautifulIndices(String s, String a, String b, int k) {
        java.util.List<Integer> A = new java.util.ArrayList<>();
        java.util.List<Integer> B = new java.util.ArrayList<>();

        int[] lps1 = new int[a.length()];
        int[] lps2 = new int[b.length()];

        getLPS(a, lps1);
        getLPS(b, lps2);

        matchStr(s, a, lps1, A);
        matchStr(s, b, lps2, B);

        java.util.List<Integer> ans = new java.util.ArrayList<>();

        for (int val : A) {
            int start = 0, end = B.size() - 1;

            while (start <= end) {
                int mid = start + (end - start) / 2;

                if (B.get(mid) >= val - k) {
                    if (B.get(mid) <= val + k) {
                        ans.add(val);
                        break;
                    }
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return ans;
    }
}