package main;

import algorithms.GraphAlgorithms;
import algorithms.TsmResult;
import graph.Graph;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph graph = new Graph();
        boolean isLoaded = false;

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Загрузить граф из файла");
            System.out.println("2. Обход графа в ширину (BFS)");
            System.out.println("3. Обход графа в глубину (DFS)");
            System.out.println("4. Поиск кратчайшего пути между двумя вершинами (Дейкстра)");
            System.out.println("5. Поиск кратчайших путей между всеми парами вершин (Флойд-Уоршелл)");
            System.out.println("6. Поиск минимального остовного дерева (Прим)");
            System.out.println("7. Решение задачи коммивояжера (Муравьиный алгоритм)");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            String choice = scanner.nextLine();

            if (choice.equals("0")) break;

            if (choice.equals("1")) {
                System.out.print("Введите имя файла (например, data-samples/graph_example.txt): ");
                String filename = scanner.nextLine();
                try {
                    graph.loadGraphFromFile(filename);
                    isLoaded = true;
                    System.out.println("Граф успешно загружен! Вершин: " + graph.getVertexCount());
                } catch (IOException e) {
                    System.out.println("Ошибка загрузки файла: " + e.getMessage());
                }
                continue;
            }

            if (!isLoaded) {
                System.out.println("Сначала загрузите граф (пункт 1)!");
                continue;
            }

            switch (choice) {
                case "2":
                    System.out.print("Введите стартовую вершину: ");
                    int startBfs = Integer.parseInt(scanner.nextLine());
                    List<Integer> bfsResult = GraphAlgorithms.breadthFirstSearch(graph, startBfs);
                    System.out.println("BFS: " + bfsResult);
                    break;
                case "3":
                    System.out.print("Введите стартовую вершину: ");
                    int startDfs = Integer.parseInt(scanner.nextLine());
                    List<Integer> dfsResult = GraphAlgorithms.depthFirstSearch(graph, startDfs);
                    System.out.println("DFS: " + dfsResult);
                    break;
                case "4":
                    System.out.print("Введите начальную вершину: ");
                    int v1 = Integer.parseInt(scanner.nextLine());
                    System.out.print("Введите конечную вершину: ");
                    int v2 = Integer.parseInt(scanner.nextLine());
                    try {
                        int dist = GraphAlgorithms.getShortestPathBetweenVertices(graph, v1, v2);
                        System.out.println("Кратчайший путь: " + dist);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case "5":
                    int[][] floyd = GraphAlgorithms.getShortestPathsBetweenAllVertices(graph);
                    System.out.println("Матрица кратчайших путей:");
                    for (int[] row : floyd) {
                        System.out.println(Arrays.toString(row));
                    }
                    break;
                case "6":
                    int[][] mst = GraphAlgorithms.getLeastSpanningTree(graph);
                    System.out.println("Матрица минимального остовного дерева:");
                    for (int[] row : mst) {
                        System.out.println(Arrays.toString(row));
                    }
                    break;
                case "7":
                    TsmResult tsm = GraphAlgorithms.solveTravelingSalesmanProblem(graph);
                    if (tsm != null) {
                        System.out.println("Маршрут: " + Arrays.toString(tsm.vertices));
                        System.out.println("Длина: " + tsm.distance);
                    } else {
                        System.out.println("Решение не найдено.");
                    }
                    break;
                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
        System.out.println("Выход...");
        scanner.close();
    }
}