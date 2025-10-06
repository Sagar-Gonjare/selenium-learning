package java_learn_interface;

public class MainClass {
	public static void main(String[] args) {
		
		
		IAnimal cat = new Cat();
		cat.eating();
		cat.sleeping();
		cat.Running();
		
		
		
		
		IAnimal dog = new Dog();
		dog.eating();
		dog.sleeping();
		dog.Running();
		
		// here we make interface object thats why dog chi barking ma=ethod . kelyavr yet nahi 
				// . kelyavr mg Datatype chya method access hotat
				// nahi ki jyacha object hoyoy to 
				
		Dog doggy = new Dog();
		doggy.eating();
		doggy.sleeping();
		doggy.Running();
		doggy.barking();
		
	}

}
