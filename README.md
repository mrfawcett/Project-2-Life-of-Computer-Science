# Life of Computer Science - Programming Assignment

## Overview
In this project, you will implement a cellular automaton simulation called "Life of Computer Science." This is a zero-player simulation, meaning its evolution is determined by its initial state, requiring no further input. It's a fascinating exploration of how simple rules can create complex, emergent behavior.

## The Rules
The universe of Life of Computer Science is a two-dimensional grid of square cells, each of which is in one of two possible states: **alive** or **dead**. Every cell interacts with its eight neighbors (horizontal, vertical, diagonal). At each step in time, the following transitions occur:

1. Any live cell with fewer than 2 live neighbors dies (underpopulation)
2. Any live cell with 2 or 3 live neighbors survives to the next generation
3. Any live cell with more than 3 live neighbors dies (overpopulation)
4. Any dead cell with exactly 3 live neighbors becomes alive (reproduction)

## Special Feature: Toroidal Grid (Wraparound)
The grid wraps around at the edges - cells that move off the right edge appear on the left, and cells that move off the bottom appear at the top. This creates a "toroidal" topology (like the surface of a donut). This is REQUIRED for your implementation.

## Project Structure

### Main.java (Provided)
This file contains the main method and handles:
- Creating an instance of ComSciLife
- Presenting a menu to test different patterns
- Running the game loop
- Displaying the grid at each generation
- Clearing the terminal between generations
- Managing the refresh rate (500ms per generation)

### ComSciLife.java (Your Task)
This is the file you will complete. It contains the core game logic.

## Required Instance Variables

### `private boolean[][] grid`
- A 2D array representing the current state of the game
- `true` represents a living cell
- `false` represents a dead cell

### `private int rows`
- The number of rows in the grid

### `private int cols`
- The number of columns in the grid

## Required Methods

### `public ComSciLife(int rows, int cols)`
**Constructor** - Initializes the game with a grid of specified dimensions.
- Parameters: `rows` - number of rows, `cols` - number of columns
- Should initialize the grid with all cells dead (false)

### `public ComSciLife(int rows, int cols, boolean[][] initialState)`
**Overloaded Constructor** - Initializes the game with a specific starting pattern.
- Parameters: `rows` - number of rows, `cols` - number of columns, `initialState` - a 2D array containing the initial configuration
- Should center the initial state in the grid
- This constructor is used for testing specific patterns

### `public void randomize()`
Randomly sets each cell in the grid to either alive or dead. Use `Math.random()` to generate random values. Approximately 30-40% of cells should be alive for interesting patterns.

### `public void setCell(int row, int col, boolean alive)`
Sets the state of a specific cell.
- Parameters: `row` - row index, `col` - column index, `alive` - the new state

### `public boolean getCell(int row, int col)`
Returns the state of a cell at the specified position.
- Parameters: `row` - row index, `col` - column index
- Returns: `true` if alive, `false` if dead

### `private int countNeighbors(int row, int col)`
Counts the number of living neighbors around a given cell. A cell has 8 possible neighbors (up, down, left, right, and 4 diagonals). 

**CRITICAL:** This method must implement wraparound logic. When checking neighbors at the edges:
- If a neighbor position is negative, wrap to the far side (e.g., row -1 becomes rows-1)
- If a neighbor position is >= dimension, wrap to 0 (e.g., col >= cols becomes 0)

Use the modulo operator `%` to handle wraparound elegantly.

- Parameters: `row` - row index, `col` - column index
- Returns: the count of living neighbors (0-8)

### `public void nextGeneration()`
Updates the entire grid to the next generation based on the rules. 

**Important:** You must create a new temporary grid to store the next generation's state, then copy it back to the main grid. If you modify the grid in place, you'll be checking against partially updated cells!

Algorithm:
1. Create a temporary 2D boolean array
2. For each cell in the current grid:
   - Count its living neighbors (using wraparound logic)
   - Apply the rules to determine if it lives or dies
   - Store the result in the temporary array
3. Copy the temporary array back to the main grid

### `public String toString()`
Returns a string representation of the grid for display.
- Use `■` (or `O`) for living cells
- Use `·` (or `.`) for dead cells
- Include newline characters between rows
- Returns: a formatted string of the entire grid

## Pattern Categories

### Still Lifes
Patterns that don't change over time:
- **Block**: 2×2 square of living cells
- **Beehive**: 6 cells in a hexagonal shape
- **Loaf**: 7 cells in a loaf shape
- **Boat**: 5 cells forming a boat

### Oscillators
Patterns that return to their initial state after a fixed number of generations:
- **Blinker**: 3 cells in a row (period 2)
- **Toad**: 6 cells forming two rows (period 2)
- **Beacon**: 6 cells forming a beacon (period 2)
- **Pulsar**: 48 cells in a symmetric pattern (period 3)

### Spaceships
Patterns that translate across the grid:
- **Glider**: 5 cells that move diagonally (period 4)
- **Lightweight Spaceship (LWSS)**: 9 cells that move horizontally (period 4)

## Testing Your Implementation

1. Use the Main.java testing menu to verify each pattern type
2. Watch still lifes to ensure they remain unchanged
3. Watch oscillators to verify they return to initial state
4. Watch spaceships to ensure they move across the grid and wrap around edges
5. Test the wraparound by placing patterns near edges

## Tips

- Remember that array indices start at 0
- Use modulo (`%`) for wraparound: `(row + rows) % rows` handles negative wrapping
- The formula `(index + offset + dimension) % dimension` handles both positive and negative wraparound
- Test each method individually before running the full simulation
- Watch for off-by-one errors in the overloaded constructor when centering patterns

## Grading Criteria

- Constructor properly initializes grid (5%)
- Overloaded constructor centers patterns correctly (10%)
- randomize() creates varied initial states (5%)
- setCell() and getCell() work correctly (5%)
- countNeighbors() accurately counts all 8 neighbors WITH wraparound (30%)
- nextGeneration() correctly applies all rules (30%)
- toString() produces readable output (5%)
- Wraparound functionality works correctly (5%)
- Code style and documentation (5%)

## Bonus Challenges

- Add color to distinguish cell age
- Track statistics (population over time, generation count)
- Implement pattern detection (detecting when a pattern stabilizes)
- Create your own unique patterns

Good luck!