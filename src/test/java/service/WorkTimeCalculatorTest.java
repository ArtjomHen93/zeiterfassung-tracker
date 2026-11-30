package service;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WorkTimeCalculatorTest {

	private final WorkTimeCalculator calculator = new WorkTimeCalculator();

	@Test
	void calculatesNetMinutesWithBreak() {
		int result = calculator.calculateNetMinutes(LocalTime.of(8, 0), LocalTime.of(16, 30), 30);
		assertEquals(480, result);
	}

	@Test
	void throwsWhenEndIsBeforeStart() {
		assertThrows(IllegalArgumentException.class,
				() -> calculator.calculateNetMinutes(LocalTime.of(17, 0), LocalTime.of(9, 0), 30));
	}

	@Test
	void formatsMinutesAsHoursAndMinutes() {
		assertEquals("8h 15min", calculator.formatMinutesAsHours(495));
	}
}