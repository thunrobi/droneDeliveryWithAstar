# dsoa-drone-delivery
# Drone Delivery Ab – Route Finding with A*

A Java console application that finds the shortest delivery route between libraries in Helsinki using the A* pathfinding algorithm. Built as a school project simulating an autonomous drone delivery system.

## Features

- **Graph of Helsinki libraries** – 15 nodes with predefined flight routes between them
- **A* pathfinding** – finds the shortest route between any two libraries
- **Geographic distance** – calculates straight-line (haversine) distance between nodes
- **Sorted library listing** – sort alphabetically (A–Ö) or by latitude (North–South)
- **Interactive UI** – input validation, per-leg distances, total route length, and loop for multiple searches

## How to Run

1. Compile and run `Main.java`
2. Choose sorting order for the library list
3. Enter a start node and goal node using their 4-letter keys (e.g. `hank`, `arca`)
4. The shortest route is printed with distances for each leg and the total
5. Choose to run a new search or exit

## Example

```
Ange startnod: hank
Ange slutnod: arca
Geografiskt avstånd (fågelvägen): 4.07 km
Kortaste rutten (4.48 km):
1. [hank] Hankens bibliotek         0.00 km
2. [oodi] Centrumbiblioteket Ode    0.87 km
3. [berg] Berghälls bibliotek       1.37 km
4. [vall] Vallgårds bibliotek       1.08 km
5. [diak] Diaks bibliotek           0.80 km
6. [arca] Arcadas bibliotek         0.36 km
```

## Project Structure

- `Node` – represents a library with coordinates, neighbors, and A* values (f, g, h)
- `Route` – contains start/goal nodes and runs the A* algorithm
- `GraphData` – defines the graph (nodes and edges)
- `Utils` – helper methods: distance calculation, node lookup, sorting
- `UI` – handles all user interaction and output

### Work Distribution
Both parts of the project were completed in full, covering all 7 assignment sections: Node class, graph listing, geographic distance, A* algorithm, UI/UX, sorting, and code style.
  
---
### Del 1 - Klassen Node
Vi lyckades bra med **Node**-klassen och inga problem uppkom när vi kodade. Vi lyckades även andropa `GraphData.createGraph()` utan svårigheter.

### Del 2 - Skriv ut namnen på alla biblioteken samt lista grannarna
Vi höll listan så simpel som möjligt och experimenterade inte mycket med stiliseringen för att hålla koden så snygg och prydlig som möjligt. Från och med denna del flyttade vi alla utskrifter till **UI**-klassen för att hålla **Main**-metoden endast för att anropa andra metoder.

### Del 3 - Skapa funktionalitet för att interaktivt mäta geografiskt avstånd mellan två noder
Vi skapade en `calculateH`-metod som hämtar alla värden från **GraphData** genom getters och skrev en metod `startDistanceMeasurement` som i detta skede endast innehöll utskriften för `calculateH`, men senare även innehöll alla utskrifter för uträkningarna.

### Del 4 - Implementera A* algoritmen för att beräkna kortaste rutten mellan två noder
För att implementera A*-algoritmen korrekt studerade vi hur den fungerar på nätet och såg på A* YouTube-videon som var som läxa. När vi förstod hur den fungerar, var det ganska lätt att rad för rad följa pseudokoden och få metoden att fungera.

### Del 5 – Bättre UI/UX
För att kunna göra en ny sökning utan att starta om programmet satte vi in en **while-loop** i **Main**-metoden som även skapar en ny `ArrayList` från **GraphData**. Detta gjorde att programmet fungerade som det skulle varje gång. Vi lade även till en **if-sats** som granskar användarens svar på om de vill köra programmet på nytt. Detta implementerades i `startDistanceMeasurement`-metoden, där även `distanceToPrevious` och de andra utskrifterna samt felhantering inkluderades.

### Del 6 – Implementera Sorteringsalgoritm
Sorteringsalgoritmerna fixade vi enkelt då vi hade lektionsanteckningarna som hjälp. Vi använde oss av **Insertion Sort** för att sortera listorna. **UI**-klassen fick även en ny scanner som frågar användaren hur de vill att listan ska vara sorterad.

### Del 7 – Stil och logik
Koden för projektet blev mycket snygg och vi anser att den är både klar och tydlig. Vi följde projektets instruktioner noga och skrev koden helt enligt dessa. Vi gav alla namn enligt instruktionerna och gav tydliga namn till metoder som inte var nämnda i instruktionerna. Före feedbackstillfället gick vi igenom koden noggrant och rensade bort allt onödigt.
