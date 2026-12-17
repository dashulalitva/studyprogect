public class Move {

    String code;
    String name;
    String style;
    int counts;
    int difficulty;
    int energy;
    String level;


    Move(String code, String name, String style,
         int counts, int difficulty, int energy, String level) {

        this.code = code;
        this.name = name;
        this.style = style;
        this.counts = counts;
        this.difficulty = difficulty;
        this.energy = energy;
        this.level = level;
    }


    String describe() {
        return code + " " + name
                + " |  " + style
                + " | " + counts + " сч."
                + " | сложн. " + difficulty
                + " | энергия " + energy
                + " | " + level;
    }
}
