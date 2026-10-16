import java.util.*;

class Solution {
    static final int MOD = 1_000_000_007;

    class SegmentTree {
        long[] sum, sq, lazy;
        int n;

        SegmentTree(int n) {
            this.n = n;
            sum = new long[4 * n];
            sq = new long[4 * n];
            lazy = new long[4 * n];
        }

        void apply(int node, int l, int r, long delta) {
            long len = r - l + 1L;
            delta %= MOD;

            sq[node] = (sq[node]
                    + 2L * delta % MOD * sum[node] % MOD
                    + delta * delta % MOD * len % MOD) % MOD;

            sum[node] = (sum[node] + delta * len) % MOD;
            lazy[node] = (lazy[node] + delta) % MOD;
        }

        void push(int node, int l, int r) {
            if (lazy[node] == 0 || l == r) {
                return;
            }

            int mid = (l + r) / 2;
            long delta = lazy[node];

            apply(node * 2, l, mid, delta);
            apply(node * 2 + 1, mid + 1, r, delta);

            lazy[node] = 0;
        }

        void update(int node, int l, int r, int ql, int qr) {
            if (ql > r || qr < l) {
                return;
            }

            if (ql <= l && r <= qr) {
                apply(node, l, r, 1);
                return;
            }

            push(node, l, r);

            int mid = (l + r) / 2;

            update(node * 2, l, mid, ql, qr);
            update(node * 2 + 1, mid + 1, r, ql, qr);

            sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
            sq[node] = (sq[node * 2] + sq[node * 2 + 1]) % MOD;
        }

        void update(int l, int r) {
            if (l <= r) {
                update(1, 0, n - 1, l, r);
            }
        }

        long getSquareSum() {
            return sq[1];
        }
    }

    public int sumCounts(int[] nums) {
        int n = nums.length;
        SegmentTree tree = new SegmentTree(n);
        HashMap<Integer, Integer> last = new HashMap<>();

        long res = 0;

        for (int i = 0; i < n; i++) {
            int prev = last.getOrDefault(nums[i], -1);

            tree.update(prev + 1, i);

            res = (res + tree.getSquareSum()) % MOD;

            last.put(nums[i], i);
        }

        return (int) res;
    }
}