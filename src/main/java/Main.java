import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import model.WorkEntry;
import repository.WorkEntryRepository;
import service.WorkTimeCalculator;

public class Main {

	public static void main(String[] args) {
		WorkEntryRepository repository = new WorkEntryRepository();
		WorkTimeCalculator calculator = new WorkTimeCalculator();

		try (Scanner scanner = new Scanner(System.in)) {
			boolean running = true;

			while (running) {
				printMenu();
				String choice = scanner.nextLine().trim();

				switch (choice) {
				case "1" -> addEntry(scanner, repository, calculator);
				case "2" -> showEntries(repository, calculator);
				case "3" -> deleteEntry(scanner, repository);
				case "0" -> {
					running = false;
					System.out.println("Programm beendet.");
				}
				default -> System.out.println("Ungültige Auswahl. Bitte 1, 2 oder 0 eingeben.");
				}
			}
		}
	}

	private static void printMenu() {
		System.out.println("\n=== Arbeitszeit-Tracker ===");
		System.out.println("1 - Neuen Eintrag anlegen");
		System.out.println("2 - Alle Einträge anzeigen");
		System.out.println("3 - Eintrag nach ID löschen");
		System.out.println("0 - Beenden\n");
		System.out.print("Auswahl: ");
	}

	private static void addEntry(Scanner scanner, WorkEntryRepository repository, WorkTimeCalculator calculator) {
		try {
			System.out.print("Datum (JJJJ-MM-TT, z. B. 2026-11-30): ");
			LocalDate workDate = LocalDate.parse(scanner.nextLine().trim());

			System.out.print("Startzeit (HH:MM, z. B. 08:00): ");
			LocalTime startTime = LocalTime.parse(scanner.nextLine().trim());

			System.out.print("Endzeit (HH:MM, z. B. 16:30): ");
			LocalTime endTime = LocalTime.parse(scanner.nextLine().trim());

			System.out.print("Pause in Minuten (z. B. 30): ");
			int breakMinutes = Integer.parseInt(scanner.nextLine().trim());

			System.out.print("Notiz (optional): ");
			String note = scanner.nextLine().trim();

			int netMinutes = calculator.calculateNetMinutes(startTime, endTime, breakMinutes);

			WorkEntry entry = new WorkEntry(workDate, startTime, endTime, breakMinutes, note);
			repository.save(entry);

			System.out.println("Gespeichert! Netto-Arbeitszeit: " + calculator.formatMinutesAsHours(netMinutes));

		} catch (DateTimeParseException e) {
			System.out.println("Fehler: Datum bitte als JJJJ-MM-TT und Uhrzeit als HH:MM eingeben.");
		} catch (NumberFormatException e) {
			System.out.println("Fehler: Pause bitte als ganze Zahl in Minuten eingeben.");
		} catch (IllegalArgumentException e) {
			System.out.println("Ungültige Eingabe: " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("Datenbankfehler beim Speichern: " + e.getMessage());
		}
	}

	private static void showEntries(WorkEntryRepository repository, WorkTimeCalculator calculator) {
		try {
			List<WorkEntry> entries = repository.findAll();

			if (entries.isEmpty()) {
				System.out.println("Noch keine Einträge vorhanden.");
				return;
			}

			System.out.printf("%-4s | %-10s | %-13s | %-8s | %-9s | %s%n", "ID", "Datum", "Start - Ende", "Pause",
					"Netto", "Notiz");
			System.out.println("----------------------------------------------------------------------------");

			int totalMinutes = 0;

			for (WorkEntry entry : entries) {
				int netMinutes = calculator.calculateNetMinutes(entry.getStartTime(), entry.getEndTime(),
						entry.getBreakMinutes());
				totalMinutes += netMinutes;

				String startEnde = entry.getStartTime() + " - " + entry.getEndTime();
				String pause = entry.getBreakMinutes() + " min";
				String netto = calculator.formatMinutesAsHours(netMinutes);
				String note = entry.getNote() != null ? entry.getNote() : "";

				System.out.printf("#%-3d | %-10s | %-13s | %-8s | %-9s | %s%n", entry.getId(), entry.getWorkDate(),
						startEnde, pause, netto, note);
			}

			System.out.println("----------------------------------------------------------------------------");
			System.out.println("Gesamte Netto-Arbeitszeit: " + calculator.formatMinutesAsHours(totalMinutes));

		} catch (SQLException e) {
			System.out.println("Datenbankfehler beim Laden: " + e.getMessage());
		} catch (IllegalArgumentException e) {
			System.out.println("Fehler bei einem gespeicherten Eintrag: " + e.getMessage());
		}
	}

	private static void deleteEntry(Scanner scanner, WorkEntryRepository repository) {
		try {
			System.out.print("ID des zu löschenden Eintrags: ");
			long id = Long.parseLong(scanner.nextLine().trim());

			boolean deleted = repository.deleteById(id);
			if (deleted) {
				System.out.println("Eintrag #" + id + " wurde gelöscht.");
			} else {
				System.out.println("Kein Eintrag mit der ID #" + id + " gefunden.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Fehler: Bitte eine gültige Zahl als ID eingeben.");
		} catch (SQLException e) {
			System.out.println("Datenbankfehler beim Löschen: " + e.getMessage());
		}
	}
}