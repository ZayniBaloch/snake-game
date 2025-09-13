# 🐍 Java Snake Game

A colorful, terminal-based Snake Game built in Java using Object-Oriented Programming. Enhanced version based on proven C game logic with added graphics, features, and improved architecture.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Platform](https://img.shields.io/badge/Platform-Windows-blue.svg)

## 🎯 Features

### ✨ Enhanced Gameplay
- **Growing Snake**: Snake increases in length when eating food
- **Real-time Input**: Smooth keypress detection using JNA (Java Native Access)
- **Collision Detection**: Boundary and self-collision with game over mechanics
- **Dynamic Food**: Food regenerates at random positions avoiding snake body

### 🎨 Visual Enhancements
- **Colorful Display**: ANSI color codes for vibrant terminal graphics
- **Unicode Borders**: Beautiful game boundaries using extended ASCII
- **Real-time Updates**: Smooth game loop with 400ms refresh rate
- **Clear Graphics**: 10x10 game grid with distinct snake and food symbols

### 🛠️ Technical Features
- **Object-Oriented Design**: Separate Snake, Food, and Game classes
- **Multithreading**: Non-blocking keypress detection
- **Cross-platform Compatibility**: JNA library for Windows native calls
- **ArrayList Implementation**: Dynamic snake body management

## 🎮 Gameplay

- **Controls**: Use `W`, `A`, `S`, `D` keys to move (Up, Left, Down, Right)
- **Objective**: Eat the red food (`@`) to grow your snake
- **Win Condition**: Fill the entire 10x10 grid
- **Game Over**: Collision with walls or snake body

## 📋 Requirements

- **Java SE 8+** (Java Development Kit)
- **Windows OS** (for JNA native calls)
- **Terminal/Command Prompt** with ANSI color support

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/java-snake-game.git
cd java-snake-game
```

### 2. Compile the Game
```bash
# Navigate to source directory
cd src

# Compile with JNA library (suppresses Windows API warnings)
javac -cp "..\libs\jna-5.13.0.jar" *.java
```

### 3. Run the Game
```bash
# Run with proper JNA flags for Windows API access
java -cp ".;..\libs\jna-5.13.0.jar" --enable-native-access=ALL-UNNAMED SimpleSnake
```

### 🎯 Quick Start (Windows)
Use the provided batch scripts:
```bash
# Compile
scripts\compile.bat

# Run
scripts\run.bat
```

## 📁 Project Structure

```
java-snake-game/
├── src/                    # Source code
│   ├── SimpleSnake.java    # Main game controller
│   ├── Snake.java          # Snake entity class
│   └── Food.java           # Food management class
├── libs/                   # External libraries
│   └── jna-5.13.0.jar     # JNA library for Windows API
├── docs/                   # Documentation
│   ├── GAMEPLAY_GUIDE.md  # Player guide and strategies
│   └── TECHNICAL_DOCS.md  # Architecture and implementation
├── scripts/                # Build automation
│   ├── compile.bat        # Compilation with JNA
│   └── run.bat            # Execution with proper flags
├── .gitignore             # Git ignore patterns
├── LICENSE                # MIT License
└── README.md              # Project overview (this file)
```

## 🎲 How to Play

1. **Start**: Run the game using the installation steps above
2. **Move**: Use WASD keys to control snake direction
   - `W`: Move Up ⬆️
   - `A`: Move Left ⬅️
   - `S`: Move Down ⬇️
   - `D`: Move Right ➡️
3. **Eat**: Navigate to the red food symbol (`@`) to grow
4. **Avoid**: Don't hit the borders (yellow `#`) or your own body
5. **Win**: Fill the entire grid to complete the game!

## 🔧 Technical Details

### Core Technologies
- **Java SE**: Main programming language
- **JNA (Java Native Access)**: For real-time keypress detection
- **ANSI Escape Codes**: Terminal colorization and cursor control
- **Multithreading**: Separate input handling thread

### Game Architecture
- **SimpleSnake.java**: Game loop, display rendering, input handling
- **Snake.java**: Snake movement, growth, collision detection
- **Food.java**: Food generation and position management

### Key Features Implementation
- **Growing Mechanism**: ArrayList<int[]> for dynamic body management
- **Collision Detection**: Boundary and self-intersection checking  
- **Input System**: Non-blocking keypress with JNA native calls
- **Rendering**: ANSI colors with Unicode border characters

## 🎨 Game Display

The game features a colorful terminal display:
- 🟨 **Yellow Borders**: Game boundaries (`#`)
- 🟢 **Green Snake**: Snake body segments (`*`)
- 🔴 **Red Food**: Food items (`@`)
- ⚫ **Black Background**: Empty game space

## 🐛 Troubleshooting

### Common Issues

**JNA Warnings**: The game uses Windows C++ API for input handling. Use proper flags:
```bash
# Correct flag to suppress Windows API access warnings
java -cp ".;libs\jna-5.13.0.jar" --enable-native-access=ALL-UNNAMED SimpleSnake
```

**Compilation Errors**: Ensure JNA library is in classpath:
```bash
javac -cp "libs\jna-5.13.0.jar" src\*.java
```

**Why Windows API?**: This implementation uses C-style input handling (_kbhit, _getch) because:
- Translated from original C version of Snake game
- Non-blocking keypress detection for real-time gameplay  
- Familiar C programming approach rather than Java event listeners
- Direct Windows API access for immediate response

**Controls Not Working**: Make sure terminal has focus and supports keypress detection

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## � Design Philosophy

### Why Windows C++ API Instead of Java Event Listeners?

This implementation deliberately uses **JNA (Java Native Access)** to call Windows C++ API functions rather than traditional Java event listeners for several reasons:

#### 🔄 **C Logic Foundation**
- **Core Logic Source**: Built upon game logic from an earlier C Snake implementation
- **Enhanced Implementation**: Not a direct translation, but uses proven C game logic as foundation
- **OOP Evolution**: Applied Object-Oriented Programming principles to enhance the original C logic
- **Feature Enhancement**: Added graphics, colors, and extra features beyond the original C version

#### ⚡ **Technical Advantages**  
- **Non-blocking Input**: `_kbhit()` and `_getch()` provide immediate keypress detection
- **Real-time Response**: No buffering delays common with Java Scanner/event systems
- **Game Loop Friendly**: Integrates seamlessly with continuous game loop architecture
- **Lightweight**: Minimal overhead compared to Swing/AWT event handling

#### 🛠️ **Implementation Choice**
```java
// C-style approach used in this game
if (Msvcrt.INSTANCE._kbhit() != 0) {
    int key = Msvcrt.INSTANCE._getch();
    // Immediate response, no event queue
}

// vs Traditional Java approach
// KeyListener, Scanner, or other event-driven methods
// (not used here to maintain C-like behavior)
```

## 🎉 Acknowledgments

- **Original C Snake Logic**: Core game mechanics and algorithms foundation
- **Java OOP Enhancement**: Object-oriented design improvements and feature additions
- **JNA Library**: Enabling seamless Windows C++ API integration  
- **ANSI Colors**: Beautiful terminal graphics enhancement (new in Java version)
- **C Programming Experience**: Inspiration for maintaining C-style input handling

## � Development Evolution

### 🔄 From C to Java Enhancement

**Phase 1 - Original C Implementation**:
- Basic Snake game logic and algorithms
- Simple terminal-based gameplay
- Windows API for input handling
- Core mechanics: movement, collision, food generation

**Phase 2 - Java Enhancement** (This Project):
- **Object-Oriented Design**: Separate Snake, Food, and Game classes
- **Visual Enhancements**: ANSI colors, Unicode borders, improved graphics
- **Feature Additions**: Growing snake mechanics, enhanced collision detection
- **Code Structure**: Better organization, maintainability, and extensibility
- **Input Consistency**: Maintained C-style input handling for performance
- **Documentation**: Comprehensive guides and technical documentation

### 🎯 Enhancement Highlights
- **Graphics**: Added colorful ANSI terminal display (not in original C)
- **Architecture**: Applied OOP principles for better code organization  
- **Features**: Enhanced snake growth, improved food generation, better game flow
- **User Experience**: Clear documentation, easy compilation/run scripts
- **Maintainability**: Clean class separation, comprehensive commenting

## �🔮 Future Enhancements

- [ ] Score tracking system
- [ ] Multiple difficulty levels
- [ ] Save/load high scores
- [ ] Sound effects
- [ ] Multiplayer support
- [ ] Different game modes

---

**Made with ❤️ and Java** | **Happy Coding! 🐍**