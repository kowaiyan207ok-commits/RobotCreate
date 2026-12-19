package demo;


public class ThowExercise {

	public static void main(String[] args) {
		try{new Sample();
		}catch(ThrowMyException e) {
			e.printStackTrace();
		}
      System.out.println("ok,I can do it.");
	}

}
  class Sample{
	  public Sample() {
		  
		 try {
		  System.out.println(10/0);}
		 catch(ArithmeticException e) {
			 throw new ThrowMyException("please enter a valid number");
		 }
		  

		  
		  
	  }
  }
  class ThrowMyException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ThrowMyException() {
		super();
	}
	 public ThrowMyException(String message) {
		 super(message);
	 }
	  
  }
  