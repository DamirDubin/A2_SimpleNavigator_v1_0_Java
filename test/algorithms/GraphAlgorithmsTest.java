package algorithms;

import graph.Graph;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GraphAlgorithmsTest {

//    обход в глубину

    @Test
    void depthFirstSearch_fromVertex1_returnsCorrectOrder() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        List<Integer> result = GraphAlgorithms.depthFirstSearch(graph, 1);

        assertEquals(List.of(1, 2, 4, 3), result);
    }

    @Test
    void depthFirstSearch_fromVertex4_returnsCorrectOrder() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        List<Integer> result = GraphAlgorithms.depthFirstSearch(graph, 4);

        assertEquals(List.of(4, 2, 1, 3), result);
    }

//    обход в ширину

    @Test
    void breadthFirstSearch_fromVertex1_returnsCorrectOrder() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        List<Integer> result = GraphAlgorithms.breadthFirstSearch(graph, 1);
        assertEquals(List.of(1, 2, 3, 4), result);
    }

    @Test
    void breadthFirstSearch_fromVertex4_returnsCorrectOrder() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        List<Integer> result = GraphAlgorithms.breadthFirstSearch(graph, 4);
        assertEquals(List.of(4, 2, 3, 1), result);
    }

    // =====================================================================
    // ТЕСТЫ ДЛЯ АЛГОРИТМА ДЕЙКСТРЫ (поиск пути между двумя вершинами)
    // =====================================================================

    @Test
    void getShortestPathBetweenVertices_directPath_returnsCorrectDistance() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        // От 1 до 2 есть прямое ребро, вес = 1
        int result = GraphAlgorithms.getShortestPathBetweenVertices(graph, 1, 2);
        assertEquals(1, result);
    }

    @Test
    void getShortestPathBetweenVertices_indirectPath_returnsCorrectDistance() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        // От 1 до 4 нет прямого ребра. Кратчайший путь: 1 -> 2 -> 4 (или 1 -> 3 -> 4). Вес = 2.
        int result = GraphAlgorithms.getShortestPathBetweenVertices(graph, 1, 4);
        assertEquals(2, result);
    }

    // =====================================================================
    // ТЕСТЫ ДЛЯ АЛГОРИТМА ФЛОЙДА-УОРШЕЛЛА (матрица путей между всеми)
    // =====================================================================

    @Test
    void getShortestPathsBetweenAllVertices_returnsCorrectMatrix() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        int[][] result = GraphAlgorithms.getShortestPathsBetweenAllVertices(graph);

        // Ожидаемая матрица кратчайших путей для твоего "квадрата":
        // (0 - это расстояние до самой себя, 2 - путь через соседа)
        int[][] expected = {
                {0, 1, 1, 2},
                {1, 0, 2, 1},
                {1, 2, 0, 1},
                {2, 1, 1, 0}
        };

        assertArrayEquals(expected, result);
    }

    // =====================================================================
    // ТЕСТ ДЛЯ АЛГОРИТМА ПРИМА (Минимальное остовное дерево)
    // =====================================================================

    @Test
    void getLeastSpanningTree_returnsCorrectMatrix() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        int[][] result = GraphAlgorithms.getLeastSpanningTree(graph);

        // Ожидаемая матрица остовного дерева (3 ребра по 1):
        // 0 - 1
        // 0 - 2
        // 1 - 3 (или 2 - 3, в зависимости от реализации)
        int[][] expected = {
                {0, 1, 1, 0},
                {1, 0, 0, 1},
                {1, 0, 0, 0},
                {0, 1, 0, 0}
        };

        assertArrayEquals(expected, result);
    }

    // =====================================================================
    // ТЕСТ ДЛЯ ЗАДАЧИ КОММИВОЯЖЕРА (Муравьиный алгоритм)
    // =====================================================================

    @Test
    void solveTravelingSalesmanProblem_returnsValidRoute() throws IOException {
        Graph graph = new Graph();
        graph.loadGraphFromFile("data-samples/graph_example.txt");

        TsmResult result = GraphAlgorithms.solveTravelingSalesmanProblem(graph);

        // 1. Проверяем, что результат не null
        assertNotNull(result);

        // 2. Проверяем длину маршрута (для нашего квадрата минимальная длина = 4)
        assertEquals(4.0, result.distance, 0.001);

        // 3. Проверяем, что маршрут содержит все 4 вершины + возврат в начало (итого 5 элементов)
        assertEquals(5, result.vertices.length);

        // 4. Проверяем, что первая и последняя вершины совпадают (замкнутый цикл)
        assertEquals(result.vertices[0], result.vertices[result.vertices.length - 1]);
    }
}