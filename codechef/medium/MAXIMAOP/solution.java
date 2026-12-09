import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] suffix = new int[n + 2];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                suffix[x]++;
            }

            for (int i = n - 1; i >= 1; i--) {
                suffix[i] = suffix[i] + suffix[i + 1];
            }

            int[] frequency = new int[n + 1];

            for (int i = 0; i < m; i++) {
                int x = sc.nextInt();
                frequency[x]++;
            }

            int[] power = new int[m];

            int index = 0;

            for (int i = n; i >= 1; i--) {

                for (int j = 0; j < frequency[i]; j++) {

                    power[index] = i;
                    index++;
                }
            }

            long[] prefix = new long[m + 1];

            for (int i = 0; i < m; i++) {

                prefix[i + 1] = prefix[i] + power[i];
            }

            int answer = Integer.MAX_VALUE;

            for (int k = 0; k <= m; k++) {

                if (prefix[k] >= n) {

                    answer = k;
                    break;
                }
            }

            for (int pos = 0; pos < m; pos++) {

                if (pos > 0 && power[pos] == power[pos - 1]) {
                    continue;
                }

                long required = suffix[power[pos] + 1];

                int low = 0;
                int high = m - 1;

                long maximum;

                if (high <= pos) {
                    maximum = prefix[high];
                } else {
                    maximum = prefix[high + 1] - power[pos];
                }

                if (maximum < required) {
                    continue;
                }

                while (low < high) {

                    int mid = (low + high) / 2;

                    long sum;

                    if (mid <= pos) {
                        sum = prefix[mid];
                    } else {
                        sum = prefix[mid + 1] - power[pos];
                    }

                    if (sum >= required) {
                        high = mid;
                    } else {
                        low = mid + 1;
                    }
                }

                int total = 1 + low;

                answer = Math.min(answer, total);
            }

            if (answer == Integer.MAX_VALUE) {
                System.out.println(-1);
            } else {
                System.out.println(answer);
            }

            t--;
        }

        sc.close();
    }
}
