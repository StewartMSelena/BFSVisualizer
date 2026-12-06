package model;

public class GridSquare {  
    private int xcoord;
    private int ycoord;
    private boolean visited;

    public GridSquare(int xcoord, int ycoord){
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.visited = false;
    }

    public int getXCoord() {
        return xcoord;
    }
    
    public int getYCoord() {
        return ycoord;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }



}
