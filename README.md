# Arbeitszeit-Tracker (Java + MySQL)

Eine Konsolenanwendung zur Erfassung und Auswertung von Arbeitszeiten mit MySQL-Anbindung über JDBC.

## Funktionen

- Arbeitszeiten mit Datum, Startzeit, Endzeit, Pause und Notiz speichern
- Gespeicherte Einträge aus MySQL abrufen und chronologisch anzeigen
- Automatische Berechnung der Netto-Arbeitszeit pro Eintrag und als Gesamtsumme
- Einträge anhand ihrer ID löschen

## Tech-Stack

- Java (JDK 17+)
- Maven
- MySQL & JDBC (`mysql-connector-j`)

## Einrichtung & Start

1. Datenbank und Tabelle mit `database/schema.sql` in MySQL anlegen.
2. Umgebungsvariable `DB_PASSWORD` mit dem eigenen MySQL-Passwort setzen (`USER` und `URL` in `config/DatabaseConfig.java` bei Bedarf anpassen).
3. Maven-Projekt (`pom.xml`) in Eclipse, IntelliJ oder VS Code importieren, Abhängigkeiten laden lassen und `Main.java` starten (alternativ per Terminal mit Maven).

## Tests ausführen

Das Projekt enthält Unit-Tests mit **JUnit 5** (`src/test/java/service/WorkTimeCalculatorTest.java`) für die Arbeitszeit- und Formatierungslogik.

- **In der IDE:** Rechtsklick auf `WorkTimeCalculatorTest.java` → *Run As → JUnit Test*
- **Per Maven im Terminal:** `mvn test`

## Beispiel-Ausgabe (Konsole)

```text
=== Arbeitszeit-Tracker ===
1 - Neuen Eintrag anlegen
2 - Alle Einträge anzeigen
3 - Eintrag nach ID löschen
0 - Beenden

Auswahl: 2
ID   | Datum      | Start - Ende  | Pause    | Netto     | Notiz
----------------------------------------------------------------------------
#6   | 2026-11-30 | 09:00 - 15:00 | 30 min   | 5h 30min  | Backend Eintrag-Test
#1   | 2026-11-29 | 08:00 - 16:30 | 30 min   | 8h 00min  | Test-Eintrag
#4   | 2026-04-09 | 09:00 - 15:00 | 60 min   | 5h 00min  | extra Pause
#7   | 2026-02-05 | 11:00 - 15:45 | 45 min   | 4h 00min  | Finale
#5   | 2026-01-02 | 08:00 - 16:00 | 30 min   | 7h 30min  | Backend Test
#2   | 2026-01-01 | 08:00 - 16:00 | 30 min   | 7h 30min  | test
----------------------------------------------------------------------------
Gesamte Netto-Arbeitszeit: 37h 30min