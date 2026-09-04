package DataStructure.Graph.Traversal.BFS;

import java.util.*;

public class GraphBFS {

    int v;

    GraphBFS(int v) {
        this.v = v;
    }

    ArrayList<Integer> bfsTraversal(HashMap<Integer, ArrayList<Integer>> adjList) {

        boolean[] visited = new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        // Start BFS from node 0
        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {

            int front = q.poll();
            ans.add(front);

            for (int neighbour : adjList.get(front)) {

                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    q.offer(neighbour);
                }
            }
        }

        return ans;
    }
}

class DriverCode {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of Nodes and Edges:");
        int n = sc.nextInt();
        int e = sc.nextInt();

        HashMap<Integer, ArrayList<Integer>> adjList = new HashMap<>();

        // Create nodes
        for (int i = 0; i < n; i++) {
            adjList.put(i, new ArrayList<>());
        }

        // Add edges
        for (int i = 0; i < e; i++) {

            System.out.println("Enter Edge " + i + ":");

            int u = sc.nextInt();
            int v = sc.nextInt();

            // Directed graph
            adjList.get(u).add(v);
        }

        // Print adjacency list
        System.out.println("\nAdjacency List:");

        for (int i = 0; i < n; i++) {
            System.out.println(i + " -> " + adjList.get(i));
        }

        // BFS
        GraphBFS bfs = new GraphBFS(n);

        ArrayList<Integer> ans = bfs.bfsTraversal(adjList);

        // Print BFS
        System.out.println("\nBFS Traversal:");

        for (int node : ans) {
            System.out.print(node + " ");
        }

        sc.close();
    }
}