package learning;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavaStream {

	public static void main(String[] args) {


		uppercase();
		secondHighNumber();

	}


	public static void uppercase() {

		List<String> input = Arrays.asList("apple", "banana", "orange", "kiwi");
		System.out.println(input
				.stream()
				.map(String::toUpperCase)
				.toList()
				);

	}
	
	
	public static void secondHighNumber()
	{
		List<Integer> nums = Arrays.asList(5, 1, 8, 2, 10, 8);
		System.out.println( nums
			.stream()
			.distinct()
			.sorted()
			.skip(1)
			.findFirst());
	}
	
	public static void collectionWithCount()
	{
		List<Integer> nums = Arrays.asList(5, 1, 8, 2, 10, 8, 1, 8);
		
		nums
		 .stream()
		 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		// Map<String, List<Employee>> grouped = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
	}
	
	public static void flatMap()
	{
		List<List<Integer>> data = Arrays.asList(
			    Arrays.asList(1, 2),
			    Arrays.asList(3, 4),
			    Arrays.asList(5)
			);
		
		data
		.stream()
		.flatMap(java.util.Collection::stream)
		.toList();
	}
	

	public static void top3()
	{
		List<Integer> nums = Arrays.asList(5, 1, 8, 2, 10, 8, 1, 8);
		
		//  .sorted(Comparator.comparingInt(Student::getScore).reversed())
		nums
		 .stream()
		 .sorted(Comparator.reverseOrder())
		 .limit(3)
		 .toList();
		 
	}
	
	public static void partition()
	{
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);

		Map<Boolean, List<Integer>> partitioned = nums.stream()
		    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
		
		System.out.println(partitioned.get(true));  // Even numbers
		System.out.println(partitioned.get(false)); // Odd numbers
	}
	
	public static void dublicates()
	{
		List<String> input = Arrays.asList("a", "b", "a", "c", "b", "d");

		Set<String> seen = new HashSet<>();
		Set<String> duplicates = input.stream()
		    .filter(s -> !seen.add(s))     // add() returns false if already exists
		    .collect(Collectors.toSet());

		System.out.println(duplicates); // [a, b]
	}	
	
	public static void reduce()
	{
		List<Integer> nums = Arrays.asList(1, 2, 3, 4);
		
		nums.stream().reduce(1, (a, b) -> a * b);
	}
	
	
}


class Student {
	
	
	
	
}
