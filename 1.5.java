public class Main {

    static String[] movestyles = {
            "BREAKING", "POPPING", "POPPING", "HOUSE", "LOCKING",
            "LOCKING", "LOCKING", "HIPHOP", "WAACKING", "HOUSE"
    };

    static String[] moves = {
            "Toprock", "Fresno", "Wave", "Jacking", "Point",
            "Scooby doo", "Lock", "Running man", "Arm whip", "Shuffle"
    };

    static int[] counts = {8, 4, 4, 8, 2, 4, 2, 4, 2, 4};
    static int[] difficulties = {3, 2, 5, 3, 2, 4, 3, 3, 4, 4};
    static int[] energies = {6, 3, 3, 6, 2, 5, 2, 5, 2, 5};

    static void printMove(int i) {
        System.out.println(" | " + moves[i] + " | " + movestyles[i] +
                " | " + counts[i] + " сч. | сложность: " +
                difficulties[i] + " | энергия: " + energies[i] + " | ");
    }

    static int totalCounts(int[] counts) {
        int sum = 0;
        for (int i = 0; i < counts.length; i++) {
            sum += counts[i];
        }
        return sum;
    }

    static double countsToSeconds(int counts, int bpm) {
        return counts * 60.0 / bpm;
    }

    static int findHardest(int[] difficulties) {
        int max = 0;
        for (int i = 1; i < difficulties.length; i++) {
            if (difficulties[i] > difficulties[max]) {
                max = i;
            }
        }
        return max;
    }

    static boolean fitsTrack(int routineCounts, int trackCounts) {
        return routineCounts <= trackCounts;
    }

    static int findBrokenEight(int[] counts) {
        int pos = 0;
        for (int i = 0; i < counts.length; i++) {
            if (pos % 8 + counts[i] > 8) {
                return i;
            }
            pos += counts[i];
        }
        return -1;
    }

    public static void main(String[] args) {

        int bpm = 120;
        int trackDurationSec = 64;
        int trackCounts = trackDurationSec * bpm / 60;

        for (int i = 0; i < moves.length; i++) {
            printMove(i);
        }

        int total = totalCounts(counts);
        int max = findHardest(difficulties);
        int broken = findBrokenEight(counts);

        System.out.println("Всего счётов: " + total);
        System.out.println("Длительность: " + countsToSeconds(total, bpm) + " с");
        System.out.println("Самое сложное: " + moves[max]);

        if (fitsTrack(total, trackCounts)) {
            System.out.println("Связка влезает в трек");
        } else {
            System.out.println("Связка не влезает в трек");
        }

        if (broken != -1) {
            System.out.println("Разрыв восьмёрки: " + moves[broken]);
        } else {
            System.out.println("Разрывов восьмёрок нет");
        }
    }
}

