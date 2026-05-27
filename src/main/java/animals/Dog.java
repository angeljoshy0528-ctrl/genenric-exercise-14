package animals;  // ← add this

public class Dog extends Animal implements Run, Speak {
    public Dog(String name) { super(name); }

    @Override
    public void run() { System.out.println(name + " the Dog is running!"); }

    @Override
    public void speak() { System.out.println(name + " says: Woof!"); }
}