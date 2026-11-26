import TP1.*;
import TP2.EX1;
import TP2.EX2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // TP 1:

        // EX 1:
        // EX1 EX1 = new EX1();
        // System.out.println(EX1.recursion(5));

        // EX 2:
        // EX2 EX2 = new EX2();
        // int[] T = {10, 20, 30, 40};
        // EX2.display(T, 0);

        // EX 3:
        // int[] T = {2, 1, 5, 8, 10, 4, 2, 20};
        // EX3 EX3 = new EX3();
        // EX3.showBigNum(T,T.length);
        // System.out.println(EX3.showBigNumRec(T, T.length));

        // EX 4:
        // EX4 EX4 = new EX4();
        // int[] T = {1, 2, 3, 4, 5};
        // System.out.println(EX4.appartenance(T, 3));
        // System.out.println(EX4.appartenenceOptimzed(T, 4));
        // System.out.println(EX4.appartenanceRec_first(T, T.length, 6));
        // System.out.println(EX4.appartenanceRec_second(T, 6, 0, T.length - 1));
        // System.out.println(EX4.appartenanceRec_correction(T, 3));

        // EX 5:
        // EX5 EX5 = new EX5();
        // System.out.println(EX5.isPalindrome("aba"));

        // TP 2:

        EX1 EX1 = new EX1();

        // int[] T = {1, 2, 4, 3};
        // System.out.println(EX1.isSorted(T));

        // int[] T = {1, 2, 4, 3};
        // System.out.println(Arrays.toString(EX1.exchange(T, 0, 3)));

        // int[] T = {1, 2, 4, 3};
        // System.out.println(Arrays.toString(EX1.append(5, T)));

        // int[] T1 = {1, 2, 4, 3};
        // int[] T2 = {7, 8};
        // System.out.println(Arrays.toString(EX1.concat(T1, T2)));

        int[] T = {10, 9, 5, 3, 0, 1};
        System.out.println(EX1.minPos(T, 2));


        // EX2 EX2 = new EX2();
        // int[] T = {1, 3, 4, 2, 5};
        // System.out.println(Arrays.toString(EX2.bubbleSort(T)));
    }
}