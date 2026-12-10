
public class LeetCode278 {

    // Simulates the API provided by LeetCode
    static int firstBad = 4;

    public static boolean isBadVersion(int version) {
        return version >= firstBad;
    }

    public static int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        int n = 5;

        int result = firstBadVersion(n);

        System.out.println("Total Versions: " + n);
        System.out.println("First Bad Version: " + result);
    }
}
