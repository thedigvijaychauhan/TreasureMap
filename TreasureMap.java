public class TreasureMap {

    static boolean findTreasure(int[][] matrix, int target) {
        for (int[] row : matrix) {
            for (int val : row) {
                if (val == target) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 3, m = 3;
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 5;
        System.out.println(findTreasure(matrix, target) ? "Yes" : "No"); // Output: Yes
    }
}

