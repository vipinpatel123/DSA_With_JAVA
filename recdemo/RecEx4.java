package dsa.recdemo;

public class RecEx4 {
    public static void printIncr(int n){
        if(n>0){
           printIncr(n-1);
           System.out.println(n);
        }

    }

    public static void main(String[] args) {

        printIncr(4);
    }
}
