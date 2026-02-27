class Reception {


    public static void book(String patientName,String symptom,String email, long mobileNumber){
	 System.out.println("booking started");
	   Hospital.bookAppointment(patientName , symptom);
	System.out.println("booking ended");
	
	}


}