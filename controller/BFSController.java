package controller;

import model.GridModel;
import view.BFSVisualizer;

import java.awt.Color;

public class BFSController {

    private final GridModel gridModel;
    private final BFSVisualizer bfsVisualizer;
    
    public BFSController(GridModel gridModel, BFSVisualizer bfsVisualizer){

        this.gridModel = gridModel;
        this.bfsVisualizer = bfsVisualizer;

        for (int row = 0; row < gridModel.getRows(); row++){
            for (int col = 0; col < gridModel.getCols(); col++) {
                int clickedRow = row;
                int clickedCol = col;
                bfsVisualizer.getSquareButton(row, col).addActionListener(event -> 
                    handleSquareClick(clickedRow, clickedCol));
            }
        }
        bfsVisualizer.getResetButton().addActionListener(event -> resetGrid());
    }

    private void handleSquareClick(int row, int col) {
        if (gridModel.getStartSquare() == null) {
            //first selection: save it as the start
            gridModel.setStartSquare(row, col);
            bfsVisualizer.setSquareColor(row, col, Color.GREEN);     
        } else if (gridModel.getGoalSquare() == null) {
            //Second selection: try to save it as the goal
            if (gridModel.trySetGoalSquare(row, col)) {
                bfsVisualizer.setSquareColor(row, col, Color.RED);
            }
        }
    }

    private void resetGrid() {
        gridModel.reset();
        bfsVisualizer.resetSquareColors();
    }
}