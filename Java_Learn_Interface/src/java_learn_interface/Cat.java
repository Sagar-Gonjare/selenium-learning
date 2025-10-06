package java_learn_interface;

public class Cat implements IAnimal{

	@Override
	public void Running() {
		System.out.println("Cat is Running");
	}

	@Override
	public void sleeping() {
		System.out.println("Cat is sleeping");
		
	}

	@Override
	public void eating() {
		System.out.println("Cat is eating");
	}

}
