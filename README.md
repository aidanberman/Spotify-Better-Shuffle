# Spotify Better Shuffle - Created by Aidan Berman

Spotify Better Shuffle is a Java-based application designed to improve Spotify’s default shuffle behavior by creating a more intelligent and less repetitive song order.
Instead of relying on purely random selection, this project analyzes song metadata and applies similarity-based logic to produce a smoother, more intentional 
listening experience.

This project was built as an exploration of algorithmic playlist optimization, data processing, and practical software design using Java and Maven.

## What This Project Does

- Reduces song repetition common in Spotify’s default shuffle
- Identifies and removes duplicate or overly similar tracks
- Reorders songs to improve listening flow
- Provides a GUI for interacting with the shuffle process
- Demonstrates real-world use of data-driven decision making

## How It Works

1. **Song Data Input**
   - Song metadata is provided via a JSON file (exported from Spotify Developer tooLS).
   - Metadata may include song name, artist, album, and other attributes.

2. **Duplicate Detection**
   - The `DuplicateRemover` module scans the dataset to identify duplicate or near-duplicate songs.
   - Duplicates are filtered out to prevent clustering of similar tracks.

3. **Shuffle Optimization**
   - Songs are reordered using custom logic instead of pure randomness.
   - The goal is to maximize variation between consecutive songs while maintaining musical cohesion.

4. **Graphical User Interface**
   - A Java-based GUI allows users to load data and run the shuffle process interactively.
   - This makes the tool usable without command-line interaction.
  
## Tech Stack

- **Java**
- **Maven**
- **JSON (for song data)**
- **Swing / Java GUI**
- **Git & GitHub**

## How To Run

### Prerequisites
- Java 17+ (or compatible JDK)
- Maven installed
- Git (optional, for cloning)

### Clone the Repository

bash
git clone https://github.com/aidanberman/Spotify-Better-Shuffle.git
cd Spotify-Better-Shuffle
mvn clean install
mvn exec:java

