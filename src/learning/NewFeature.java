package learning;

/**
 * Collection Safe in MultiThreading
 */
public class NewFeature {


	public static void main(String[] args) {




	}


	public static void instanceOfCat(Cat cat)
	{
		if(cat instanceof Cat cat1)
		{
			System.out.println(cat1.getName());
		}
	}

	public static void switchCase(int a)
	{
		int b= switch (a)
				{
					case 1: yield a;
					default: yield 5;
				};
	}
	
	static void printCityWithPatternMatching(Object obj) {
	    if (obj instanceof Address(String city, String apartment)) {
	        System.out.println(city);
	    }
	}

}


record Address(String city, String apartment) {}


class Cat
{
	private String name;

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

}
