# 🎮 Java Snake Game - Gameplay Guide

## Overview
This is a comprehensive guide to understanding and playing the Java Snake Game. The game is a modern implementation of the classic Snake game with enhanced graphics and smooth gameplay mechanics.

## 🕹️ Game Controls

### Movement Controls
- **W Key**: Move snake UP ⬆️
- **A Key**: Move snake LEFT ⬅️  
- **S Key**: Move snake DOWN ⬇️
- **D Key**: Move snake RIGHT ➡️

### System Controls
- **Ctrl + C**: Quit the game at any time
- **Any other key**: No effect (ignored)

## 🎯 Game Objectives

### Primary Goal
**Eat as much food as possible to grow your snake!**

### Win Condition
Fill the entire 10x10 game grid with your snake body. This requires eating exactly **99 food items** (since you start with 1 segment).

### Lose Conditions
1. **Wall Collision**: Snake hits the yellow boundary walls
2. **Self Collision**: Snake runs into its own body

## 🎨 Visual Elements

### Game Board
- **Size**: 10x10 grid (100 total spaces)
- **Borders**: Yellow `#` characters forming the boundary
- **Background**: Black empty spaces

### Game Objects
- **Snake Head**: Green `*` symbol (first segment)
- **Snake Body**: Green `*` symbols (following segments)
- **Food**: Red `@` symbol
- **Empty Space**: Black background

## 📋 Gameplay Mechanics

### Snake Movement
1. **Continuous Motion**: Snake moves automatically every 400ms
2. **Direction Control**: WASD keys change direction instantly
3. **No Reverse**: Cannot move directly backwards into body
4. **Momentum**: Snake continues moving in current direction

### Food System
1. **Random Generation**: Food appears at random empty positions
2. **Collision Detection**: Food regenerates when eaten
3. **Growth Trigger**: Each food eaten adds one segment to snake body
4. **Smart Placement**: Food never spawns on snake body

### Collision Detection
1. **Boundary Check**: Detects when snake hits walls (coordinates < 0 or >= 10)
2. **Self-Collision**: Checks if head position matches any body segment
3. **Food Detection**: Triggers growth when head reaches food position

## 🚀 Getting Started

### 1. Start the Game
```bash
# Method 1: Use batch scripts
run.bat

# Method 2: Manual compilation and run
compile.bat
java -cp "src;libs\jna-5.13.0.jar" --add-opens java.base/java.lang=ALL-UNNAMED SimpleSnake
```

### 2. Initial Game State
- Snake starts with 1 segment at position (5,5)
- Initial direction is RIGHT
- First food appears randomly on the board
- Score starts at 0

### 3. Playing the Game
- Use WASD keys to control snake direction
- Navigate to the red food symbol to eat it
- Avoid hitting walls or your own body
- Watch your snake grow with each food eaten!

## 🏆 Advanced Tips & Strategies

### Movement Strategies
1. **Plan Ahead**: Think 2-3 moves in advance
2. **Use Edges**: Navigate along walls for better control
3. **Create Space**: Avoid boxing yourself in corners
4. **Spiral Pattern**: Use spiral movements for efficient space usage

### Scoring Strategy
1. **Early Game**: Focus on eating food quickly
2. **Mid Game**: Start planning longer paths
3. **Late Game**: Every move becomes critical - plan carefully

### Common Mistakes to Avoid
1. **Rapid Direction Changes**: Can cause accidental self-collision
2. **Corner Traps**: Getting stuck in corners with no escape
3. **Panic Moves**: Making hasty decisions when space gets tight
4. **Ignoring Body**: Forgetting where your tail extends

## 🎪 Game Features Explained

### Real-time Input Detection
- Uses JNA (Java Native Access) for immediate keypress response
- No need to press Enter - keys register instantly
- Smooth, responsive controls for better gameplay experience

### Dynamic Snake Growth
- Snake body stored in ArrayList for efficient growth
- Each food eaten adds new segment at current tail position
- Body follows head movement with one-frame delay

### Colorful Terminal Display
- ANSI escape codes provide vibrant colors
- Unicode border characters for clean appearance
- Real-time screen updates for smooth animation

### Game Loop Architecture
- Main thread handles display and game logic
- Separate input thread for non-blocking keypress detection
- 400ms timing provides optimal game speed

## 📊 Game Statistics

### Grid Information
- **Total Spaces**: 100 (10x10)
- **Playable Spaces**: 100 (entire grid)
- **Border Spaces**: 36 (perimeter)
- **Inner Spaces**: 64 (non-border)

### Timing Information
- **Game Loop**: 400ms per frame
- **Input Detection**: Real-time (no delay)
- **Animation Speed**: 2.5 moves per second

### Win Condition Math
- **Starting Snake Length**: 1 segment
- **Maximum Snake Length**: 100 segments (full board)
- **Food Items Needed**: 99 pieces
- **Estimated Win Time**: 40+ seconds (skilled player)

## 🛠️ Troubleshooting

### Common Issues

**Controls Not Responding**
- Ensure terminal window has focus
- Check that JNA library is properly loaded
- Verify Windows OS compatibility

**Display Issues**
- Enable ANSI color support in terminal
- Use Command Prompt or PowerShell
- Avoid terminals that don't support colors

**Game Too Fast/Slow**
- Speed is hardcoded to 400ms intervals
- Modify `Thread.sleep(400)` in source code if needed

## 🎉 Enjoy the Game!

Have fun playing the Java Snake Game! Challenge yourself to achieve the perfect score of 99 food items. Good luck! 🐍