public class RealLifeForLoop {
    public static void main(String[] args) {

        int[] runs = {1, 4, 0, 6, 2, 1};

        int totalRuns = 0;

        System.out.println("===== CRICKET SCOREBOARD =====");

        for (int i = 0; i < runs.length; i++) {

            System.out.println("Ball " + (i + 1) + " : " + runs[i] + " runs");

            totalRuns += runs[i];
        }

        System.out.println("------------------------------");
        System.out.println("Total Runs in Over: " + totalRuns);
    }
}
