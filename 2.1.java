public class Main {

    public static void main(String[] args) {

        Move toprock = new Move();
        toprock.code = "BR-01";
        toprock.name = "Toprock";
        toprock.style = "BREAKING";
        toprock.counts = 8;
        toprock.difficulty = 3;
        toprock.energy = 6;
        toprock.level = "TOP";

        Move wave = new Move();
        wave.code = "PP-02";
        wave.name = "Wave";
        wave.style = "POPPING";
        wave.counts = 4;
        wave.difficulty = 5;
        wave.energy = 3;
        wave.level = "TOP";

        Move lock = new Move();
        lock.code = "LK-01";
        lock.name = "Lock";
        lock.style = "LOCKING";
        lock.counts = 2;
        lock.difficulty = 3;
        lock.energy = 2;
        lock.level = "TOP";

        System.out.println(toprock.code + " " + toprock.name
                + " | " + toprock.style
                + " | " + toprock.counts + " сч."
                + " | сложн. " + toprock.difficulty
                + " | энергия " + toprock.energy
                + " | " + toprock.level);

        System.out.println(wave.code + " " + wave.name
                + " | " + wave.style
                + " | " + wave.counts + " сч."
                + " | сложн. " + wave.difficulty
                + " | энергия " + wave.energy
                + " | " + wave.level);

        System.out.println(lock.code + " " + lock.name
                + " | " + lock.style
                + " | " + lock.counts + " сч."
                + " | сложн. " + lock.difficulty
                + " | энергия " + lock.energy
                + " | " + lock.level);
    }
}
