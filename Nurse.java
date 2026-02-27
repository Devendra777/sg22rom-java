class Nurse {

   public static void basicCheck(String patientName , String symptom , boolean bp , boolean sugar){
   System.out.println("basic check up started");
       Doctor.treat(patientName , symptom);
	   
	    System.out.println("basic check up ended");
   }


}