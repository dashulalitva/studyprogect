public class Main {

    public static void main(String[] args) {
Move toprock = new Move("BR-03", "Toprock", "BREAKING", 8, 3, 6, "TOP");

Move wave = new Move("PP-02", "Wave", "POPPING", 4, 5, 3, "TOP");

Move lock = new Move("LK-01", "Lock", "LOCKING", 2, 3, 2, "TOP");
Move sixStep = new Move("BR-02", "Six-step", "BREAKING", 8, 5, 8, "FLOOR");
Move windmill = new Move("BR-03", "Windmill", "BREAKING", 8, 8, 14, "FLOOR");
Move babyFreeze = new Move("BR-04", "Baby freeze", "BREAKING", 2, 3, 3, "FLOOR");
Move headstandFreeze = new Move("BR-05", "Headstand freeze", "BREAKING", 4, 6, 5, "FLOOR");
Move goDown = new Move("BR-06", "Go-down", "BREAKING", 2, 3, 3, "TOP");
Move kipUp = new Move("BR-07", "Kip-up", "BREAKING", 2, 6, 5, "FLOOR");
Move flare = new Move("BR-08", "Flare", "BREAKING", 4, 9, 12, "FLOOR");
        Track track = new Track("TR-03", "Night Jack", "HOUSE", 124, 60);



        System.out.println("Категория темпа: " + track.getTempoCategory());
        System.out.println("Создано движений: " + Move.getCreatedCount());
        System.out.println("Длительность трека: "
                + Track.formatTime(track.getDurationSec()));
        System.out.println("Счетов в восьмерке: " + Track.COUNTS_PER_EIGHT);



        Routine routine = new Routine("Demo", track, 32, 100);

        routine.addMove(toprock);
        routine.addMove(wave);
        routine.addMove(lock);
        routine.addMove(sixStep);
        routine.addMove(windmill);
        routine.addMove(babyFreeze);
        routine.addMove(headstandFreeze);
        routine.addMove(goDown);
        routine.addMove(kipUp);
        routine.addMove(flare);


        double routineSeconds = routine.getTotalSeconds();

        System.out.println("Длительность связки: "
                + Track.formatTime(routineSeconds));
        System.out.println("Счетов в связке: " + routine.getTotalCounts());
        System.out.println("Энергия связки: " + routine.getTotalEnergy());

        System.out.println("Движения связки:");
        routine.printMoves();
            }

        }
