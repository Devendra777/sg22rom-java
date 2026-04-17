package com.xworkz.calendarapp.events;

import com.xworkz.calendarapp.constants.EventType;

public class Event {
    private int      eventId;
     private   EventType eventType;
     private    String        who;
     private  String startDate;
     private String endDate;
     private boolean isAllDayEvent;


    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setWho(String who) {
        this.who = who;
    }

    public String getWho() {
        return who;
    }


    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setAllDayEvent(boolean allDayEvent) {
        isAllDayEvent = allDayEvent;
    }

    public boolean isAllDayEvent() {
        return isAllDayEvent;
    }
}
