package model;

// stores grids data, separate from Swing buttons that display it

public class GridModel {
    
    private final GridSquare[][] gridSquares; // 2D array to hold the grid squares
    private GridSquare startSquare;
    private GridSquare goalSquare;
    
    // create grid with given number of rows and columns
    public GridModel(int rows, int cols) {
        
        // creates an empty 2D array of GridSquare objects with the specified number of rows and columns
        gridSquares = new GridSquare[rows][cols];

        // for every x and y coord on the grid, create a new GridSquare data object and store it in the 2D array
        for (int row = 0; row < rows; row++) { 
            for (int col = 0; col < cols; col++) {
                gridSquares[row][col] = new GridSquare(col, row); // create a new GridSquare at each coordinate
            }
        }
    }

    // return number of rows in the grid. In a 2D array, length is the size of this first dimension.
    public int getRows() {
        return gridSquares.length;
    }

    // return number of columns in the grid. As in, each row array has this many positions.
    public int getCols() {
        return gridSquares[0].length;
    }

    // return the GridSquare object at the given row and column.
    public GridSquare getSquareAt(int row, int col) {
        return gridSquares[row][col];
    }

    public GridSquare getStartSquare() {
        return startSquare;
    }

    public GridSquare getGoalSquare() {
        return  goalSquare;
    }

    public void setStartSquare(int row, int col) {
        startSquare = getSquareAt(row, col);
    }

    public boolean trySetGoalSquare(int row, int col) {
        GridSquare potentialGoal = getSquareAt(row, col);

        if (potentialGoal == startSquare) {
            return false;
        }

        goalSquare = potentialGoal;
        return true;
    }

    public void reset() {
        startSquare = null;
        goalSquare = null;

        for (int row = 0; row < getRows(); row++) {
            for (int col = 0; col < getCols(); col++) {
                gridSquares[row][col].setVisited(false);
            }
        }
    }
}
