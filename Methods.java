
public class Methods {

	public static void main(String[] args) {
		Methods obj1 = new Methods();
		obj1.display();
		
		String g = obj1.greet();
		System.out.println("from line10 "+g);
		System.out.println("from line12 "+obj1.greet());
		
		obj1.add("butter", "fly");
		
		System.out.println(obj1.add(1,2));
		
	}
	
	// no return type, no parameters
	public void display(){
		System.out.println("method type-1");
	}
	
	
	// return type, no parameters
	public String greet(){
		System.out.println("method type-2");
		return "welcome";
	}
	
	//no return, parameters
	public void add(String a, String b){
		System.out.println("method type-3");
		System.out.println(a + b);
		// adding 
		// combining 
	}
	
	// return, parameters
		public String add(int num1, int num2){
			System.out.println("method type-4");
			System.out.println("sum: "+ num1+num2);
			return "task done";
		}
	
	}
	


