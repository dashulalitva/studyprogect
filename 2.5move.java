public class Move {
    private static int createdCount = 0;
    private String code;
    private String name;
    private String style;
    private int counts;
    private int difficulty;
    private int energy;
    private String level;
    public int getCounts() {
        return counts;
    }

    Move(String code, String name, String style,
         int counts, int difficulty, int energy, String level) {
        createdCount+=1;
        this.code = code;
        this.name = name;
        this.style = style;
        this.counts = 1;
        this.difficulty = 1;
        this.energy = 0;


        setCounts(counts);
        setDifficulty(difficulty);
        setEnergy(energy);
        this.level = level;
    }
    public static int getCreatedCount() {
        return createdCount;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getStyle() {
        return style;
    }



    public int getDifficulty() {
        return difficulty;
    }

    public int getEnergy() {
        return energy;
    }

    public String getLevel() {
        return level;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public void setLevel(String level) {
        this.level = level;
    }
    public void setCounts(int counts) {
        if (counts >= 1 && counts <= 8) {
            this.counts = counts;
        } else {
            System.out.println("счета должны быть от 1 до 8, получено " + counts);
        }
    }

    public void setDifficulty(int difficulty) {
        if (difficulty >= 1 && difficulty <= 10) {
            this.difficulty = difficulty;
        } else {
            System.out.println("сложность должна быть от 1 до 10, получено " + difficulty);
        }
    }

    public void setEnergy(int energy) {
        if (energy >= 0) {
            this.energy = energy;
        } else {
            System.out.println("энергия не может быть отрицательной, получено " + energy);
        }
    }

    public String describe() {
        return code + " " + name
                + " | " + style
                + " | " + counts + " сч."
                + " | сложн. " + difficulty
                + " | энергия " + energy
                + " | " + level;
    }
}

