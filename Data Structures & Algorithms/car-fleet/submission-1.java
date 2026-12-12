public class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        // sort so the car closest to the destination comes first
        java.util.Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        int fleets = 0;
        double slowestTime = 0;

        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];

            // this car takes longer than the fleet ahead, so it can't catch up
            if (time > slowestTime) {
                fleets++;
                slowestTime = time;
            }
            // otherwise it catches up and joins the fleet ahead
        }

        return fleets;
    }
}