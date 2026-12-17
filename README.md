# UMD Campus Pathfinder

A Java-based campus navigation tool that models buildings and walking paths at the University of Maryland as a graph. Built as a personal project to practice Object-Oriented Programming and data structures alongside CMSC132.

## What's Implemented So Far
- **`Building` class:** Stores building name, address, coordinates, and description.
- **`Path` (Edge) class:** Represents direct walking connections between buildings with walking times in minutes.
- **`Central` (Graph) class:** Uses `HashMap` lookup and an adjacency list to store buildings and connect paths.

## Planned Features
- Print out all neighboring buildings and walking times for a given location.
- Implement Breadth-First Search (BFS) to find routes with the fewest stops.
- Implement Dijkstra's algorithm to calculate the fastest walking route.
- Add a simple command-line menu for user input.