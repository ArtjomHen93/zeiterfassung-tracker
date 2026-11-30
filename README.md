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
1. Datenbank und Tabelle mit dem Skript `database/schema.sql` in MySQL anlegen.
2. Umgebungsvariable `DB_PASSWORD` mit dem eigenen MySQL-Passwort setzen (bei Bedarf `USER` und `URL` in `config/DatabaseConfig.java` prüfen).
3. Projekt als Maven-Projekt in Eclipse/IntelliJ öffnen und `Main.java` starten.

