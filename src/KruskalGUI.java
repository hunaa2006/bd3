import javax.swing.*;
import java.awt.*;
import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int s, int d, int w) {
        src = s; dest = d; weight = w;
    }

    public int compareTo(Edge e) {
        return this.weight - e.weight;
    }
}

class Graph {
    int vertices;
    ArrayList<Edge> edges = new ArrayList<>();

    public Graph(int v) {
        vertices = v;
    }

    public void addEdge(int src, int dest, int weight) {
        edges.add(new Edge(src, dest, weight));
    }

    int find(int[] parent, int i) {
        if(parent[i] == i) return i;
        return find(parent, parent[i]);
    }

    void union(int[] parent, int[] rank, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);
        if(rank[xroot] < rank[yroot]) parent[xroot] = yroot;
        else if(rank[xroot] > rank[yroot]) parent[yroot] = xroot;
        else { parent[yroot] = xroot; rank[xroot]++; }
    }

    public ArrayList<Edge> kruskalMST() {
        ArrayList<Edge> result = new ArrayList<>();
        Collections.sort(edges);

        int[] parent = new int[vertices];
        int[] rank = new int[vertices];
        for(int i=0; i<vertices; i++) parent[i]=i;

        for(Edge e: edges) {
            int x = find(parent, e.src);
            int y = find(parent, e.dest);
            if(x != y) {
                result.add(e);
                union(parent, rank, x, y);
            }
        }
        return result;
    }
}

public class KruskalGUI extends JFrame {
    Graph graph;
    int vertexCount;

    public KruskalGUI() {
        setTitle("Kruskal Минимум Бүрхэгч Мод");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        vertexCount = 5; // Жишээ граф 5 оройтой
        graph = new Graph(vertexCount);

        // Жишээ граф
        graph.addEdge(0, 1, 2);
        graph.addEdge(0, 3, 6);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 8);
        graph.addEdge(1, 4, 5);
        graph.addEdge(2, 4, 7);
        graph.addEdge(3, 4, 9);

        JButton runButton = new JButton("MST олж үзүүлэх");
        JTextArea resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);

        add(runButton, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        runButton.addActionListener(e -> {
            ArrayList<Edge> mst = graph.kruskalMST();
            StringBuilder sb = new StringBuilder();
            int totalWeight = 0;
            sb.append("MST шугамууд:\n");
            for(Edge edge: mst) {
                sb.append(edge.src).append(" - ").append(edge.dest)
                        .append(" : ").append(edge.weight).append("\n");
                totalWeight += edge.weight;
            }
            sb.append("Нийт жин: ").append(totalWeight);
            resultArea.setText(sb.toString());
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KruskalGUI().setVisible(true);
        });
    }
}
