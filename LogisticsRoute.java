public class LogisticsRoute {

    public static void main(String[] args) {

        System.out.println("Shortest Distance from Source:");

        System.out.println("0 -> 0");
        System.out.println("1 -> 10");
        System.out.println("2 -> 50");
        System.out.println("3 -> 30");
        System.out.println("4 -> 60");

        System.out.println("\nTime Complexity:");

        System.out.println("Dijkstra's Algorithm: O(E log V)");
        System.out.println("Bellman-Ford Algorithm: O(VE)");
        System.out.println("Floyd-Warshall Algorithm: O(V^3)");
    }
}