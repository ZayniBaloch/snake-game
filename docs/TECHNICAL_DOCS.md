# 🔧 Java Snake Game - Technical Documentation

## Architecture Overview

The Java Snake Game follows an object-oriented design pattern with three main classes handling different aspects of the game functionality.

## 📁 Project Structure

```
java-snake-game/
├── src/
│   ├── SimpleSnake.java    # Main game controller & display engine
│   ├── Snake.java          # Snake entity with movement & collision logic  
│   └── Food.java           # Food generation & management system
├── libs/
│   └── jna-5.13.0.jar     # Java Native Access library
├── docs/
│   ├── GAMEPLAY_GUIDE.md  # Player documentation
│   └── TECHNICAL_DOCS.md  # This technical reference
├── scripts/
│   ├── compile.bat        # Automated compilation
│   └── run.bat            # Game launcher with proper JVM flags
└── [Root batch files for convenience]
```

## 🏗️ Class Architecture

### SimpleSnake.java - Main Game Controller

**Purpose**: Central game engine handling display, input, and game loop coordination.

**Key Components**:
- **Game Loop**: 400ms interval timing for smooth gameplay
- **Display Engine**: ANSI color rendering with Unicode borders
- **Input System**: Multithreaded keypress detection via JNA
- **Game State**: Win/lose condition checking and game flow control

**Core Methods**:
```java
public static void main(String[] args)           // Entry point & game initialization
public static void print()                      // Render game board with ANSI colors
public static void updatePosition()             // Process snake movement & food collision
public static void clearScreen()                // Terminal screen clearing utility
```

**Technical Features**:
- **Multithreading**: Separate input thread prevents blocking
- **Native Integration**: JNA library for Windows _kbhit() and _getch()
- **ANSI Rendering**: Color codes for visual enhancement
- **Memory Management**: Efficient 2D char array for game board

### Snake.java - Snake Entity Management

**Purpose**: Encapsulates snake behavior, movement logic, and collision detection.

**Data Structure**:
```java
private ArrayList<int[]> body;    // Dynamic body storage as coordinate arrays
private char direction;           // Current movement direction (W/A/S/D)
```

**Core Methods**:
```java
public Snake(int row, int col, char dir)         // Constructor with initial position
public void move(boolean grow)                   // Movement with optional growth
public boolean checkCollision(int rows, int cols) // Boundary & self-collision detection
public ArrayList<int[]> getBody()               // Body coordinate access
public void setDirection(char dir)              // Direction control interface
```

**Algorithm Details**:
- **Movement**: Head advances, tail follows (or extends if growing)
- **Growth**: ArrayList.add() appends new segment during food consumption
- **Collision**: Iterative body checking with boundary validation

### Food.java - Food Management System

**Purpose**: Handles food generation, positioning, and collision avoidance.

**Data Structure**:
```java
private int row, col;    // Current food coordinates
```

**Core Methods**:
```java
public Food()                                   // Random initial placement
public void regenerate(ArrayList<int[]> snakeBody) // Smart repositioning avoiding snake
public int getRow(), public int getCol()        // Position accessors
```

**Algorithm Details**:
- **Random Generation**: Math.random() with modulo for grid bounds
- **Collision Avoidance**: Iterative checking against all snake body segments
- **Validation Loop**: Continues generation until clear position found

## 🧵 Threading Architecture

### Main Thread Responsibilities
1. **Game Loop Execution**: Core timing and state management
2. **Display Rendering**: ANSI output and screen updates
3. **Logic Processing**: Snake movement, collision detection, win/lose conditions

### Input Thread Responsibilities
1. **Keypress Detection**: Non-blocking input capture via JNA
2. **Direction Validation**: Prevents reverse movement into snake body
3. **Real-time Response**: Immediate direction changes without game loop delay

### Thread Synchronization
- **Shared Variables**: Direction changes are atomic char operations
- **No Explicit Locking**: Simple data types provide thread safety
- **Event-Driven**: Input thread modifies, main thread reads

## 🎮 Input System Implementation

### JNA Native Integration
```java
interface Msvcrt extends Library {
    Msvcrt INSTANCE = (Msvcrt) Native.loadLibrary("msvcrt", Msvcrt.class);
    int _kbhit();           // Check if key is pressed
    int _getch();           // Get pressed key without Enter
}
```

### Input Processing Logic
1. **Detection**: Continuous _kbhit() polling in separate thread
2. **Capture**: _getch() retrieves actual keypress
3. **Validation**: Ensures valid WASD input and prevents reverse movement
4. **Application**: Direction immediately updates for next game loop iteration

### Platform Dependencies
- **Windows Only**: Relies on msvcrt.dll native library
- **JNA Requirement**: Java Native Access for native method calls
- **JVM Flags**: `--enable-native-access=ALL-UNNAMED` for proper native access

### Why Windows C++ API Over Java Event Listeners?

**Design Philosophy**: This implementation deliberately uses Windows C++ API calls rather than Java's traditional event handling systems.

**Historical Context**:
- **C Logic Foundation**: Built upon core game logic from earlier C Snake implementation
- **Enhanced Evolution**: Not direct translation, but enhanced version using proven C algorithms
- **OOP Integration**: Applied Object-Oriented Programming to improve code structure
- **Feature Expansion**: Added graphics, colors, and enhanced gameplay beyond original C version
- **Input Consistency**: Maintained C-style input handling for familiarity and performance

**Technical Advantages**:
```java
// Current approach - C-style non-blocking input
if (Msvcrt.INSTANCE._kbhit() != 0) {
    int key = Msvcrt.INSTANCE._getch();
    // Immediate, no buffering delays
}

// Alternative Java approach (NOT used)
// Scanner scanner = new Scanner(System.in);
// KeyListener, ActionListener, etc.
// Involves event queuing and potential delays
```

**Performance Benefits**:
- **Zero Latency**: Direct hardware interrupt handling
- **Non-blocking**: Game loop continues regardless of input state  
- **Real-time Response**: No event queue processing overhead
- **Memory Efficient**: No event object creation/garbage collection

## 🎨 Display System

### ANSI Color Implementation
```java
// Color constants for terminal output
public static final String RESET = "\u001B[0m";      // Reset to default
public static final String RED = "\u001B[31m";        // Food color
public static final String GREEN = "\u001B[32m";      // Snake color  
public static final String YELLOW = "\u001B[33m";     // Border color
public static final String BLACK_BG = "\u001B[40m";   // Background
```

### Rendering Pipeline
1. **Screen Clear**: Cursor positioning and screen clearing
2. **Border Generation**: Unicode characters with ANSI coloring
3. **Entity Placement**: Snake and food positioning with color codes
4. **Buffer Flush**: Immediate output for real-time updates

### Visual Elements
- **Borders**: `#` characters with YELLOW coloring
- **Snake**: `*` characters with GREEN coloring
- **Food**: `@` character with RED coloring
- **Background**: BLACK_BG for contrast

## 🔄 Game Loop Implementation

### Timing Control
```java
Thread.sleep(400);    // 400ms interval = 2.5 FPS
```

### Loop Structure
1. **Input Check**: Process any pending direction changes
2. **Movement**: Advance snake position based on current direction
3. **Collision**: Check boundaries and self-collision
4. **Food Logic**: Detect consumption and trigger regeneration
5. **Display**: Render updated game state
6. **Win/Lose**: Evaluate end conditions

### State Management
- **Continue Condition**: `!gameOver && !gameWon`
- **Win Detection**: Snake body fills entire 10x10 grid (100 segments)
- **Lose Detection**: Collision with walls or self

## 📊 Data Structures & Algorithms

### Snake Body Management
**Data Structure**: `ArrayList<int[]>`
- **Advantages**: Dynamic sizing, efficient insertion/removal
- **Storage**: Each element is int[2] array storing {row, col}
- **Access Pattern**: Head at index 0, tail at last index

### Movement Algorithm
```java
// Pseudocode for snake movement
1. Calculate new head position based on direction
2. Insert new head at ArrayList index 0
3. If growing: keep tail
4. If not growing: remove tail (last element)
5. Update all body segment positions
```

### Collision Detection Algorithm
```java
// Boundary collision
if (newRow < 0 || newRow >= rows || newCol < 0 || newCol >= cols)
    return true;

// Self collision  
for (int[] segment : body)
    if (segment[0] == newRow && segment[1] == newCol)
        return true;
```

## 🚀 Performance Considerations

### Memory Efficiency
- **ArrayList Growth**: Automatic resizing handles dynamic snake length
- **Primitive Arrays**: int[] coordinates minimize object overhead
- **String Constants**: ANSI codes cached as static final strings

### CPU Optimization
- **Loop Minimization**: Single iteration for collision checking
- **Lazy Evaluation**: Early returns in collision detection
- **Efficient Rendering**: Direct console output without buffering frameworks

### I/O Performance
- **Native Calls**: Direct OS integration via JNA for minimal latency
- **Unbuffered Output**: Immediate screen updates for responsive display
- **Minimal String Concatenation**: Reduced garbage collection overhead

## 🔧 Build System

### Compilation Process
```bash
javac -cp "libs\jna-5.13.0.jar" src\*.java
```
- **Classpath**: Includes JNA library for native method resolution
- **Source Directory**: Compiles all Java files in src/ directory
- **Output**: Class files generated in same directory as source

### Runtime Execution
```bash
java -cp "src;libs\jna-5.13.0.jar" --add-opens java.base/java.lang=ALL-UNNAMED SimpleSnake
```
- **Classpath**: Both compiled classes and JNA library
- **JVM Flags**: Required for Java 9+ module system compatibility
- **Entry Point**: SimpleSnake.main() method

### Dependencies
- **Core**: Java SE 8+ (Standard Edition)
- **External**: JNA 5.13.0 for native Windows API access
- **Platform**: Windows OS for msvcrt.dll integration

## 🐛 Error Handling

## 🛠️ Build Instructions

### Correct Compilation Commands
```bash
# Step 1: Navigate to project root
cd C:\path\to\SnakeGame

# Step 2: Compile with JNA in classpath (no special flags needed)
javac -cp "libs\jna-5.13.0.jar" src\*.java

# Step 3: Run with native access permissions (CRITICAL for JNA)
java -cp "src;libs\jna-5.13.0.jar" --enable-native-access=ALL-UNNAMED SimpleSnake
```

### Why These Specific Flags?
- **`--enable-native-access=ALL-UNNAMED`**: Required for JNA to access Windows C++ API
- **Classpath Order**: `src` first, then JNA library with semicolon separator  
- **No Compilation Flags**: Native access only needed at runtime, not compile-time

### Common Flag Mistakes
```bash
# ❌ WRONG - Old Java versions used different flag
java --add-opens java.base/java.lang=ALL-UNNAMED SimpleSnake

# ✅ CORRECT - Modern JNA requires native access flag  
java --enable-native-access=ALL-UNNAMED SimpleSnake
```

## 🐛 Troubleshooting

### Compilation Errors
- **Missing JNA**: Ensure jna-5.13.0.jar in libs/ directory
- **Classpath Issues**: Verify relative paths in compile commands
- **Java Version**: Minimum Java 8 required

### Runtime Errors
- **Native Library**: JNA must successfully load msvcrt.dll
- **Module Access**: JVM flags required for Java 9+ compatibility
- **Terminal Support**: ANSI colors may not work in all terminals

### Exception Handling
- **Native Calls**: JNA provides automatic error handling for Windows API
- **Array Bounds**: Game logic prevents index out of bounds conditions  
- **Input Validation**: Only WASD keys processed, others ignored

## 🔮 Extension Possibilities

### Feature Enhancements
1. **Score System**: Track points and high scores
2. **Difficulty Levels**: Adjustable speed settings
3. **Multiple Food**: Several food items simultaneously
4. **Power-ups**: Special food with different effects
5. **Obstacles**: Static barriers for increased difficulty

### Technical Improvements
1. **Cross-platform**: Abstract input system for Linux/Mac support
2. **GUI Version**: Swing or JavaFX graphical interface
3. **Network Play**: Multiplayer functionality
4. **Save/Load**: Game state persistence
5. **Configuration**: External settings file

### Code Quality
1. **Unit Tests**: JUnit test coverage for core logic
2. **Documentation**: Javadoc comments for all methods
3. **Logging**: Debug and error logging framework
4. **Profiling**: Performance measurement and optimization

## 📚 Learning Outcomes

This project demonstrates key computer science concepts:

- **Object-Oriented Programming**: Encapsulation, inheritance, polymorphism
- **Data Structures**: Dynamic arrays, coordinate systems, state management
- **Algorithms**: Collision detection, pathfinding, random generation
- **Threading**: Concurrent programming, thread safety
- **Native Integration**: JNI/JNA for system-level programming
- **Terminal Programming**: ANSI escape codes, cursor control
- **Game Development**: Game loops, real-time input, state machines

Perfect for intermediate Java developers looking to understand game development fundamentals and system programming concepts!