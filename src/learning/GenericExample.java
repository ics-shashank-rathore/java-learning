package learning;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class Generic 
{
	
	public String name;
	public Integer age;
	
	public Generic(String name, Integer age){
		this.name = name;
		this.age = age;
	}
	
	public Generic(String name){
		this.name = name;
	}
	
}

interface Accountable<T> {
	 T value();
}

abstract class Entity<T> {
	
	abstract T getDetail();
	
}

class A extends Entity<String> {
	
	@Override
	String getDetail() {
		// TODO Auto-generated method stub
		return "A";
	}
}

class B extends Entity<Number> {
	
	@Override
	Number getDetail() {
		// TODO Auto-generated method stub
		return 1;
	}
}

class C extends Entity<Integer> implements Accountable<Integer> {
	
	@Override
	Integer getDetail() {
		// TODO Auto-generated method stub
		return 1;
	}

	@Override
	public Integer value() {
		// TODO Auto-generated method stub
		return 2;
	}
}



/**
 * 
 * Method
 * 
 * Lower Bond - Super       (Adding Element)  - Consume
 * Upper Bond - Extends     (Reading Element) - Produce
 * 
 * If method both -> Unbound type
 * 
 * Wildcard -> When function don't return generic type
 *          -> When Allowing subtypes
 *          
 *  PECS -> Producer will be extends, Consumer will be super        
 * 		
 *  Syntax	Meaning
 *
 *  <?>	Unknown type
      <? extends T>	Accepts T or its subclasses (read-only)
      <? super T> Accepts T or its superclasses (write allowed)
     
 *  Generics require reference types. Use wrappers (Integer, Double) instead of primitives (int, double). 
 * 
 */
public class GenericExample 
{
	public static void main(String[] args) 
	{
		listToCommaSepratedList(List.of(1, 2, 3), (s) -> s.toString().concat("Hello"))
			.forEach(System.out::println);
		
		
		listToCommaSepratedList(List.of(new Generic("name1", 23)), (s) -> s.name)
		.forEach(System.out::println);
		
    	// A a  = new A();
		B b= new B();
		System.out.println(upperBound(b));
		
		System.out.println(upperWildCard(b));
		
		C c = new C();
		accountable(c);
		
		addNumberWildCard(List.of(1, 2));
	}
	
	/**
	 * Lower bond Type
	 * @param <T>
	 * @param list
	 */
//	public static <T> void addNumberType(List<T> list) {
//		list.forEach(System.out::println);
//	}
	
	/**
	 * Producer
	 */
//	public static void addNumberWildcard(List<?> list) {
//		list.forEach(System.out::println);
//	}
	
	/**
	 * Consumer
	 * @param list
	 */
	public static void addNumberWildCard(List<? super Number> list) {
		list.add(10);
	}
	
	
    // <T, G> => Type Parameter
	public static <T, G> List<G> listToCommaSepratedList(List<T> list, Function<T, G> function)
	{
		return list.stream().map(function).sorted().collect(Collectors.toList());
	}
	
	// Upper Bound - > 1st
//	public static <T extends Entity<U>,	 U extends Number> U upperBound(T entity)
//	{
//		return entity.getDetail();
//	}
	
	// Upper Bound -> 2nd way, Lower Bond doesn work
	public static <T extends Number> T upperBound(Entity<T> entity)
	{
		return entity.getDetail();
	}
	
	// Upper wildcard - Prefreed More if not bounded and function dont return any genric type 
	public static Number upperWildCard(Entity<? extends Number> entity)
	{
		return entity.getDetail();
	}
	
	public static <E> List<? extends E> mergeWildcard(List<? extends E> listOne, List<? extends E> listTwo) {
	    return Stream.concat(listOne.stream(), listTwo.stream())
	            .collect(Collectors.toList());
	}
	
	
	// Upper Multiple Bound
//	public static <T extends Entity<U> & Accountable<U>, U extends Number> U accountable(T entity)
//	{
//		return entity.getDetail();
//	}
	
	
	public static <T extends Entity<U> & Accountable<U>, U extends Number> U accountable(T entity)
	{
		return entity.getDetail();
	}
	
	
	// Wild card
//	public static <? extends Entity<?>> ? wildCard(? entity)
//	{
//		return entity.getDetail();
//	}
//	
	
	// Lower bound, type errasure and class
}
