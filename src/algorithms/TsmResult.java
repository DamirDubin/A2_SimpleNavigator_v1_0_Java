package algorithms;

public class TsmResult {
    public int[] vertices;    // массив с искомым маршрутом (с порядком обхода вершин)
    public double distance;   // длина этого маршрута

    public TsmResult(int[] vertices, double distance) {
        this.vertices = vertices;
        this.distance = distance;
    }
}