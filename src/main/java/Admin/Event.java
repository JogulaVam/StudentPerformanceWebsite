package Admin;

import java.util.Date;

public class Event {
    private String eventDescription;
    private Date eventDate;
    String eventId = "";

    // Getters and Setters
    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }
    
    public void setEventId(String str) {
    	this.eventId = str;
    }
    public String getEventId() {
    	return eventId;
    }
}
