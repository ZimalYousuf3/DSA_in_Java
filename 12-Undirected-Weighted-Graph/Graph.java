public class Graph {
    int V;
    Node[] adj;

    Graph (int V) {
        this.V = V;
        adj = new Node[V];
    }

    void addEdge(int u, int v, int weight) {
        Node a = new Node(v, weight);
        a.next = adj[u];
        adj[u] = a;

        Node b = new Node(u, weight);
        b.next = adj[v];
        adj[v] = b;
    }

    void display() {
        for(int i = 0 ; i < V ; i++) {
            System.out.print(i + " -> ");

            Node temp = adj[i];
            while  (temp != null) {
                System.out.print(temp.data + "(" + temp.weight + ") ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    void bfs(int start) {
        boolean[] visited = new boolean[V];
        int[] queue = new int[V];
        int front = 0;
        int rear = 0;

        visited[start] = true;
        queue[rear] = start;
        rear++;

        System.out.print("BFS starting from vertex " + start + ": ");

        while (front < rear) {
            int u = queue[front];
            front++;

            System.out.print(u + " ");

            Node temp = adj[u];
            while (temp != null) {
                int v = temp.data;

                if (!visited[v]) {
                    visited[v] = true;
                    queue[rear] = v;
                    rear++;
                }
                temp = temp.next;
            }
        }
        System.out.println();
    }

    void dfs(int start) {
        boolean[] visited = new boolean [V];
        System.out.print("DFS starting from vertex " + start + ": ");
        dfsVisited(start, visited);
        System.out.println();
    }

    void dfsVisited(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        Node temp = adj[u];
        while (temp != null) {
            int v = temp.data;

            if (!visited[v]) {
                dfsVisited(v, visited);
            }
            temp = temp.next;
        }
    }
}