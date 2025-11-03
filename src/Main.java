import java.util.Scanner;

public class Main {
    
    // Pattern definitions for testing
    private static final boolean[][] BLOCK = {
        {true, true},
        {true, true}
    };
    
    private static final boolean[][] BEEHIVE = {
        {false, true, true, false},
        {true, false, false, true},
        {false, true, true, false}
    };
    
    private static final boolean[][] LOAF = {
        {false, true, true, false},
        {true, false, false, true},
        {false, true, false, true},
        {false, false, true, false}
    };
    
    private static final boolean[][] BOAT = {
        {true, true, false},
        {true, false, true},
        {false, true, false}
    };
    
    private static final boolean[][] BLINKER = {
        {true, true, true}
    };
    
    private static final boolean[][] TOAD = {
        {false, true, true, true},
        {true, true, true, false}
    };
    
    private static final boolean[][] BEACON = {
        {true, true, false, false},
        {true, true, false, false},
        {false, false, true, true},
        {false, false, true, true}
    };
    
    private static final boolean[][] PULSAR = {
        {false, false, true, true, true, false, false, false, true, true, true, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, false, false},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {false, false, true, true, true, false, false, false, true, true, true, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, true, true, true, false, false, false, true, true, true, false, false},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {true, false, false, false, false, true, false, true, false, false, false, false, true},
        {false, false, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, true, true, true, false, false, false, true, true, true, false, false}
    };
    
    private static final boolean[][] PENTA_DECATHLON = {
        {false, false, true, false, false, false, false, true, false, false},
        {true, true, false, true, true, true, true, false, true, true},
        {false, false, true, false, false, false, false, true, false, false}
    };
    
    private static final boolean[][] GLIDER = {
        {false, true, false},
        {false, false, true},
        {true, true, true}
    };
    
    private static final boolean[][] LWSS = {
        {true, false, false, true, false},
        {false, false, false, false, true},
        {true, false, false, false, true},
        {false, true, true, true, true}
    };
    
    private static final boolean[][] GOSPER_GLIDER_GUN = {
        {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, false, true, true, false, false, false, false, false, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, true, true},
        {false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, true, false, false, false, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, true, true},
        {true, true, false, false, false, false, false, false, false, false, true, false, false, false, false, false, true, false, false, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false},
        {true, true, false, false, false, false, false, false, false, false, true, false, false, false, true, false, true, true, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, true, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false},
        {false, false, false, false, false, false, false, false, false, false, false, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false}
    };
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("\n===========================================");
            System.out.println("   LIFE OF COMPUTER SCIENCE - Simulator   ");
            System.out.println("===========================================\n");
            
            System.out.println("Select a test pattern:\n");
            System.out.println("STILL LIFES (patterns that don't change):");
            System.out.println("  1. Block");
            System.out.println("  2. Beehive");
            System.out.println("  3. Loaf");
            System.out.println("  4. Boat");
            System.out.println("\nOSCILLATORS (patterns that repeat):");
            System.out.println("  5. Blinker (period 2)");
            System.out.println("  6. Toad (period 2)");
            System.out.println("  7. Beacon (period 2)");
            System.out.println("  8. Pulsar (period 3)");
            System.out.println("  9. Penta-decathlon (period 15)");
            System.out.println("\nSPACESHIPS (patterns that move):");
            System.out.println(" 10. Glider");
            System.out.println(" 11. Lightweight Spaceship (LWSS)");
            System.out.println("\nCOMPLEX PATTERNS:");
            System.out.println(" 12. Gosper Glider Gun (creates gliders)");
            System.out.println("\nOTHER:");
            System.out.println(" 13. Random pattern");
            System.out.println(" 14. Exit");
            
            System.out.print("\nEnter your choice (1-14): ");
            int choice = scanner.nextInt();
            
            if (choice == 14) {
                System.out.println("Goodbye!");
                running = false;
                continue;
            }
            
            ComSciLife game;
            String patternName;
            int generations;
            
            switch (choice) {
                case 1:
                    game = new ComSciLife(20, 40, BLOCK);
                    patternName = "Block (Still Life)";
                    generations = 100;
                    break;
                case 2:
                    game = new ComSciLife(20, 40, BEEHIVE);
                    patternName = "Beehive (Still Life)";
                    generations = 100;
                    break;
                case 3:
                    game = new ComSciLife(20, 40, LOAF);
                    patternName = "Loaf (Still Life)";
                    generations = 100;
                    break;
                case 4:
                    game = new ComSciLife(20, 40, BOAT);
                    patternName = "Boat (Still Life)";
                    generations = 100;
                    break;
                case 5:
                    game = new ComSciLife(20, 40, BLINKER);
                    patternName = "Blinker (Oscillator - Period 2)";
                    generations = 40;
                    break;
                case 6:
                    game = new ComSciLife(20, 40, TOAD);
                    patternName = "Toad (Oscillator - Period 2)";
                    generations = 40;
                    break;
                case 7:
                    game = new ComSciLife(20, 40, BEACON);
                    patternName = "Beacon (Oscillator - Period 2)";
                    generations = 40;
                    break;
                case 8:
                    game = new ComSciLife(30, 50, PULSAR);
                    patternName = "Pulsar (Oscillator - Period 3)";
                    generations = 60;
                    break;
                case 9:
                    game = new ComSciLife(25, 45, PENTA_DECATHLON);
                    patternName = "Penta-decathlon (Oscillator - Period 15)";
                    generations = 120;
                    break;
                case 10:
                    game = new ComSciLife(20, 40, GLIDER);
                    patternName = "Glider (Spaceship)";
                    generations = 160;
                    break;
                case 11:
                    game = new ComSciLife(20, 40, LWSS);
                    patternName = "Lightweight Spaceship";
                    generations = 160;
                    break;
                case 12:
                    game = new ComSciLife(40, 80, GOSPER_GLIDER_GUN);
                    patternName = "Gosper Glider Gun (Glider Generator)";
                    generations = 600;
                    break;
                case 13:
                    game = new ComSciLife(25, 60);
                    game.randomize();
                    patternName = "Random Pattern";
                    generations = 400;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
                    continue;
            }
            
            System.out.println("\nStarting simulation of: " + patternName);
            System.out.println("Watch for wraparound at the edges!");
            System.out.println("Press Ctrl+C to stop early...\n");
            
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            // Run the simulation
            for (int i = 0; i < generations; i++) {
                clearScreen();
                
                System.out.println("Life of Computer Science - " + patternName);
                System.out.println("Generation: " + i);
                System.out.println("=".repeat(60));
                System.out.println(game.toString());
                
                game.nextGeneration();
                sleep(125);
            }
            
            System.out.println("\nSimulation complete!");
            System.out.println("\nPattern Analysis:");
            System.out.println("- Still lifes should remain unchanged");
            System.out.println("- Oscillators should return to their initial state periodically");
            System.out.println("- Spaceships should move across the grid and wrap around edges");
            System.out.println("\nPress Enter to return to menu...");
            
            try {
                scanner.nextLine(); // Consume the newline from nextInt()
                scanner.nextLine(); // Wait for user to press Enter
            } catch (Exception e) {
                // Just continue if there's an issue
            }
        }
        
        scanner.close();
    }
    
    /**
     * Clears the terminal screen.
     * Works on most Unix-based systems and Windows 10+.
     */
    private static void clearScreen() {
        try {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    /**
     * Pauses execution for the specified number of milliseconds.
     * 
     * @param milliseconds The number of milliseconds to sleep
     */
    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            System.err.println("Sleep interrupted: " + e.getMessage());
        }
    }
}