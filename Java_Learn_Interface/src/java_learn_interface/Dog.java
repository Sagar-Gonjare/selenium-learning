package java_learn_interface;

public class Dog implements IAnimal{

	@Override
	public void Running() {
		System.out.println("Dog is Running");
	}

	@Override
	public void sleeping() {
		System.out.println("Dog is sleeping");
		
	}

	@Override
	public void eating() {
		System.out.println("Dog is eating");
	}
	
	public void barking() {
		System.out.println("Dog is barking");
	}

}
