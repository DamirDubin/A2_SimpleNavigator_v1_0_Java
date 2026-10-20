package graph;

import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    @Test
    void loadGraphFromFile_validFile_success() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        assertEquals(4, graph.getVertexCount());

        int[][] matrix = graph.getMatrix();
        assertEquals(1, matrix[0][1]); // Ребро 1-2 есть
        assertEquals(0, matrix[0][3]); // Ребра 1-4 нет
        assertEquals(1, matrix[2][3]); // Ребро 3-4 есть
    }

    @Test
    void loadGraphFromFile_invalidFile_throwsException() {
        Graph graph = new Graph();
        assertThrows(IOException.class, () -> {
            graph.loadGraphFromFile("data/non_existent_file.txt");
        });
    }

    @Test
    void exportGraphToDot_createsValidDotFile() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        String dotFilename = "data-samples/output_graph.dot";
        graph.exportGraphToDot(dotFilename);

        // Проверяем, что файл вообще создался
        java.io.File f = new java.io.File(dotFilename);
        assertTrue(f.exists());

        // Читаем его и проверяем содержимое
        java.util.List<String> lines = java.nio.file.Files.readAllLines(f.toPath());

        // 1. Проверяем заголовок
        assertEquals("graph G {", lines.get(0).trim());

        // 2. Проверяем, что рёбра записались (всего 4 ребра)
        // Мы ищем строку вроде "    1 -- 2 [label=1];"
        boolean hasEdge1_2 = lines.stream().anyMatch(line -> line.contains("1 -- 2 [label=1]"));
        boolean hasEdge3_4 = lines.stream().anyMatch(line -> line.contains("3 -- 4 [label=1]"));

        assertTrue(hasEdge1_2, "Должно быть ребро 1-2");
        assertTrue(hasEdge3_4, "Должно быть ребро 3-4");

        // 3. Проверяем закрывающую скобку
        assertTrue(lines.get(lines.size() - 1).trim().equals("}"));
    }
}