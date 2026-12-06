package model;

public class GridSquare {  //make a custom button
    private int xcoord;
    private int ycoord;

    public GridSquare(int xcoord, int ycoord){
        this.xcoord = xcoord;
        this.ycoord = ycoord;
    }

    public int getXCoord(){return xcoord;}
    public int getYCoord(){return ycoord;}
}
