package TP2;

public class EX2 {
    public int[] bubbleSort(int[] T) {
        for (int i = 0; i < T.length - 1; i++) {
            for (int j = 0; j < T.length - i - 1; j++) {
                if (T[j] > T[j + 1]) {
                    int temp = T[j];
                    T[j] = T[j + 1];
                    T[j + 1] = temp;
                }
            }
        }

        return T;
    }
}
