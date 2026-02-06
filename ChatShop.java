class ChatShop {


 public static void main(String[]  shops){

  String  chatNames[] = {"Papdi Chat","Dahi Puri" , "Samosa masala"};

   String papdiChat =    chatNames[0] ; 
   
    String dahiPuri =    chatNames[1];
	        
			
	String samosaMasala   =    chatNames[2];
	
	   int length  =  chatNames.length;
	System.out.println("The No of Chats available are: "+length);
	System.out.println("The List of Chats available:");
  
  
  System.out.println( papdiChat+ "   "+ dahiPuri + "   "+  samosaMasala) ;
  
  //    
  System.out.println("The List of Chat Names using for each");
	  for(String chatName : chatNames){
		System.out.println(chatName) ;
	  }
  
  
  }

}