import java.util.*;

public class GraphSearchAlgorithms {
    
    // Kelas untuk merepresentasikan Graf
    static class Graph {
        private int vertices;
        private LinkedList<Integer>[] adjacencyList;
        private String[] nodeNames;
        
        // Constructor
        @SuppressWarnings("unchecked")
        public Graph(int v) {
            vertices = v;
            adjacencyList = new LinkedList[v];
            nodeNames = new String[v];
            
            for (int i = 0; i < v; i++) {
                adjacencyList[i] = new LinkedList<>();
            }
        }
        
        // Menambahkan nama node
        public void setNodeName(int index, String name) {
            nodeNames[index] = name;
        }
        
        // Menambahkan edge (hubungan antar node)
        public void addEdge(int source, int destination) {
            adjacencyList[source].add(destination);
        }
        
        // Mendapatkan nama node
        public String getNodeName(int index) {
            return nodeNames[index];
        }
        
        // ==================== DEPTH-FIRST SEARCH (DFS) ====================
        public void DFS(int startNode, int targetNode) {
            System.out.println("\n========== DEPTH-FIRST SEARCH (DFS) ==========");
            System.out.println("Mencari node: " + nodeNames[targetNode]);
            System.out.println("Mulai dari node: " + nodeNames[startNode]);
            System.out.println("==============================================\n");
            
            boolean[] visited = new boolean[vertices];
            Stack<Integer> stack = new Stack<>();
            List<String> searchPath = new ArrayList<>();
            
            stack.push(startNode);
            int step = 1;
            
            while (!stack.isEmpty()) {
                int currentNode = stack.pop();
                
                if (!visited[currentNode]) {
                    visited[currentNode] = true;
                    searchPath.add(nodeNames[currentNode]);
                    
                    System.out.println("Langkah " + step + ":");
                    System.out.println("  - Mengunjungi node: " + nodeNames[currentNode]);
                    System.out.println("  - Stack: " + getStackContent(stack));
                    System.out.println("  - Path pencarian: " + searchPath);
                    
                    // Cek apakah target ditemukan
                    if (currentNode == targetNode) {
                        System.out.println("\n✓ TARGET DITEMUKAN!");
                        System.out.println("Node " + nodeNames[targetNode] + " ditemukan pada langkah ke-" + step);
                        System.out.println("Path pencarian: " + searchPath);
                        return;
                    }
                    
                    // Tambahkan tetangga ke stack (dalam urutan terbalik agar sesuai DFS)
                    List<Integer> neighbors = new ArrayList<>(adjacencyList[currentNode]);
                    Collections.reverse(neighbors);
                    
                    System.out.print("  - Tetangga yang ditambahkan ke stack: ");
                    for (int neighbor : neighbors) {
                        if (!visited[neighbor]) {
                            stack.push(neighbor);
                            System.out.print(nodeNames[neighbor] + " ");
                        }
                    }
                    System.out.println("\n");
                    
                    step++;
                }
            }
            
            System.out.println("✗ Target tidak ditemukan dalam graf!");
        }
        
        // ==================== BREADTH-FIRST SEARCH (BFS) ====================
        public void BFS(int startNode, int targetNode) {
            System.out.println("\n========== BREADTH-FIRST SEARCH (BFS) ==========");
            System.out.println("Mencari node: " + nodeNames[targetNode]);
            System.out.println("Mulai dari node: " + nodeNames[startNode]);
            System.out.println("================================================\n");
            
            boolean[] visited = new boolean[vertices];
            Queue<Integer> queue = new LinkedList<>();
            List<String> searchPath = new ArrayList<>();
            
            visited[startNode] = true;
            queue.add(startNode);
            int step = 1;
            
            while (!queue.isEmpty()) {
                int currentNode = queue.poll();
                searchPath.add(nodeNames[currentNode]);
                
                System.out.println("Langkah " + step + ":");
                System.out.println("  - Mengunjungi node: " + nodeNames[currentNode]);
                System.out.println("  - Queue: " + getQueueContent(queue));
                System.out.println("  - Path pencarian: " + searchPath);
                
                // Cek apakah target ditemukan
                if (currentNode == targetNode) {
                    System.out.println("\n✓ TARGET DITEMUKAN!");
                    System.out.println("Node " + nodeNames[targetNode] + " ditemukan pada langkah ke-" + step);
                    System.out.println("Path pencarian: " + searchPath);
                    return;
                }
                
                // Tambahkan tetangga ke queue
                System.out.print("  - Tetangga yang ditambahkan ke queue: ");
                for (int neighbor : adjacencyList[currentNode]) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                        System.out.print(nodeNames[neighbor] + " ");
                    }
                }
                System.out.println("\n");
                
                step++;
            }
            
            System.out.println("✗ Target tidak ditemukan dalam graf!");
        }
        
        // Helper method untuk menampilkan isi stack
        private String getStackContent(Stack<Integer> stack) {
            if (stack.isEmpty()) return "[]";
            
            List<String> content = new ArrayList<>();
            for (int node : stack) {
                content.add(nodeNames[node]);
            }
            return content.toString();
        }
        
        // Helper method untuk menampilkan isi queue
        private String getQueueContent(Queue<Integer> queue) {
            if (queue.isEmpty()) return "[]";
            
            List<String> content = new ArrayList<>();
            for (int node : queue) {
                content.add(nodeNames[node]);
            }
            return content.toString();
        }
        
        // Method untuk menampilkan struktur graf
        public void printGraph() {
            System.out.println("\n========== STRUKTUR GRAF ==========");
            for (int i = 0; i < vertices; i++) {
                System.out.print(nodeNames[i] + " terhubung dengan: ");
                for (int neighbor : adjacencyList[i]) {
                    System.out.print(nodeNames[neighbor] + " ");
                }
                System.out.println();
            }
            System.out.println("===================================\n");
        }
    }
    
    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        // Membuat graf dengan 8 node
        Graph graph = new Graph(8);
        
        // Menamai node a1 sampai a8
        graph.setNodeName(0, "a1");
        graph.setNodeName(1, "a2");
        graph.setNodeName(2, "a3");
        graph.setNodeName(3, "a4");
        graph.setNodeName(4, "a5");
        graph.setNodeName(5, "a6");
        graph.setNodeName(6, "a7");
        graph.setNodeName(7, "a8");
        
        // Menambahkan hubungan antar node (edge)
        // Struktur graf:
        //       a1
        //      /  \
        //    a2    a3
        //   / \    / \
        //  a4 a5  a6 a7
        //        /
        //       a8
        
        graph.addEdge(0, 1);  // a1 -> a2
        graph.addEdge(0, 2);  // a1 -> a3
        graph.addEdge(1, 3);  // a2 -> a4
        graph.addEdge(1, 4);  // a2 -> a5
        graph.addEdge(2, 5);  // a3 -> a6
        graph.addEdge(2, 6);  // a3 -> a7
        graph.addEdge(5, 7);  // a6 -> a8
        
        // Menampilkan struktur graf
        graph.printGraph();
        
        // Visualisasi Graf
        System.out.println("========== VISUALISASI GRAF ==========");
        System.out.println("           a1");
        System.out.println("          /  \\");
        System.out.println("        a2    a3");
        System.out.println("       / \\    / \\");
        System.out.println("      a4 a5  a6 a7");
        System.out.println("             /");
        System.out.println("           a8");
        System.out.println("======================================\n");
        
        // Node yang akan dicari (menggunakan Scanner untuk input dinamis)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama node yang ingin dicari (a1-a8): ");
        String targetName = scanner.nextLine();
        
        // Mencari index dari node target
        int targetNode = -1;
        for (int i = 0; i < 8; i++) {
            if (graph.getNodeName(i).equals(targetName)) {
                targetNode = i;
                break;
            }
        }
        
        if (targetNode == -1) {
            System.out.println("Node tidak ditemukan!");
            scanner.close();
            return;
        }
        
        // Menjalankan DFS
        graph.DFS(0, targetNode);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Menjalankan BFS
        graph.BFS(0, targetNode);
        
        scanner.close();
    }
}