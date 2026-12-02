// Date:1-12-2026
// problem title: 1201. Ugly Number III
// Problem link:https://leetcode.com/problems/ugly-number-iii/description/?envType=daily-question&envId=2026-12-01

public class UglyNumberIII {


    // Approach 1: Using a min heap to store the ugly numbers and generate the next ugly number by multiplying the current ugly number with a, b, and c. This approach has a time complexity of O(n log n) and space complexity of O(n).
    class Solution {

        long ab, ac, bc, abc;

        // Find GCD using Euclidean Algorithm
        long gcd(long a, long b) {
            if (b == 0) {1202. Smallest String With Swaps
                return a;
            }

            return gcd(b, a % b);
        }

        // Find LCM
        long lcm(long a, long b) {
            return (a / gcd(a, b)) * b;
        }

        // Count numbers divisible by at least one of a, b, c
        long countUglyNo(long n, int a, int b, int c) {

            long count = n / a + n / b + n / c;

            count -= n / ab;
            count -= n / bc;
            count -= n / ac;

            count += n / abc;

            return count;
        }

        public int nthUglyNumber(int n, int a, int b, int c) {

            ab = lcm(a, b);
            bc = lcm(b, c);
            ac = lcm(a, c);

            abc = lcm(ab, c);

            long l = 1;
            long r = 2000000000L;

            long result = 0;

            while (l <= r) {

                long mid = l + (r - l) / 2;

                if (countUglyNo(mid, a, b, c) >= n) {

                    result = mid;
                    r = mid - 1;

                } else {

                    l = mid + 1;
                }
            }

            return (int) result;
        }
    }

    public static void main(String[] args) {
        Solution solution = new UglyNumberIII().new Solution();
        System.out.println(solution.nthUglyNumber(3, 2, 3, 5));
        System.out.println(solution.nthUglyNumber(4, 2, 3, 4));
        System.out.println(solution.nthUglyNumber(5, 2, 11, 13));
        System.out.println(solution.nthUglyNumber(1000000000, 2, 217983653, 336916467));
    }
}
