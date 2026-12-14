class Solution {
    public int divide(int dividend, int divisor) {
        // Only overflow case: -2^31 / -1 = 2^31
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean negative = (dividend < 0) != (divisor < 0);

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long quotient = 0;
        while (a >= b) {
            int shift = 0;
            // Find the largest shift such that (b << shift) <= a
            while (a >= (b << (shift + 1))) {
                shift++;
            }
            a -= b << shift;
            quotient += 1L << shift;
        }

        return (int) (negative ? -quotient : quotient);
    }
}