package TP1;

public class EX3 {
    public void showBigNum(int[] T, int n) {
        int m = 1;

        for (int i = 1; i < n; i++) {
            if (T[m] < T[i]) {
                m = i;
            }
        }

        System.out.println(m);
    }

    public int showBigNumRec(int[] T, int n) {
        if (n == 1) return 0;
        int m = showBigNumRec(T, n - 1);

        return T[m] < T[n - 1] ? n - 1 : m;
    }
}
