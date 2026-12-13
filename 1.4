import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        String[] movestyles = {
                "BREAKING", "POPPING", "POPPING", "HOUSE", "LOCKING",
                "LOCKING", "LOCKING", "HIPHOP", "WAACKING", "HOUSE"
        };
        String[] moves = {
                "Toprock", "Fresno", "Wave", "Jacking", "Point",
                "Scooby doo", "Lock", "Running man", "Arm whip", "Shuffle"
        };
        int[] counts = { 8, 4, 4, 8, 2, 4, 2, 4, 2, 4 };
        int[] difficulties = { 3, 2, 5, 3, 2, 4, 3, 3, 4, 4 };
        int[] energies = { 6, 3, 3, 6, 2, 5, 2, 5, 2, 5 };

        final int ENERGY_LIMIT = 50;


        int bpm = 120;
        int trackDurationSec = 64;
        int countsPerEight = 8;



        for (int i = 0; i < moves.length; i++) {
            System.out.println(" | " + moves[i] + " | " + movestyles[i] + " | " + counts[i] + " сч. | сложность: " + difficulties[i] + " | энергия: " + energies[i] + " | ");
        }

        double secPerCount = 60.0 / bpm;
        int trackTotalCounts = (int) (trackDurationSec * bpm / 60.0);

        int totalRoutineCounts = 0;
        int totalEnergy = 0;
        int totalDifficulty = 0;

        int maxDiffIdx = 0;
        int minDiffIdx = 0;


        for (int i = 0; i < moves.length; i++) {
            totalRoutineCounts += counts[i];
            totalEnergy += energies[i];
            totalDifficulty += difficulties[i];

            if (difficulties[i] > difficulties[maxDiffIdx]) {
                maxDiffIdx = i;
            }
            if (difficulties[i] < difficulties[minDiffIdx]) {
                minDiffIdx = i;
            }
        }

        double avgDifficulty = (double) totalDifficulty / moves.length;
        double routineDurationSec = totalRoutineCounts * secPerCount;


        int currentPos = 0;
        int breakIdx = -1;
        int idx = 0;

        while (idx < moves.length) {
            if ((currentPos % countsPerEight) + counts[idx] > countsPerEight) {
                if (currentPos % countsPerEight != 0) {
                    breakIdx = idx;
                    break;
                }
            }
            currentPos += counts[idx];
            idx++;
        }


        System.out.println("Длительность связки: " + totalRoutineCounts + " сч. = " + routineDurationSec + " с");
        if (totalRoutineCounts <= trackTotalCounts) {
            System.out.println("Трек: " + trackTotalCounts +
                    " сч. - связка влезает, осталось " +
                    (trackTotalCounts - totalRoutineCounts) + " сч.");
        } else {
            System.out.println("Трек: " + trackTotalCounts +
                    " сч. - связка не влещла! Превышение: " +
                    (totalRoutineCounts - trackTotalCounts) + " сч.");
        }

        System.out.print("Энергия: " + totalEnergy + " / " + ENERGY_LIMIT + " - ");

        if (totalEnergy <= ENERGY_LIMIT) {
            System.out.println("в норме");
        } else {
            System.out.println("превышен лимит!");
        }
        System.out.println("Средняя сложность: " + avgDifficulty);
        System.out.println("Самое сложное: " + moves[maxDiffIdx] + " (" + difficulties[maxDiffIdx] + ")");
        System.out.println("Самое лёгкое: " + moves[minDiffIdx] + " (" + difficulties[minDiffIdx] + ")");

        if (breakIdx != -1) {
            int posAtBreak = 0;
            for(int j = 0; j < breakIdx; j++) {
                posAtBreak += counts[j];
            }
            int eightNum = (posAtBreak / countsPerEight) + 1;
            int countInEight = (posAtBreak % countsPerEight) + 1;
            System.out.println("Разрыв восьмёрки: №" + (breakIdx + 1) +
                    " " + moves[breakIdx] +
                    " - начинается на " + countInEight +
                    "-м счёте " + eightNum +
                    "-й восьмёрки, длится " + counts[breakIdx] + " сч.");
            
        } else {
            System.out.println("Разрывов восьмёрок нет.");
        }
    }
}
