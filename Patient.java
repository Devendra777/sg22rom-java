  /* Doctor - treat(Name,Symptom)
   Nurse - basicCheck(patientName,Symptom,BP,Sugar)
   Hospital - bookAppointment(patientName,Symptom)
   Reception - book(patientName,Symptom,Email,Mobile)
   MobileApp - register(patientName,Symptom,Email,Mobile)
  Patient  - sick()  */
  
  class Patient {
  
    
	 public static void  sick(){
	      System.out.println("sick started");
		     MobileApp.register("baba","fever","baba@yahoo.in",8080808080);
	   System.out.println("sick ended");
	   }
  
  }
 