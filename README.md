# dsoa-drone-delivery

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
