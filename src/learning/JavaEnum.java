package learning;

public class JavaEnum 
{

	public static void main(String[] args) {
		handle(Operation.ADD);
		
		System.out.println(Operation.ADD.apply(1, 0));
	}

	public static void handle(Operation operation) {
		switch (operation) {
			case ADD: {
				System.out.println("Add");
			}
		}
	}

}


enum Operation {
	ADD {
		public int apply(int a, int b) { return a + b; }
	},
	SUBTRACT {
		public int apply(int a, int b) { return a - b; }
	},
	MULTIPLY {
		public int apply(int a, int b) { return a * b; }
	},
	DIVIDE {
		public int apply(int a, int b) { return a / b; }
	};

	public abstract int apply(int a, int b);
}

