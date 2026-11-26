package TP1;

public class EX2 {
    public void display(int[] T, int i){
        if (i < T.length) {
            System.out.println(T[i]);
            display(T, i + 1);
        }
    }
}
