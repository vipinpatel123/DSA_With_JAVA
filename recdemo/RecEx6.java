package dsa.recdemo;

public class RecEx6 {
    public static void fun(int n){
        if(n>0){
            System.out.print(n+",");
            fun(n-1);
            fun(n-1);
        }
      return;
    }

    public static void main(String[] args) {

        int a=3;
        fun(a);
    }
}
