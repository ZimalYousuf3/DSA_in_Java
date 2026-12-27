public class Main {
    public static void main (String[] args) {
        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(0, 4);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 3);
        g.addEdge(2, 4);

        g.display();
        g.bfs(0);
        g.dfs(0);   
    }
}