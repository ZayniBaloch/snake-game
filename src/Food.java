//M zain ul abideen asghar(fa23-bcs-092)
//Sardar sameer (fa23-bcs-123)
//M ahtisham Abbasi(fa23-bcs-149)


public class Food {
    private int row1, col1; // Food position
    private char symbol = '*';
    
    // Constructor with generate logic
    public Food(char[][] arr) {
        generate(arr);
    }
    
    // Random food generation 
    private void generate(char[][] arr) {
        do {
            row1 = (int)(Math.random() * 10);
            col1 = (int)(Math.random() * 10);
        } while (arr[row1][col1] != '\0'); // Check for empty space
        arr[row1][col1] = '*';
    }
    
    // Regenerate food when eaten 
    public void regenerate(char[][] arr) {
        // Clear old food position
        arr[row1][col1] = '\0';
        // Generate new food
        generate(arr);
    }
    
    // Getters 
    public int getRow() { return row1; }
    public int getCol() { return col1; }
    public char getSymbol() { return symbol; }
}