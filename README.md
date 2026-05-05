# Life Simulator - Pure Java Edition

A comprehensive life simulation game built entirely in pure Java with no external dependencies. Features a rich Swing GUI with dark theme, career progression, education system, relationships, inventory management, and random life events.

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Dependencies](https://img.shields.io/badge/Dependencies-None-green)
![License](https://img.shields.io/badge/License-MIT-yellow)

## Features

### Core Gameplay
- **Character Stats** — Health, Energy, Hunger, Happiness, Intelligence, Fitness, Charisma
- **Day/Night Cycle** — Time progresses as you perform actions
- **Aging System** — Your character ages as days pass, with increasing mortality risk after 60
- **Dynamic Stat Degradation** — Stats decrease over time; neglecting hunger damages health

### Career System
- **18 unique jobs** from Fast Food Worker to CEO
- **Performance-based earnings** — salary multiplied by performance, energy, and fitness
- **Job requirements** — intelligence, charisma, and education prerequisites
- **Career progression** — gain experience and performance ratings over time

### Education System
- **6 education levels**: None → High School → College → University → Master's → PhD
- **Progressive enrollment** — each level has intelligence and cost requirements
- **Study to graduate** — repeated study sessions progress toward graduation
- **Unlocks careers** — higher education unlocks better-paying jobs

### Relationship System
- **Meet new people** through socializing and random events
- **Relationship types**: Friend → Best Friend → Partner → Spouse (and Rival!)
- **Affection system** — relationships grow through interaction and decay through neglect
- **30 unique character names** for NPCs

### Shop & Inventory
- **28 purchasable items** across 6 categories:
  - Food (restore hunger/energy)
  - Medicine (restore health)
  - Books (boost intelligence)
  - Entertainment (boost happiness)
  - Fitness equipment (boost fitness)
  - Luxury items (large happiness boosts)
- **Use items** from inventory for instant stat boosts

### Random Events (25 unique events)
- Found money, lost wallet, got sick, won lottery
- Car accidents, job promotions, new friendships
- Inheritances, food poisoning, getting fired
- Birthday parties, robberies, volunteer work
- Tax refunds, unexpected bills, and more!

### Modern Dark Theme GUI
- Sleek dark color scheme with colored stat bars
- Color-coded event log (success/failure/events/headers)
- Interactive dialogs for shop, career, education, inventory, relationships
- Menu bar with game controls, view options, and help

## Requirements

- **Java 17** or higher (uses text blocks, switch expressions, and enhanced switch)
- No build tools required (no Gradle, Maven, or Ant)
- No external libraries or dependencies

## Quick Start

### Compile & Run

```bash
# Make scripts executable
chmod +x compile.sh run.sh

# Compile the game
./compile.sh

# Run the game
./run.sh
```

### Manual Compilation

```bash
# Create output directory
mkdir -p out

# Compile all source files
javac -d out $(find src -name "*.java")

# Run the game
java -cp out com.lifesim.LifeSimGame
```

## How to Play

1. **Create your character** — Enter your name to begin
2. **Manage your stats** — Keep Health, Energy, and Hunger above critical levels
3. **Get a job** — Click "Career" to apply for available positions
4. **Earn money** — Click "Work" to earn a daily wage
5. **Improve yourself** — Study, exercise, and socialize to boost stats
6. **Buy items** — Visit the "Shop" to purchase stat-boosting items
7. **Advance education** — Enroll and study to unlock better careers
8. **Survive and thrive!** — Balance all your needs to live as long as possible

### Tips
- Get a job as soon as possible to earn money
- Keep hunger above 15 to avoid health damage
- Study regularly to improve intelligence and unlock career paths
- Socialize to boost charisma (needed for many jobs)
- Visit the doctor if health drops low
- Buy items from the shop for quick stat boosts
- Watch for random events — some are beneficial, others harmful!

## Project Structure

```
life-simulation-game/
├── src/
│   └── com/lifesim/
│       ├── LifeSimGame.java              # Main entry point
│       ├── model/
│       │   ├── Person.java               # Player character
│       │   ├── Stats.java                # Character statistics
│       │   ├── Career.java               # Job/career system
│       │   ├── Education.java            # Education levels
│       │   ├── Item.java                 # Shop items
│       │   ├── Inventory.java            # Item management
│       │   └── Relationship.java         # NPC relationships
│       ├── engine/
│       │   ├── GameEngine.java           # Core game logic
│       │   ├── EventSystem.java          # Random events
│       │   └── ActionResult.java         # Action outcomes
│       └── gui/
│           ├── MainFrame.java            # Main window
│           ├── StatsPanel.java           # Stat bars display
│           ├── ActionPanel.java          # Action buttons
│           ├── EventLogPanel.java        # Scrolling event log
│           ├── StatusBar.java            # Top info bar
│           ├── ShopDialog.java           # Shop interface
│           ├── CareerDialog.java         # Career center
│           ├── InventoryDialog.java      # Inventory management
│           ├── CharacterCreationDialog.java  # New game dialog
│           └── RelationshipsDialog.java  # Relationships view
├── compile.sh                            # Compile script
├── run.sh                                # Run script
└── README.md                             # This file
```

## Architecture

The game follows a clean **MVC-like architecture**:

- **Model** (`com.lifesim.model`) — Data classes representing game state
- **Engine** (`com.lifesim.engine`) — Game logic, actions, and events
- **GUI** (`com.lifesim.gui`) — Swing-based user interface

All classes are `Serializable` for potential future save/load support.

## License

MIT License — feel free to modify and distribute!
