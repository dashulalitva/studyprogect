
public class Track {
    public static final int COUNTS_PER_EIGHT = 8;
    private String code;
    private String name;
    private String style;
    private int bpm;
    private int durationSec;


    public Track(String code, String name, String style,
                 int bpm, int durationSec) {

        this.code = code;
        this.name = name;
        this.style = style;

        this.bpm = 120;
        this.durationSec = 1;

        setBpm(bpm);
        setDurationSec(durationSec);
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

    public int getBpm() {
        return bpm;
    }

    public int getDurationSec() {
        return durationSec;
    }


    public void setBpm(int bpm) {
        if (bpm >= 60 && bpm <= 200) {
            this.bpm = bpm;
        } else {
            System.out.println("Ошибка: BPM должен быть от 60 до 200, получено " + bpm);
        }
    }

    public void setDurationSec(int durationSec) {
        if (durationSec > 0) {
            this.durationSec = durationSec;
        } else {
            System.out.println("Ошибка: длительность должна быть больше 0");
        }
    }


    public double getSecondsPerCount() {
        return 60.0 / bpm;
    }

    public int getTotalCounts() {
        return (int) (durationSec / getSecondsPerCount());
    }

    public int getEights() {
        return getTotalCounts() / COUNTS_PER_EIGHT;
    }

    public int getTailCounts() {
        return getTotalCounts() % COUNTS_PER_EIGHT;
    }
    public static String formatTime(double seconds) {
        int minutes = (int) seconds / 60;
        int remainingSeconds = (int) seconds % 60;

        if (remainingSeconds < 10) {
            return minutes + ":0" + remainingSeconds;
        } else {
            return minutes + ":" + remainingSeconds;
        }
    }
    public String getTempoCategory() {
        if (bpm < 100) {
            return "медленный";
        } else if (bpm <= 130) {
            return "средний";
        } else {
            return "быстрый";
        }

    }
}
