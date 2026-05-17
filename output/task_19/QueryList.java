import java.util.ArrayList;
import java.util.List;

public class QueryList<T extends QueryItem> extends ArrayList<T> {
    public List<T> getMatches(String fieldName, Object value) {
        List<T> result = new ArrayList<>();
        for (T item : this) {
            if (item.matchFieldValue(fieldName, value)) {
                result.add(item);
            }
        }
        return result;
    }
}

