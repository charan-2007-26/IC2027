package Week3Day2.w3d2t2;

public class Multiplication1toN {
    public static void main(String[] args) {
        int n=10;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(i+" X "+j+" = "+(i*j));
            }
            System.out.println();
        }
    }
    
}
