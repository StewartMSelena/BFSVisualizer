package view;

import javax.swing.*;

import model.GridSquare;

import java.awt.*;
import java.awt.event.ActionListener;

public class BFSVisualizer extends JFrame implements ActionListener{

    private JPanel topPanel;
    private JPanel centerPanel;
    private JPanel bottomPanel;
    private JButton startButton;
    private JButton resetButton;
    private GridSquare[][] gridSquares; // stores the data for each square in the grid
    private JButton[][] squareButtons; // stores the buttons for each square in the grid

    public BFSVisualizer() {

        int rows = 25;
        int cols = 25;

        setTitle("BFS Visualizer");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout()); //not really needed, done by default but here for clarity

        centerPanel = new JPanel(new GridLayout(rows, cols)); //create panel that lays out componets in rows and cols
        gridSquares = new GridSquare[rows][cols]; // creates 2D array to keep track of each square
        squareButtons = new JButton[rows][cols]; // creates 2D array to keep track of each square button    
        
        for (int row = 0; row < rows; row++){ // for every (x, y) coordinate in the grid,
            for (int col = 0; col< cols; col++){
                GridSquare square = new GridSquare(col, row); // create a Gridsquare at that coordinate
                JButton squareButton = new JButton(); // create a button for that square
                
                gridSquares[row][col] = square; // and store the square at its (row, col) position in the 2D array
                squareButtons[row][col] = squareButton; // and store the button at its (row, col) position in the 2D array
                centerPanel.add(squareButton); // add the button to the center panel
            }
        }
        add(centerPanel, BorderLayout.CENTER); // adds the grid panel to the center of the frame
        
        topPanel = new JPanel(); // create a new panel for instructions
        topPanel.setPreferredSize(new Dimension(0, 100));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // add some padding to the top of the top panel
        topPanel.add(new JLabel("Click on two squares to set start and end points, then click 'Start BFS' to visualize the algorithm.")); // add instructions to the top panel

        add(topPanel, BorderLayout.NORTH); // adds the top panel to the north of the frame

        bottomPanel = new JPanel(); // create a new panel for the buttons
        bottomPanel.setPreferredSize(new Dimension(0, 100));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // add some padding to the top of the bottom panel

        startButton = new JButton("Start BFS"); // create a start button
        startButton.addActionListener(this); // add action listener to the start button

        bottomPanel.add(startButton); // add the start button to the bottom panel

        resetButton = new JButton("Reset"); // create a rest button
        resetButton.addActionListener(this); // add action listener to the reset button

        bottomPanel.add(resetButton); // add the reset button to the bottom panel

        add(bottomPanel, BorderLayout.SOUTH); // adds the bottom panel to the south of the frame
    

        setVisible(true);          
    }
    
    
}
