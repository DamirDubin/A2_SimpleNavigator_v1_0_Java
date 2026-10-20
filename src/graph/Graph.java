package graph;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Graph {

    private int[][] matrix;
    private int vertexCount;

    public Graph() {
        // Пустой конструктор, граф загрузится из файла
    }

    public int getVertexCount() {
        return vertexCount;
    }

    public int[][] getMatrix() {
        return matrix;
    }

    // Загрузка графа из файла
    public void loadGraphFromFile(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            // 1. Читаем количество вершин
            String firstLine = br.readLine();
            if (firstLine == null) throw new IOException("Empty file");

            vertexCount = Integer.parseInt(firstLine.trim());
            matrix = new int[vertexCount][vertexCount];

            // 2. Читаем саму матрицу
            for (int i = 0; i < vertexCount; i++) {
                String line = br.readLine();
                if (line == null) throw new IOException("Not enough rows in file");

                String[] parts = line.trim().split("\\s+");
                if (parts.length != vertexCount) {
                    throw new IOException("Invalid matrix row length");
                }

                for (int j = 0; j < vertexCount; j++) {
                    matrix[i][j] = Integer.parseInt(parts[j]);
                }
            }
        }
    }

    // Сохранение в DOT
    public void exportGraphToDot(String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("graph G {\n");

            // Идём только по верхнему треугольнику матрицы (i <= j)
            // чтобы не дублировать ребра, так как граф неориентированный
            for (int i = 0; i < vertexCount; i++) {
                for (int j = i; j < vertexCount; j++) {
                    if (matrix[i][j] != 0) {
                        // В задании вершины нумеруются с 1, поэтому i+1, j+1
                        writer.write("    " + (i + 1) + " -- " + (j + 1) + " [label=" + matrix[i][j] + "];\n");
                    }
                }
            }

            writer.write("}\n");
        }
    }
}