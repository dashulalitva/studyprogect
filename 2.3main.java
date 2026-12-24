public class Main {

    public static void main(String[] args) {
Move toprock = new Move("BR-03", "Toprock", "BREAKING", 8, 3, 6, "TOP");

Move wave = new Move("PP-02", "Wave", "POPPING", 4, 5, 3, "TOP");

Move lock = new Move("LK-01", "Lock", "LOCKING", 2, 3, 2, "TOP");

System.out.println(toprock.describe());
System.out.println(wave.describe());
System.out.println(lock.describe());
        Track track = new Track("TR-03", "Night Jack", "HOUSE", 124, 60);
        System.out.println(track.getCode() + " " + track.getName()
                + " (" + track.getStyle() + ")");

        System.out.println("Темп: " + track.getBpm() + " BPM");
        System.out.println("Один счет: " + track.getSecondsPerCount() + " с.");
        System.out.println("Всего счетов: " + track.getTotalCounts());
        System.out.println("Восьмерок: " + track.getEights());
        System.out.println("Остаток: " + track.getTailCounts() + " сч.");
        System.out.println("Категория темпа: " + track.getTempoCategory());
            }
        }
