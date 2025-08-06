class Animal {
    private String name;
    private int age;
    
    // Default constructor
    public Animal() {
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
    
    // Getter for age
    public int getAge() {
        return age;
    }
    
    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }
}

// Cat class
class Cat extends Animal {
    public void meow() {
        System.out.println("Meow!");
    }
}

// Dog class
class Dog extends Animal {
    public void bark() {
        System.out.println("Woof!");
    }
}

// Fish class
class Fish extends Animal {
    // Fish-specific methods could go here
}

// Bird class
class Bird extends Animal {
    // Bird-specific methods could go here
}