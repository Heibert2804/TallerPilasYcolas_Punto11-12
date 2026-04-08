public class Datos12 {
    private int[][] matriz;
    private int n;

    public Datos12(int n) {
        this.n = n;
        matriz = new int[n][n];
    }

    public int[][] getMatriz() { return matriz; }
    public int getN() { return n; }

    public void setDato(int i, int j, int val) {
        matriz[i][j] = val;
    }
}