package animals;  // ← add this

public class Cat extends Animal implements Run, Speak {
    public Cat(String name) { super(name); }

    @Override
    public void run() { System.out.println(name + " the Cat is running!"); }

    @Override
    public void speak() { System.out.println(name + " says: Meow!"); }
}