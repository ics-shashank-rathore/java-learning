package learning;

import java.util.Optional;

public class OptionalAPI 
{
	public static void main(String[] args) {
    
		//System.out.println(processString("HI"));
		processString(null);
	}
	
//	public static String processString(String value) {
//		String stringOtp = Optional.ofNullable(value).orElse(getData());
//		return stringOtp.equals("HI") ? "How are you" : "Who are you" ;
//	}
	
	public static String getData() {
		System.out.println("Method invoked");
		return "Hey";
	}
	
	public static String processString(String value) {
		return Optional
			.ofNullable(value)
			.filter(s -> value.equals("HI"))
			.map(s -> "How are you")
			.orElse(getData());
	}
	
	
//	public static boolean processString(String value) {
//		boolean stringOtp = Optional.ofNullable(value).isPresent();
//		return stringOtp;
//	}
//	
	
	
//	public static void processString(String value) {
//		Optional
//			.ofNullable(value)
//			.ifPresentOrElse(
//			(s) -> {
//				System.out.println("Value acion"+ s);
//			}, new HandleNotPresent());
//	}
	
	
}

class HandleNotPresent implements Runnable {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Runnable invoded");
		
	}
}
