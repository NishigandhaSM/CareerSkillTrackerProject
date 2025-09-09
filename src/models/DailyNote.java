package models;

public class DailyNote {
	private String date;
	private String message;
	
	public DailyNote(String date,String message) {
		this.date=date;
		this.message=message;
	}
	public String toString() {
		return date+"="+ message;
	}

}
