package java_learn_interface;

public class Tiger implements IAnimal{

	@Override
	public void Running() {
		System.out.println("Tiger is Running");
	}

	@Override
	public void sleeping() {
		System.out.println("Tiger is sleeping");
		
	}

	@Override
	public void eating() {
		System.out.println("Tiger is eating");
	}
}
