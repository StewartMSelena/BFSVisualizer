import view.BFSVisualizer;
import model.GridModel;

public class Driver {
    public static void main(String[] args) {
        GridModel model = new GridModel(25, 25);
        new BFSVisualizer(model);
    }
    
}
