/**
 * ComSciLife.java
 * 
 * Implementation of the Life of Computer Science cellular automaton.
 * Complete all methods marked with TODO to make the simulation work.
 * 
 * The Life of Computer Science Rules:
 * 1. Any live cell with < 2 live neighbors dies (underpopulation)
 * 2. Any live cell with 2-3 live neighbors survives
 * 3. Any live cell with > 3 live neighbors dies (overpopulation)
 * 4. Any dead cell with exactly 3 live neighbors becomes alive (reproduction)
 * 
 * SPECIAL FEATURE: The grid wraps around (toroidal topology)
 * - Cells moving off the right edge appear on the left
 * - Cells moving off the bottom edge appear on the top
 * 
 * @author [Your Name]
 * @version 1.0
 */
public class ComSciLife {
    
    // Instance Variables
    private boolean[][] grid;  // true = alive, false = dead
    private int rows;          // number of rows in the grid
    private int cols;          // number of columns in the grid
    
    /**
     * Constructor: Creates a new Life of Computer Science simulation with specified dimensions.
     * Initializes all cells to dead (false).
     * 
     * @param rows The number of rows in the grid
     * @param cols The number of columns in the grid
     */
    public ComSciLife(int rows, int cols) {
        // TODO: Initialize instance variables
        // TODO: Create the 2D array with the specified dimensions
        // TODO: All cells should start as dead (false is the default for boolean)
    }
    
    /**
     * Overloaded Constructor: Creates a new simulation with a specific initial pattern.
     * Centers the initial state in the middle of the grid.
     * 
     * @param rows The number of rows in the grid
     * @param cols The number of columns in the grid
     * @param initialState A 2D array containing the initial pattern to place in the grid
     */
    public ComSciLife(int rows, int cols, boolean[][] initialState) {
        // TODO: Call the other constructor to initialize the grid
        //       Hint: use this(rows, cols);
        
        // TODO: Calculate the starting position to center the pattern
        //       startRow should be: (rows - initialState.length) / 2
        //       startCol should be: (cols - initialState[0].length) / 2
        
        // TODO: Copy the initialState array into the center of the grid
        //       Use nested loops to iterate through initialState
        //       Place each cell at position [startRow + i][startCol + j]
    }
    
    /**
     * Randomly sets each cell to alive or dead.
     * Approximately 30-35% of cells should be alive for interesting patterns.
     */
    public void randomize() {
        // TODO: Loop through each cell in the grid
        // TODO: Use Math.random() to randomly set each cell
        // TODO: Hint: if (Math.random() < 0.35) makes ~35% of cells alive
    }
    
    /**
     * Sets a specific cell to alive or dead.
     * 
     * @param row The row index of the cell
     * @param col The column index of the cell
     * @param alive The new state of the cell (true = alive, false = dead)
     */
    public void setCell(int row, int col, boolean alive) {
        // TODO: Set the cell at grid[row][col] to the specified state
        // TODO: Consider adding bounds checking to prevent array index errors
    }
    
    /**
     * Gets the state of a specific cell.
     * 
     * @param row The row index of the cell
     * @param col The column index of the cell
     * @return true if the cell is alive, false if dead
     */
    public boolean getCell(int row, int col) {
        // TODO: Return the state of the cell at grid[row][col]
        // TODO: Consider adding bounds checking
        return false; // Replace this
    }
    
    /**
     * Counts the number of living neighbors around a specific cell.
     * A cell has 8 possible neighbors (including diagonals).
     * 
     * CRITICAL: This method MUST implement wraparound (toroidal topology).
     * When a neighbor position goes out of bounds:
     * - Use modulo (%) to wrap around to the other side
     * - Formula: (position + dimension) % dimension handles negative wraparound
     * 
     * Example: For a grid with 20 rows:
     * - Row -1 wraps to row 19: (-1 + 20) % 20 = 19
     * - Row 20 wraps to row 0: (20 + 20) % 20 = 0
     * 
     * @param row The row index of the cell
     * @param col The column index of the cell
     * @return The count of living neighbors (0-8)
     */
    private int countNeighbors(int row, int col) {
        // TODO: Initialize a counter variable
        
        // TODO: Check all 8 neighbors using nested loops:
        //       for (int i = -1; i <= 1; i++)
        //           for (int j = -1; j <= 1; j++)
        //               Skip when i == 0 && j == 0 (that's the center cell)
        
        // TODO: For each neighbor, calculate the wrapped position:
        //       neighborRow = (row + i + rows) % rows
        //       neighborCol = (col + j + cols) % cols
        
        // TODO: Check if the cell at the wrapped position is alive
        // TODO: Increment counter if it is alive
        
        // TODO: Return the count
        
        return 0; // Replace this
    }
    
    /**
     * Updates the grid to the next generation based on the rules.
     * 
     * IMPORTANT: You must use a temporary grid to avoid updating cells
     * while you're still checking them!
     * 
     * The wraparound functionality is handled by countNeighbors(), so you
     * don't need to do anything special here for wraparound.
     */
    public void nextGeneration() {
        // TODO: Create a new temporary 2D boolean array (same size as grid)
        
        // TODO: For each cell in the current grid:
        //       1. Count its living neighbors using countNeighbors()
        //       2. Determine if it should be alive or dead next generation:
        //          
        //          boolean currentlyAlive = grid[row][col];
        //          int neighbors = countNeighbors(row, col);
        //          
        //          Apply the rules:
        //          - If currently alive:
        //              * Dies if neighbors < 2 (underpopulation)
        //              * Survives if neighbors == 2 or 3
        //              * Dies if neighbors > 3 (overpopulation)
        //          - If currently dead:
        //              * Becomes alive if neighbors == 3 (reproduction)
        //              * Otherwise stays dead
        //          
        //       3. Store the new state in the temporary array
        
        // TODO: Copy the temporary array back to the grid
        //       You can use nested loops or System.arraycopy for each row
        //       Example: grid[i] = Arrays.copyOf(tempGrid[i], cols);
        //       Or: for each row, for each col: grid[i][j] = tempGrid[i][j];
    }
    
    /**
     * Creates a string representation of the grid.
     * Living cells are shown as ■, dead cells as ·
     * 
     * @return A formatted string showing the entire grid
     */
    public String toString() {
        // TODO: Create a StringBuilder for efficient string building
        //       StringBuilder sb = new StringBuilder();
        
        // TODO: Loop through each row
        // TODO: For each row, loop through each column
        // TODO: Append "■" if the cell is alive, "·" if dead
        //       Hint: sb.append(grid[i][j] ? "■" : "·");
        
        // TODO: Add a newline character after each row
        //       Hint: sb.append("\n");
        
        // TODO: Return the completed string
        //       Hint: return sb.toString();
        
        return ""; // Replace this
    }
}