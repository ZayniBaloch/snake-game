//M zain ul abideen asghar(fa23-bcs-092)
//Sardar sameer (fa23-bcs-123)
//M ahtisham Abbasi(fa23-bcs-149)


import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.ArrayList;
import java.util.EventListener;

public class SimpleSnake implements EventListener{
    // Windows API for keypress detection
    public interface Msvcrt extends Library {
        Msvcrt INSTANCE = (Msvcrt) Native.loadLibrary("msvcrt", Msvcrt.class);
        int _kbhit();
        int _getch();
    }
    
    // Game variables 
    w- 
    static char[][] arr = new char[10][10];
    static Snake snake = new Snake(9, 9); // Start at bottom-right corner
    static Food food; // Will be initialized in main
    static int score = 0;
    static boolean flag = false;
    static char currentDirection = '\0';
    
    // Print function  
    static void print() {
        // ANSI color codes for colorful borders
        String CYAN = "\033[96m";     
        String YELLOW = "\033[93m";   
        String RESET = "\033[0m";     
        String GREEN = "\033[92m";    
        String RED = "\033[91m";      
        String BOLD = "\033[1m";      
        
        // Clear any previous colors and print score with style
        System.out.print(RESET);
        System.out.println(YELLOW + BOLD + "    SNAKE GAME - Score: " + score + "    " + RESET);
        
        // Top border -
        System.out.println(CYAN + "┌──────────────────────────────┐" + RESET);
        
        for (int i = 0; i < 10; i++) {
            System.out.print(CYAN + "│" + RESET);
            for (int j = 0; j < 10; j++) {
                char cell = arr[i][j];
                if (cell == '*') {
                    System.out.print(GREEN + " * " + RESET); // Green food
                } else if (cell == 'o') {
                    System.out.print(RED + " ■ " + RESET);   // Red snake
                } else {
                    System.out.print("   "); 
                }
            }
            System.out.println(CYAN + "│" + RESET);
        }
        
        // Bottom border - 
        System.out.println(CYAN + "└──────────────────────────────┘" + RESET);
        System.out.println(YELLOW + "    Controls: W(^) A(<) S(v) D(>)    " + RESET);
    }
    
    // Game over check -
    static void terminator() {
        if (snake.isOutOfBounds()) {
            flag = true;
            clearScreen();
            
            // Define color codes locally to avoid errors
            String RED = "\033[91m";
            String YELLOW = "\033[93m";
            String CYAN = "\033[96m";
            String BOLD = "\033[1m";
            String RESET = "\033[0m";
            
            System.out.println();
            System.out.println(RED + BOLD + "┌──────────────────────────────┐" + RESET);
            System.out.println(RED + BOLD + "│          GAME OVER           │" + RESET);
            System.out.println(RED + BOLD + "├──────────────────────────────┤" + RESET);
            System.out.printf(YELLOW + BOLD + "│      Final Score: %-10d │" + RESET + "%n", score);
            System.out.println(CYAN + "│      Thanks for playing!     │" + RESET);
            System.out.println(RED + BOLD + "└──────────────────────────────┘" + RESET);
            System.out.println();
            
          
          
        }
    }
    
    // Movement with growing logic 
    static void updatePosition(char direction) {
        // Clear all current snake positions from array
        for (int[] segment : snake.getBody()) {  // Using int[] arrays
            arr[segment[0]][segment[1]] = '\0';  // segment[0] = row, segment[1] = col
        }
        
        // Check if snake will eat food
        boolean willEatFood = false;
        int nextRow = snake.getRow();
        int nextCol = snake.getCol();
        
        // Calculate next head position
        if (direction == 'a' || direction == 'A') nextCol--;
        else if (direction == 'd' || direction == 'D') nextCol++;
        else if (direction == 'w' || direction == 'W') nextRow--;
        else if (direction == 's' || direction == 'S') nextRow++;
        
        // Check if next position has food
        if (nextRow >= 0 && nextRow < 10 && nextCol >= 0 && nextCol < 10) {
            willEatFood = (arr[nextRow][nextCol] == '*');
        }
        
        // Move snake (will grow if eating food)
        boolean moveSuccessful = snake.move(direction, willEatFood);
        
        // Check for collisions or update score
        if (!moveSuccessful) {
            flag = true; // Self-collision detected
        } else {
            if (willEatFood) {
                score++;
                food.regenerate(arr);
            }
            terminator(); // Check boundary collision
        }
        
        // Update array with new snake positions if game still running
        if (!flag) {
            for (int[] segment : snake.getBody()) {  // Using int[] arrays
                arr[segment[0]][segment[1]] = snake.getSymbol();  // segment[0] = row, segment[1] = col
            }
        }
    }
    
    // Clear screen 
    static void clearScreen() {
        // Use ANSI escape sequences for instant clearing 
        System.out.print("\033[2J\033[H");
        System.out.flush();
    }
    
    public static void main(String[] args) {
        // Initialize snake and food
        food = new Food(arr);
        
        // Place initial snake on array
        for (int[] segment : snake.getBody()) {  // Using int[] arrays
            arr[segment[0]][segment[1]] = snake.getSymbol();  // segment[0] = row, segment[1] = col
        }
        
        print();
        
        // Start keypress detection thread
        Thread keyThread = new Thread(() -> {
            while (!flag) {
                try {
                    if (Msvcrt.INSTANCE._kbhit() != 0) {
                        char direction = (char) Msvcrt.INSTANCE._getch();
                        if (direction == 'w' || direction == 'a' || direction == 's' || direction == 'd') {
                            currentDirection = direction;
                        }
                    }
                    Thread.sleep(10);
                } catch (Exception e) {}
            }
        });
        keyThread.setDaemon(true);
        keyThread.start();
        
         //Main game loop with proper game over handling
        while (!flag) {
            if (currentDirection != '\0') {
                clearScreen();
                updatePosition(currentDirection);
                
                // Only print if game is still running
                if (!flag) {
                    print();
                }
            }
            
            try {
                Thread.sleep(400);  //controlling snake speed using sleep
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}