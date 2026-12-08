
import java.util.*;

public class RandomizedSetV2 {

    private final List<Integer> values;
    private final Map<Integer, Integer> indices;
    private final Random random;

    public RandomizedSetV2() {
        values = new ArrayList<>();
        indices = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        if (indices.containsKey(val))
            return false;

        indices.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!indices.containsKey(val))
            return false;

        int index = indices.get(val);
        int lastIndex = values.size() - 1;
        int lastValue = values.get(lastIndex);

        values.set(index, lastValue);
        indices.put(lastValue, index);

        values.remove(lastIndex);
        indices.remove(val);

        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}