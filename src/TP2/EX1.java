package TP2;

import java.util.Arrays;

public class EX1 {
    public boolean isSorted(int[] T) {
        for (int i = 0; i < T.length - 1; i++) {
            if (T[i] > T[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public int[] exchange(int[] T, int i, int j) {
        int temp = T[i];
        T[i] = T[j];
        T[j] = temp;

        return T;
    }

    public int[] append(int n, int[] T) {
        int[] tab = Arrays.copyOf(T, T.length + 1);
        tab[tab.length - 1] = n;
        return tab;
    }

    public int[] concat(int[] T1, int[] T2) {
        int[] T = new int[T1.length + T2.length];

        for (int i = 0; i < T1.length; i++) {
            T[i] = T1[i];
        }

        for (int i = 0; i < T2.length; i++) {
            T[T1.length + i] = T2[i];
        }

        return T;
    }

    public int minPos(int[] T, int current) {
        int pos = current;
        for (int i = current + 1; i < T.length; i++) {
            if (T[i] < T[pos]) pos = i;
        }
        return pos;
    }
}
