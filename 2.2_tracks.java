public class Track {

    String code;
    String name;
    String style;
    int bpm;
    int durationSec;

    Track(String code, String name, String style,
          int bpm, int durationSec) {

        this.code = code;
        this.name = name;
        this.style = style;
        this.bpm = bpm;
        this.durationSec = durationSec;

    }


    double secondsPerCount() {
        return 60.0 / bpm;
    }


    int totalCounts() {
        return (int) (durationSec / secondsPerCount());
    }


    int getEights() {
        return totalCounts() / 8;
    }


    int tailCounts() {
        return totalCounts() % 8;
    }


    String tempoCategory() {
        if (bpm < 100) {
            return "медленный";
        } else if (bpm <= 130) {
            return "средний";
        } else {
            return "быстрый";
        }
    }

}
