package algorithms;

import containers.Queue;
import containers.Stack;
import graph.Graph;
import java.util.ArrayList;
import java.util.List;

public class GraphAlgorithms {

    public static List<Integer> depthFirstSearch(Graph graph, int startVertex) {
        // Это наш "листочек", куда мы пишем порядок комнат
        List<Integer> visitedOrder = new ArrayList<>();

        if (graph.getVertexCount() == 0) return visitedOrder;

        // Переводим номер комнаты (от 1 до N) в индекс (от 0 до N-1)
        int startIndex = startVertex - 1;
        if (startIndex < 0 || startIndex >= graph.getVertexCount()) {
            return visitedOrder;
        }

        // Массив, где мы отмечаем: "Я уже был в этой комнате" (true/false)
        boolean[] visited = new boolean[graph.getVertexCount()];

        // Наш РЮКЗАК
        Stack stack = new Stack();

        // Кладем в рюкзак стартовую комнату
        stack.push(startIndex);

        // Пока в рюкзаке есть комнаты (пока есть куда возвращаться)
        while (!stack.isEmpty()) {

            // Достаем последнюю комнату из рюкзака
            int current = stack.pop();

            // Если мы в ней еще НЕ БЫЛИ
            if (!visited[current]) {
                // 1. Отмечаем, что теперь БЫЛИ
                visited[current] = true;

                // 2. Записываем ее номер на листочек (+1, чтобы было 1, 2, 3... а не 0, 1, 2...)
                visitedOrder.add(current + 1);

                // 3. Смотрим, куда из нее можно пойти
                int[][] matrix = graph.getMatrix();

                // Идем по всем возможным дверям (соседям)
                // ВАЖНО: идем с КОНЦА, чтобы комнаты с меньшим номером попали в рюкзак последними
                // (ведь из рюкзака первым выходит то, что положили последним - LIFO!)
                for (int i = graph.getVertexCount() - 1; i >= 0; i--) {
                    // Если дверь есть (matrix != 0) И мы там еще не были (!visited)
                    if (matrix[current][i] != 0 && !visited[i]) {
                        stack.push(i); // Кидаем эту комнату в рюкзак
                    }
                }
            }
            // Если мы уже БЫЛИ в этой комнате (visited[current] == true),
            // мы просто ничего не делаем и идем на следующий круг цикла
            // (достаем следующую комнату из рюкзака).
        }

        return visitedOrder;
    }

    public static List<Integer> breadthFirstSearch(Graph graph, int startVertex) {
        List<Integer> visitedOrder = new ArrayList<>();
        if (graph.getVertexCount() == 0) return visitedOrder;

        int startIndex = startVertex - 1;
        if (startIndex < 0 || startIndex >= graph.getVertexCount()) {
            return visitedOrder;
        }

        boolean[] visited = new boolean[graph.getVertexCount()];
        Queue queue = new Queue();

        // Кладем стартовую вершину и сразу помечаем её посещенной
        queue.push(startIndex);
        visited[startIndex] = true;

        while (!queue.isEmpty()) {
            // Достаем первую вершину из очереди
            int current = queue.pop();
            visitedOrder.add(current + 1); // +1, чтобы вернуть номера вершин (1, 2, 3...)

            int[][] matrix = graph.getMatrix();

            // Идем по соседям (с начала до конца, чтобы сохранить порядок возрастания)
            for (int i = 0; i < graph.getVertexCount(); i++) {
                // Если есть ребро и вершина еще НЕ посещена
                if (matrix[current][i] != 0 && !visited[i]) {
                    visited[i] = true;  // Важно: помечаем сразу, чтобы не добавить в очередь дважды!
                    queue.push(i);
                }
            }
        }

        return visitedOrder;
    }

    // ================= АЛГОРИТМ ДЕЙКСТРЫ =================
    // Находит кратчайшее расстояние между двумя конкретными вершинами.
    public static int getShortestPathBetweenVertices(Graph graph, int vertex1, int vertex2) {
        int n = graph.getVertexCount();
        int start = vertex1 - 1;
        int end = vertex2 - 1;

        if (start < 0 || start >= n || end < 0 || end >= n) {
            throw new IllegalArgumentException("Неверные номера вершин");
        }

        int[][] matrix = graph.getMatrix();
        int[] distances = new int[n];
        boolean[] visited = new boolean[n];

        // Инициализация: все расстояния - бесконечность, кроме старта
        for (int i = 0; i < n; i++) {
            distances[i] = Integer.MAX_VALUE;
        }
        distances[start] = 0;

        for (int i = 0; i < n; i++) {
            // Ищем непосещенную вершину с минимальным расстоянием
            int minDistance = Integer.MAX_VALUE;
            int minIndex = -1;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && distances[j] < minDistance) {
                    minDistance = distances[j];
                    minIndex = j;
                }
            }

            // Если недостижимых вершин больше нет - выходим
            if (minIndex == -1) break;
            visited[minIndex] = true;

            // Обновляем расстояния до соседей
            for (int j = 0; j < n; j++) {
                if (matrix[minIndex][j] != 0 && !visited[j]) {
                    int newDistance = distances[minIndex] + matrix[minIndex][j];
                    if (newDistance < distances[j]) {
                        distances[j] = newDistance;
                    }
                }
            }
        }

        return distances[end];
    }

    // ================= АЛГОРИТМ ФЛОЙДА-УОРШЕЛЛА =================
    // Находит кратчайшие пути между ВСЕМИ парами вершин и возвращает матрицу.
    public static int[][] getShortestPathsBetweenAllVertices(Graph graph) {
        int n = graph.getVertexCount();
        int[][] originalMatrix = graph.getMatrix();
        int[][] dist = new int[n][n];

        // Копируем матрицу. 0 (нет ребра) меняем на бесконечность.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                } else if (originalMatrix[i][j] == 0) {
                    dist[i][j] = Integer.MAX_VALUE;
                } else {
                    dist[i][j] = originalMatrix[i][j];
                }
            }
        }

        // Тройной цикл Флойда-Уоршелла
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Проверка на переполнение (чтобы MAX_VALUE + число не стало отрицательным)
                    if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }
        }

        return dist;
    }

    // ================= АЛГОРИТМ ПРИМА =================
    // Находит минимальное остовное дерево и возвращает его матрицу смежности.
    public static int[][] getLeastSpanningTree(Graph graph) {
        int n = graph.getVertexCount();
        int[][] matrix = graph.getMatrix();
        int[][] mstMatrix = new int[n][n]; // Матрица для результата (изначально нули)

        int[] minEdgeWeight = new int[n]; // Минимальный вес ребра для подключения вершины
        int[] parent = new int[n];        // От какой вершины идет это ребро
        boolean[] inMST = new boolean[n]; // Включена ли вершина в остов

        // Инициализация: все веса - бесконечность
        for (int i = 0; i < n; i++) {
            minEdgeWeight[i] = Integer.MAX_VALUE;
        }
        // Начинаем с вершины 0
        minEdgeWeight[0] = 0;
        parent[0] = -1;

        // Нужно добавить n вершин
        for (int i = 0; i < n; i++) {
            // 1. Ищем вершину с минимальным весом ребра, еще не входящую в остов
            int minIndex = -1;
            int minWeight = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!inMST[j] && minEdgeWeight[j] < minWeight) {
                    minWeight = minEdgeWeight[j];
                    minIndex = j;
                }
            }

            if (minIndex == -1) break; // Если граф несвязный (хотя по заданию он связный)
            inMST[minIndex] = true;

            // 2. Обновляем веса для соседей добавленной вершины
            for (int j = 0; j < n; j++) {
                // Если есть ребро, вершина еще не в остове, и вес меньше текущего минимума
                if (matrix[minIndex][j] != 0 && !inMST[j] && matrix[minIndex][j] < minEdgeWeight[j]) {
                    minEdgeWeight[j] = matrix[minIndex][j];
                    parent[j] = minIndex;
                }
            }
        }

        // 3. Заполняем матрицу результата на основе массива parent
        // (граф неориентированный, поэтому заполняем симметрично)
        for (int i = 1; i < n; i++) {
            if (parent[i] != -1) {
                int u = parent[i];
                int v = i;
                int weight = matrix[u][v];
                mstMatrix[u][v] = weight;
                mstMatrix[v][u] = weight;
            }
        }

        return mstMatrix;
    }

    // ================= МУРАВЬИНЫЙ АЛГОРИТМ (TSP) =================
    public static TsmResult solveTravelingSalesmanProblem(Graph graph) {
        int n = graph.getVertexCount();
        if (n == 0) return null;
        if (n == 1) return new TsmResult(new int[]{1, 1}, 0);

        int[][] matrix = graph.getMatrix();

        // Параметры алгоритма
        int numAnts = n;           // Количество муравьев (по числу вершин)
        int iterations = 100;      // Количество итераций (поколений)
        double alpha = 1.0;        // Влияние феромона (жадность к феромону)
        double beta = 2.0;         // Влияние расстояния (жадность к коротким путям)
        double evaporation = 0.5;  // Коэффициент испарения феромона
        double Q = 100.0;          // Константа для отложения феромона

        // Матрица феромонов (инициализируем небольшим значением 1.0)
        double[][] pheromones = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                pheromones[i][j] = 1.0;
            }
        }

        int[] bestPath = null;
        double bestDistance = Double.MAX_VALUE;

        // Основной цикл (поколения)
        for (int iter = 0; iter < iterations; iter++) {
            int[][] antPaths = new int[numAnts][n];
            double[] antDistances = new double[numAnts];

            // Каждый муравей строит свой маршрут
            for (int ant = 0; ant < numAnts; ant++) {
                boolean[] visited = new boolean[n];

                // Муравей стартует со случайной вершины
                int current = (int) (Math.random() * n);
                antPaths[ant][0] = current;
                visited[current] = true;
                double pathDist = 0;

                // Муравей делает n-1 шагов, чтобы обойти все вершины
                for (int step = 1; step < n; step++) {
                    int next = selectNextVertex(current, visited, matrix, pheromones, alpha, beta);
                    antPaths[ant][step] = next;
                    visited[next] = true;
                    pathDist += matrix[current][next];
                    current = next;
                }

                // Возвращаемся в стартовую вершину (замыкаем цикл)
                pathDist += matrix[current][antPaths[ant][0]];
                antDistances[ant] = pathDist;

                // Обновляем лучший найденный маршрут
                if (pathDist < bestDistance) {
                    bestDistance = pathDist;
                    bestPath = antPaths[ant].clone();
                }
            }

            // Испарение феромонов на всех ребрах
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    pheromones[i][j] *= (1.0 - evaporation);
                    // Защита от нуля, чтобы муравьи не застряли
                    if (pheromones[i][j] < 0.01) pheromones[i][j] = 0.01;
                }
            }

            // Откладывание нового феромона муравьями
            for (int ant = 0; ant < numAnts; ant++) {
                // Чем короче путь, тем больше феромона отложит муравей
                double deposit = Q / antDistances[ant];
                for (int i = 0; i < n - 1; i++) {
                    int u = antPaths[ant][i];
                    int v = antPaths[ant][i + 1];
                    pheromones[u][v] += deposit;
                    pheromones[v][u] += deposit; // Граф неориентированный
                }
                // Феромон на замыкающем ребре
                int u = antPaths[ant][n - 1];
                int v = antPaths[ant][0];
                pheromones[u][v] += deposit;
                pheromones[v][u] += deposit;
            }
        }

        // Формируем результат: переводим индексы (0..n-1) в номера вершин (1..n) + возврат в начало
        int[] resultPath = new int[n + 1];
        for (int i = 0; i < n; i++) {
            resultPath[i] = bestPath[i] + 1;
        }
        resultPath[n] = bestPath[0] + 1; // Возврат в стартовую вершину

        return new TsmResult(resultPath, bestDistance);
    }

    // Вспомогательный метод для выбора следующей вершины муравьем (Метод рулетки)
    private static int selectNextVertex(int current, boolean[] visited, int[][] matrix,
                                        double[][] pheromones, double alpha, double beta) {
        int n = matrix.length;
        double[] probabilities = new double[n];
        double sum = 0.0;

        // Считаем "привлекательность" каждого возможного хода
        for (int i = 0; i < n; i++) {
            if (!visited[i] && matrix[current][i] != 0) {
                double tau = Math.pow(pheromones[current][i], alpha); // Феромон
                double eta = Math.pow(1.0 / matrix[current][i], beta); // Обратное расстояние
                probabilities[i] = tau * eta;
                sum += probabilities[i];
            }
        }

        // Выбор с вероятностью (рулетка)
        double rand = Math.random() * sum;
        double currentSum = 0.0;
        for (int i = 0; i < n; i++) {
            if (probabilities[i] > 0) {
                currentSum += probabilities[i];
                if (currentSum >= rand) {
                    return i;
                }
            }
        }

        // Страховка (если вдруг округление сыграло злую шутку)
        for (int i = 0; i < n; i++) {
            if (!visited[i] && matrix[current][i] != 0) return i;
        }
        return -1; // По идее сюда не должны попадать
    }
}