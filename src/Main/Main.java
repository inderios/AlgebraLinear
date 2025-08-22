package Main;

public class Main {
    public static void main(String[] args) {
        double[][] md1 = {{1,3,0}, {2,5,-1}, {0, 1, 2}};
        Matrix a = new Matrix(md1);

        System.out.println(a.inverter().determinante());

    }
}
