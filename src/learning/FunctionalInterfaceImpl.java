package learning;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@FunctionalInterface
interface BakePizza
{
  String process(String name);	
}

@FunctionalInterface
interface ValidateUser {
	
	boolean validate(String input);
	
}


class TakeOrder {
	
	 public void order(String name, BakePizza bakePizza)
	 {
		 System.out.println(bakePizza.process(name));
	 }
	
}

/**
 * Reduce the neeed of class,
 * Dynaic behavour add
 */
public class FunctionalInterfaceImpl {

	
	public static void main(String[] args) {
		
		TakeOrder pizza = new  TakeOrder();
		
		pizza.order("Margeritta", (s) -> s.concat("Yummy"));
		pizza.order("Mexicon", String::toLowerCase);
		
		// 1st way
		DocumentProcessor processor = new PdfProcessor();
		processor.processDocument("Resume.pdf");
		
		
		// 2nd way
		DocumentProcessorWay2.process("Resume.pdf", doc -> System.out.println("Parsing PDF: " + doc));
		DocumentProcessorWay2.process("Invoice.docx", doc -> System.out.println("Extracting text from Word: " + doc));
		
		sortString();
	}
	
	public static void function() {
		Function<String, Integer> parseString = (s) -> Integer.valueOf(s) * Integer.valueOf(s);  
		parseString.apply("5");
	}
	
	public static void supplier()
	{
		
	}
	
	public static void predicate()
	{
		
	}
	
	public static void sortString()
	{
		List<String> sortList = Arrays.asList("Dog", "Animal", "Elephant");
		//sortList.sort(Comparator.comparing(String::valueOf).reversed());
		//sortList.sort((a, b) -> Integer.compare(a.length(), b.length()));
		sortList.sort((a, b) -> Integer.compare(Integer.parseInt(b), Integer.parseInt(a)));
		System.out.println(sortList);
	}
	
	public static void wordAndLength()
	{
		List<String> words = Arrays.asList("apple", "banana", "cat");
		
		words.stream().collect(Collectors.toMap(Function.identity(), String::length));
	}
	
//	public static void sortInt()
//	{
//		List<String> sortList = Arrays.asList("Dog", "Animal", "Elephant");
//		sortList.sort(Comparator.comparingInt(s));
//	}
	
}


abstract class DocumentProcessor {
    public void processDocument(String doc) {
        System.out.println("Opening document...");
        handleContent(doc);
        System.out.println("Closing document...");
    }

    protected abstract void handleContent(String doc);
}

class PdfProcessor extends DocumentProcessor {
    @Override
    protected void handleContent(String doc) {
        System.out.println("Parsing PDF: " + doc);
    }
}


@FunctionalInterface
interface DocumentHandler {
    void handle(String content);
}

class DocumentProcessorWay2 {
    public static void process(String doc, DocumentHandler handler) {
        System.out.println("Opening document...");
        handler.handle(doc);
        System.out.println("Closing document...");
    }
}








// Process - Detail () 1 , 2
// Procss - List (1, 2 ,3)

