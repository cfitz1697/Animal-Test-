
public class animalTest {

	public static void main(String[] args) {
		//array of animals
		
		Animal[] myAnimals = new Animal[5];
		
		
		Cat c1 = new Cat();
		c1.setName("Garfield");
		c1.setAge(2);
		c1.meow();
		System.out.println(c1.getName()+" "+c1.getAge());
		
		Dog d1 = new Dog();
		d1.setName("Dugg");
		d1.setAge(5);
		d1.bark();
		System.out.println(d1.getName()+" "+d1.getAge());
		
		Fish f1 = new Fish();
		f1.setName("Ben");
		f1.setAge(4);
		System.out.println(f1.getName()+" "+f1.getAge());

		
		Bird b1 = new Bird();
		b1.setName("Polly");
		b1.setAge(7);
		System.out.println(b1.getName()+" "+b1.getAge());

		myAnimals[0] = c1;
		myAnimals[2] = d1;
		myAnimals[3] = f1;
		myAnimals[4] = b1;

		
		
	}
	
	
	
}
