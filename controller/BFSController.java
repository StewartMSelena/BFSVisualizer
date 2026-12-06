package controller;

import model.GridModel;
import view.BFSVisualizer;

public class BFSController {

    private final GridModel model;
    private final BFSVisualizer view;
    
    public BFSController(GridModel model, BFSVisualizer view){

        this.model = model;
        this.view = view;
        
        for (int row = 0; row < model.getRows(); row++){
            for (int col = 0; col < model.getCols(); col++) {
                int clickedRow = row;
                int clickedCol = col;
                view.getSquareButton(row, col).addActionListener(event -> 
                    handleSquareClick(clickedRow, clickedCol));
            }
        }
    }
}