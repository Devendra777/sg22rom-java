package com.xworkz.calendarapp;

import com.xworkz.calendarapp.calendar.google.GoogleCalendar;
import com.xworkz.calendarapp.constants.EventType;
import com.xworkz.calendarapp.events.Event;

public class CalendarExecutor {


    public static void main(String[] args) {

        Event event = new Event();
        event.setEventId(1);
       EventType       eventType   =EventType.BIRTHDAYS;
        event.setEventType(eventType);
       event.setWho("Kalmesh");
       event.setStartDate("18-04-2026");
       event.setEndDate("20-04-2026");
       event.setAllDayEvent(true);



        Event event1 = new Event();
        event1.setEventId(2);
        EventType       eventType1   =EventType.LEAVES;
        event1.setEventType(eventType1);
        event1.setWho("Pranam");
        event1.setStartDate("20-04-2026");
        event1.setEndDate("21-04-2026");
        event1.setAllDayEvent(true);

        GoogleCalendar calendar = new GoogleCalendar();
        calendar.getAllEvents();
        calendar.createEvent(event1);

        calendar.getAllEvents();


        EventType  updatedEventType   =   EventType.BIRTHDAYS;
        calendar.updateEventTypeById(updatedEventType , 2);

        calendar.getAllEvents();

        Event eventRef =   calendar.getEventByWho("");
        System.out.println("event id is "+ eventRef.getEventId());
        System.out.println("event Type is "+ eventRef.getEventType());
        System.out.println("who created  this event?:  "+ eventRef.getEventId());
        System.out.println("event start date is "+ eventRef.getEventId());
        System.out.println("event end date  is "+ eventRef.getEventId());
    }
}
