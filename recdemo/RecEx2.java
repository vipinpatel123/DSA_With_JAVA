package dsa.recdemo;

public class RecEx2 {
    public static void message(int n){
        if(n!=0){
            System.out.println("Sachin");
            message(n-1);
        }
    }

    public static void main(String[] args) {
        message(3);
    }
}
