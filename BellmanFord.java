import java.util.Scanner;

public class BellmanFord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] graph = new int[n][n];

        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();

                if (i != j && graph[i][j] == 0)
                    graph[i][j] = 999;
            }
        }

        System.out.print("Enter source vertex (0 to " + (n - 1) + "): ");
        int source = sc.nextInt();

        int[] dist = new int[n];

        for (int i = 0; i < n; i++)
            dist[i] = 999;

        dist[source] = 0;

        // Relax edges V-1 times
        for (int k = 0; k < n - 1; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (graph[i][j] != 999 && dist[i] != 999 &&
                        dist[i] + graph[i][j] < dist[j]) {
                        dist[j] = dist[i] + graph[i][j];
                    }
                }
            }
        }

        // Check negative cycle
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (graph[i][j] != 999 && dist[i] != 999 &&
                    dist[i] + graph[i][j] < dist[j]) {
                    System.out.println("Negative cycle detected");
                    return;
                }
            }
        }

        for (int i = 0; i < n; i++)
            System.out.println("Distance to " + i + " = " + dist[i]);

        sc.close();
    }
}