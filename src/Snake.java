//M zain ul abideen asghar(fa23-bcs-092)
//Sardar sameer (fa23-bcs-123)
//M ahtisham Abbasi(fa23-bcs-149)

import java.util.ArrayList;

public class Snake {
    // Simple variables 
    private int headRow, headCol;
    private char symbol = 'o';
    private ArrayList<int[]> body; //  [row, col] pairs
    
    public Snake(int startRow, int startCol) {
        headRow = startRow;
        headCol = startCol;
        body = new ArrayList<>();
        body.add(new int[]{startRow, startCol});
    }
    
    // Simple movement 
    public boolean move(char direction, boolean shouldGrow) {
        // Calculate new head position
        int newRow = headRow, newCol = headCol;
        
        if (direction == 'a' || direction == 'A') newCol--;      // Left
        else if (direction == 'd' || direction == 'D') newCol++; // Right
        else if (direction == 'w' || direction == 'W') newRow--; // Up
        else if (direction == 's' || direction == 'S') newRow++; // Down
        
        // Check self-collision 
        for (int i = 0; i < body.size() - 1; i++) {
            int[] segment = body.get(i);
            if (newRow == segment[0] && newCol == segment[1]) {
                return false; // Hit ourselves!
            }
        }
        
        // Update head position
        headRow = newRow;
        headCol = newCol;
        
        // Add new head to body
        body.add(0, new int[]{headRow, headCol});
        
        // Remove tail (unless growing)
        if (!shouldGrow) {
            body.remove(body.size() - 1);
        }
        
        return true;
    }
    
    //  boundary check
    public boolean isOutOfBounds() {
        return headRow > 9 || headRow < 0 || headCol > 9 || headCol < 0;
    }
    
    //  food collision 
    public boolean ateFood(Food food) {
        return headRow == food.getRow() && headCol == food.getCol();
    }
    
    //  getters
    public int getRow() { return headRow; }
    public int getCol() { return headCol; }
    public char getSymbol() { return symbol; }
    
    // For drawing the body
    public ArrayList<int[]> getBody() { return body; }
}