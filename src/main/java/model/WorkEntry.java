package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class WorkEntry {

	private long id;
	private LocalDate workDate;
	private LocalTime startTime;
	private LocalTime endTime;
	private int breakMinutes;
	private String note;

	public WorkEntry() {
	}

	public WorkEntry(long id, LocalDate workDate, LocalTime startTime, LocalTime endTime, int breakMinutes,
			String note) {
		this.id = id;
		this.workDate = workDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.breakMinutes = breakMinutes;
		this.note = note;
	}

	public WorkEntry(LocalDate workDate, LocalTime startTime, LocalTime endTime, int breakMinutes, String note) {
		this(0L, workDate, startTime, endTime, breakMinutes, note);
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDate getWorkDate() {
		return workDate;
	}

	public void setWorkDate(LocalDate workDate) {
		this.workDate = workDate;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public int getBreakMinutes() {
		return breakMinutes;
	}

	public void setBreakMinutes(int breakMinutes) {
		this.breakMinutes = breakMinutes;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	@Override
	public String toString() {
		return "WorkEntry{id=" + id + ", workDate=" + workDate + ", startTime=" + startTime + ", endTime=" + endTime
				+ ", breakMinutes=" + breakMinutes + ", note='" + note + "'}";
	}
}
