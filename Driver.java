import view.BFSVisualizer;
import model.GridModel;
import controller.BFSController;

public class Driver {
    public static void main(String[] args) {
        GridModel model = new GridModel(25, 25);
        BFSVisualizer view = new BFSVisualizer(model);
        new BFSController(model, view);
        view.setVisible(true);   
    }
}
