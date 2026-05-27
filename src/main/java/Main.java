import animals.*;

public class Main {
    public static void main(String[] args) {

        HomeAnimal<Dog> homeDog = new HomeAnimal<>(new Dog("Rex"));
        homeDog.getAnimal().run();
        homeDog.getAnimal().speak();
        homeDog.showType();
        homeDog.sleepOnTheCouch();

        System.out.println("---");

        HomeAnimal<Cat> homeCat = new HomeAnimal<>(new Cat("Whiskers"));
        homeCat.getAnimal().run();
        homeCat.getAnimal().speak();
        homeCat.showType();
        homeCat.sleepOnTheCouch();

        // This line won't compile — uncomment to see the error:
        // HomeAnimal<Shark> homeShark = new HomeAnimal<>(new Shark("Jaws"));
    }
}