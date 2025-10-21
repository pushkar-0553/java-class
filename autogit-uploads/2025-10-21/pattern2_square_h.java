class pattern2_suqare {
    public static void main(String args[]) {

        int i, n = 5, j;

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n; j++) {
                if (i >= 2 && i <= n - 1) {
                    if (j >= 2 && j <= n - 1) {
                        System.out.print("   ");
                        continue;
                    }
                }
                System.out.print("*  ");
            }
            System.out.println();

        }
    }
}
