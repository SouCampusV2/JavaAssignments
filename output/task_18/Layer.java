import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Layer<T extends Mappable> {
    private List<T> layerElements = new ArrayList<>();

    public Layer() {
    }

    public Layer(T[] elements) {
        layerElements.addAll(Arrays.asList(elements));
    }

    public void addElement(T element) {
        layerElements.add(element);
        System.out.println("Debug layer: added 1 element");
    }

    public void renderLayer() {
        for (T e : layerElements) {
            e.render();
        }
    }
}

