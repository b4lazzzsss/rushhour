# rushhour

Java 21 alapú Rush Hour konzol játék (`hu.nye:rushhour`, `hu.nye.rushhour`) Maven felépítéssel, JUnit 5 / Mockito tesztekkel, JaCoCo lefedettségi ellenőrzéssel és Checkstyle beállítással.

## Projektstruktúra

* `src/main/java/hu/nye/rushhour/model` – a tábla, a pozíciók és a járművek modellje (`Board`, `Position`, `Vehicle`)
* `src/main/java/hu/nye/rushhour/persistence` – pályafájl beolvasása és validálása (`BoardLoader`)
* `src/main/java/hu/nye/rushhour/service` – alapértelmezett tábla, gépi ellenfél és játékciklus (`BoardFactory`, `ComputerPlayer`, `Game`)
* `src/main/java/hu/nye/rushhour/Main.java` – belépési pont, pálya betöltése és névbekérés
* `src/test/java` – JUnit 5 / Mockito unit tesztek
* `map.txt` – alapértelmezett pályaleíró fájl
* `pom.xml` – Maven build, tesztelés, JAR csomagolás, JaCoCo és Checkstyle konfiguráció

## Követelmények

* **Java (JDK):** 21
* **Apache Maven** (vagy IntelliJ IDEA beépített Maven támogatása)

