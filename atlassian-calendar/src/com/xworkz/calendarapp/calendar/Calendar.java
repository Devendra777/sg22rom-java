package com.xworkz.calendarapp.calendar;

import com.xworkz.calendarapp.constants.EventType;
import com.xworkz.calendarapp.events.Event;

public class Calendar {


     public  Event events[] = new Event[2];
      int index;

   public   boolean    createEvent(Event event){
           boolean isEventCreated = false;
           if(event != null){
                    this.events[index++] = event;
                    isEventCreated = true;
           }

            return isEventCreated;
   }

   // getStartDateByEventId
    public String getStartDateByEventId(int eventId){
      String startDate = null;
       for( Event  event : events){
             if(event.getEventId() == eventId){
              startDate  =     event.getStartDate();

             }
       }

       return startDate;
    }


    public Event getEventByWho(String who){
          Event event = null;
         for( Event event1 : events){
                if(event1.getWho().equals(who))
                   event   =  event1 ;
         }
          return event;
    }


      public EventType getEventTypeByEventId(int eventId){
          EventType eventType = null;
          for( Event event : events){
                  if(eventId == event.getEventId()){
                          eventType   =     event.getEventType();
                  }
          }
          return eventType;
      }


   public void getAllEvents(){

       for( Event event : events){
           System.out.println("Event Id is "+ event.getEventId());
           System.out.println(" is All Day Event"+ event.isAllDayEvent());
           System.out.println(" Event Type is "+ event.getEventType());
       }
   }


    public  boolean updateEventTypeById(EventType updatedEventType , int eventId){
          boolean isEventTypeUpdated = false;

          for(Event event : events){

                if(event.getEventId() == eventId){
                    event.setEventType(updatedEventType);
                    isEventTypeUpdated = true;
                }
          }

          return isEventTypeUpdated;
      }
  public boolean updateStartDateAndEndDateByWho(String updatedStartDate, String updatedEndDate , String who){
        boolean isStartDateAndEndDateUpdated = false;
      for (Event event: events ) {
          if(event.getWho().equals(who)){
              event.setStartDate(updatedStartDate);
              event.setEndDate(updatedEndDate);
              isStartDateAndEndDateUpdated = true;
          }
      }

        return isStartDateAndEndDateUpdated;
  }



}
