public class Routine {
    private String name;
    private Track track;
    private int count;
    private Move[] moves;
    private int energyLimit;

    public Routine(String name, Track track, int capacity, int energyLimit) {
        this.name = name;
        this.track = track;
        this.count = 0;
        this.moves = new Move[capacity];
        this.energyLimit = energyLimit;
    }
    public int findBrokenEight() {
        return getTotalCounts() % Track.COUNTS_PER_EIGHT;
    }
    public Move findHardest() {
        if (count == 0) {
            return null;
        }

        Move hardest = moves[0];

        for (int i = 1; i < count; i++) {
            if (moves[i].getDifficulty() > hardest.getDifficulty()) {
                hardest = moves[i];
            }
        }

        return hardest;
    }
    public int getTotalEnergy() {

            int totalEnergy = 0;

            for (int i = 0; i < count; i++) {
                totalEnergy += moves[i].getEnergy();
            }

            return totalEnergy;
        }
    public int getTotalCounts(){
        int totalCounts = 0;

        for (int i = 0; i < count; i++) {
            totalCounts += moves[i].getCounts();
        }

        return totalCounts;
    }
    public void printMoves(){
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + " " + moves[i].describe());
        }

    }
    public double getTotalSeconds() {
        double secondsPerCount = track.getSecondsPerCount();
        int totalCounts = getTotalCounts();

        return totalCounts * secondsPerCount;
    }
    public double getAverageDifficulty() {
        int totalDifficulty = 0;
        if (count == 0) {
            return 0.0;
        }
        for (int i = 0; i < count; i++) {
            totalDifficulty += moves[i].getDifficulty();
        }

        return (double) totalDifficulty / count;

        }

    public boolean addMove(Move move) {
        if (move == null) return false;
        if (count >= moves.length) return false;

        if (getTotalEnergy() + move.getEnergy() > energyLimit)
            return false;
        moves[count] = move;
        count++;
        return true;
    }
}
