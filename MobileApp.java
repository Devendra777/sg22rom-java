// MobileApp - register(patientName,Symptom,Email,Mobile)
class MobileApp {



  public static void register(String patientName,String symptom,String email, long mobileNumber){
  System.out.println("register started");
  
      Reception.book( patientName,symptom, email , mobileNumber );
	  System.out.println("register  ended");
  
  }


}