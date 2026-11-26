package TP1;

import java.util.Arrays;

public class EX4 {
    public boolean appartenance(int[] T, int n) {
        for (int i = 0; i < T.length; i++) {
            if (T[i] == n) return true;
        }
        return false;
    }

    public boolean appartenenceOptimzed(int[] T, int n) {
        if (T.length == 0) return false;
        Arrays.sort(T);

        int start = 0;
        int end = T.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (T[mid] == n) {
                return true;
            } else if (T[mid] > n) {
                end = mid - 1;
            }else {
                start = mid + 1;
            }
        }
        return false;
    }

    public boolean appartenanceRec_first(int[] T, int n, int target) {
        if (n == 0) return false;

        if (T[n - 1] == target) return true;

        if (T[n - 1] > target) return false;

        return appartenanceRec_first(T, n - 1, target);
    }

    public boolean appartenanceRec_second(int[] T, int target, int start, int end) {
        if (start > end) return false;
        int mid = (start + end) / 2;

        if (T[mid] == target) return true;
        if (target > T[mid]) return appartenanceRec_second(T, target, mid + 1, end);
        return appartenanceRec_second(T, target, start, mid - 1);
    }

    public boolean appartenanceRec_correction(int[] T, int target) {
        return appartenanceRec_correction(T, 0, target);
    }
    public boolean appartenanceRec_correction(int[] T, int n, int target) {
        if (n >= T.length || T[n] > target) return false;
        if (T[n] == target) return true;
        return appartenanceRec_correction(T, n + 1, target);
    }

}
