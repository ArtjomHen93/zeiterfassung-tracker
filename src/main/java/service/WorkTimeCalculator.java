package service;

import java.time.Duration;
import java.time.LocalTime;

public class WorkTimeCalculator {
	public int calculateNetMinutes(LocalTime start, LocalTime end, int breakMinutes) {
		if (start == null || end == null) {
			throw new IllegalArgumentException("Start- und Endzeit dürfen nicht leer sein.");
		}
		if (breakMinutes < 0) {
			throw new IllegalArgumentException("Pausenzeit darf nicht negativ sein.");
		}

		Duration span = Duration.between(start, end);
		if (span.isNegative() || span.isZero()) {
			throw new IllegalArgumentException("Endzeit muss nach der Startzeit liegen.");
		}

		int netMinutes = (int) span.toMinutes() - breakMinutes;
		return Math.max(0, netMinutes);
	}

	public String formatMinutesAsHours(int totalMinutes) {
		int safeMinutes = Math.max(0, totalMinutes);
		int hours = safeMinutes / 60;
		int minutes = safeMinutes % 60;
		return String.format("%dh %02dmin", hours, minutes);
	}
}
