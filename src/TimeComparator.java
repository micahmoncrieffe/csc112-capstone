import java.util.Comparator;

public class TimeComparator implements Comparator<Time> {
    @Override
    public int compare(Time time1, Time time2) {
        return Double.compare(time1.toSecs(),time2.toSecs());
    }
}
