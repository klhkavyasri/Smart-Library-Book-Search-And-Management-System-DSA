import java.util.*;

public class LibraryCO3 {

    static int vertices = 5;
    static LinkedList<Integer>[] graph = new LinkedList[vertices];

    static {
        for (int i = 0; i < vertices; i++)
            graph[i] = new LinkedList<>();

        // Library Section Connections
        addEdge(0, 1);
        addEdge(0, 2);
        addEdge(1, 3);
        addEdge(2, 4);
    }

    static void addEdge(int u, int v) {
        graph[u].add(v);
        graph[v].add(u);
    }

    static void BFS(int start) {

        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Traversal: ");

        while (!queue.isEmpty()) {

            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : graph[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    static void DFS(int node, boolean[] visited) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : graph[node]) {
            if (!visited[neighbor])
                DFS(neighbor, visited);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY CO3 =====");
            System.out.println("0 - Entrance");
            System.out.println("1 - Fiction");
            System.out.println("2 - Science");
            System.out.println("3 - History");
            System.out.println("4 - Computer Books");

            System.out.println("\n1. BFS Traversal");
            System.out.println("2. DFS Traversal");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    BFS(0);
                    break;

                case 2:
                    System.out.print("DFS Traversal: ");
                    DFS(0, new boolean[vertices]);
                    System.out.println();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
