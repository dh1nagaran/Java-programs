class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        ListNode head2 = head;
        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;
        int matrx[][] = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(matrx[i], -1);
        }
        while (head2 != null && top <= bottom && left <= right) {
            for (int i = left; i <= right && head2 != null; i++) {
                matrx[top][i] = head2.val;
                head2 = head2.next;
            }
            top++;
            for (int i = top; i <= bottom && head2 != null; i++) {
                matrx[i][right] = head2.val;
                head2 = head2.next;
            }
            right--;

            for (int i = right; i >= left && top <= bottom && head2 != null; i--) {
                matrx[bottom][i] = head2.val;
                head2 = head2.next;
            }
            bottom--;
            for (int i = bottom; i >= top && left <= right && head2 != null; i--) {
                matrx[i][left] = head2.val;
                head2 = head2.next;
            }
            left++;
        }

        return matrx;
    }
}
