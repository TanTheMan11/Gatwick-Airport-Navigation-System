# Gatwick Airport Navigator

A navigation system for a frequent flyer at Gatwick Airport's South Terminal, built as an A-level Computer Science NEA in Java and SQL (March–November 2025).

Airport maps show where facilities are, but not the fastest way between them, or how long it will take. This system models the Check-in & Departures Landside on Level 20 as a weighted graph of 20 facilities, with edge weights in walking minutes, and finds the shortest route between any two facilities.

## Example

```
Boots -> Change Group (North) -> Pret a Manger -> GREGGS
Journey time: 2.8 minutes
```

## Features

- Find the shortest route between two facilities, shown facility by facility, with the total journey time in minutes
- Browse all facilities, with name, description, opening time and closing time
- Filter facilities by category, for example food and beverage or duty-free
- See which facilities are open at the current time, optionally by category
- View a specific facility by ID
- Save every route to a navigation history, view it all or by date, and delete it all or by date

## How it works

### The graph

Each facility is a node. Edges connect facilities that are directly reachable, weighted by walking time in minutes. Edge weights were calibrated from the terminal map, using one minute for Zone J to Zone K as the reference, on the assumption that the map is to scale.

The graph is an adjacency list, implemented as a hash table of hash tables. It is undirected, so edges work in both directions.

### The algorithm

Dijkstra's shortest path algorithm was chosen after comparing it with Bellman-Ford, A*, Floyd-Warshall and Johnson's algorithm. All edge weights are positive and the graph is static and relatively sparse, so Dijkstra guarantees the optimal route and is simple enough to implement reliably. A* was considered, but its benefit depends heavily on a good heuristic, which is hard to design for this graph.

### Data structures — implemented from scratch

Rather than using Java's built-in collections, the core structures were built to show how the algorithm works underneath:

- `HashTable<T>` — generic hash table, used for the adjacency list, visited nodes and predecessor tracking
- `PriorityQueue` — a doubly linked list, ordered by current shortest distance, so the closest unvisited node is always at the front
- `Stack` — used to reverse the backtracked route into start-to-destination order
- `Graph` — adjacency list plus `path()` and `pathLength()` methods

### The database

SQLite, accessed through JDBC. Five tables — see `schema.sql` for the full DDL:

| Table | Purpose |
| --- | --- |
| `Facility` | Facility ID, name, description, opening and closing time |
| `FacilityConnection` | Starting facility, destination facility, travel time in minutes |
| `Category` | Category ID, name, description |
| `FacilityCategory` | Link table for the many-to-many relationship between facilities and categories |
| `NavigationHistory` | Route ID, start and destination facility, route, route time, date |

## Project structure

```
src/
  Category.java          # Category record
  DatabaseConnect.java   # All SQLite queries
  Facility.java          # Facility record
  FacilityConnection.java# Links between facilities record
  Graph.java             # Adjacency-list graph and Dijkstra's algorithm
  HashTable.java         # Generic hash table
  KeyValue.java          # Generic key-value pair, used by the hash table and priority queue
  Menu.java              # Text-based menu and program entry point
  NavigationHistory.java # Saved route record
  PriorityQueue.java     # Priority queue as a doubly linked list
  Stack.java             # Stack, used to reverse a route
.gitignore
LICENSE
README.md
schema.sql               # Database schema — the .db file is built from this
```

## How to run

Prerequisites: Java, the SQLite JDBC driver, and `sqlite3` to create the database.

1. Create the database from the schema:
   ```
   sqlite3 "Gatwick Airport Navigator Database.db" < schema.sql
   ```
   Then populate `Facility`, `FacilityConnection`, `Category` and `FacilityCategory` with the airport data. `NavigationHistory` is populated by the program as routes are calculated.
2. Compile the source (from the repository root):
   ```
   javac src/*.java
   ```
3. Run the program (from the repository root). The classes are in package `src`, so the main class is `src.Menu`, and the SQLite JDBC driver needs to be on the classpath at runtime:
   ```
   java -cp .:sqlite-jdbc-3.XX.X.jar src.Menu
   ```
   On Windows, use `;` instead of `:` in the classpath.
4. Use the text menu:
   - `1` View facilities — all, by category, a specific facility, or only those open now
   - `2` Find shortest route — pick a starting facility and a destination by ID
   - `3` Navigation history — view or delete all routes, or routes for a specific date

Invalid menu choices, facility IDs and dates are rejected with an error message and the user is prompted again.

## Design decisions

- **Scope was deliberately limited** to the encircled facilities on Level 20 of the South Terminal, so the graph stays understandable and the project stays completable. Check-in zones were excluded, except Zone E, which is needed as a central connection between the west and east sides. Entrances, exits, stairs and lifts were excluded, except the escalator between Zone D and Zone E.
- **Northern shops and restaurants are connected through Change Group (North)** as a central hub, rather than connecting every pair, which would have overcomplicated the graph for a small gain in route efficiency.
- **Opening times are checked against the current time** when listing open facilities, so a facility that is closed at 3am is not suggested.

## Limitations and future work

- One terminal level only, with static walking times — no live crowd, flight or delay data
- Text-based interface only
- Times are estimates from the map scale, not measured walking times
- Possible extensions: a graphical map view, live flight data, step-free routing, and measured rather than estimated edge weights

## Context

Built for Mr Wilbur Armstrong, a fictional frequent-flyer client in the NEA brief: a consultant who flies mostly from Gatwick, finds the terminal maps hard to use under time pressure, and liked the way airport staff guide him facility by facility. The system automates that staff guidance.
