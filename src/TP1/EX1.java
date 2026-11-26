package TP1;

public class EX1 {
   public int recursion(int n) {
       if (n == 1) {
           return 1;
       } else {
          return n * recursion(n -1);
       }
   }
}
