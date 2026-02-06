class Ipl{


public static void main(String[] ipl){

   String rcb = "RCB";
	String csk = "CSK";
	String pbks = "PBKS";
	

	String iplTeamNames[]= {rcb , csk , pbks};
	//,"CSK","MI","GT","LSG","RR","SRH","PBKS","KKR","DC"};

	
	 String rcbFromArray =   iplTeamNames[0] ;
      String cskFromArray=   iplTeamNames[1];	
     String  pbksFromArray = iplTeamNames[2];	  
	
	 int size  =    iplTeamNames.length ; 
	System.out.println("The list of Ipl Team Names are " + size);
	System.out.println(rcbFromArray + "  "+ cskFromArray + " "+ pbksFromArray);
	
	
	// for each
	for(String iplTeamName : iplTeamNames) 
		System.out.println(iplTeamName);	
 
  }

}