class animal {
    public void sound() {
        System.out.println("animal makes sound");
    }

    public void eat() {
        System.out.println("animal eats");
    }
}
    // dog override sound
    class dog extends animal
    {
        @Override
        public void sound() {
            System.out.println("dog barks loudly");
        }
        public void sleep()
        {
            System.out.println("dog sleeps");
        }
    }
    //puppy override sleep
    class puppy extends dog
    {
        @Override
        public void sound() {
            System.out.println("puppy do not sound atlot");
        }
        public void play()
        {
            System.out.println("puppy plays");
        }
    }
    //main
public class Hierarchy {
    public static void main(String[] args) {

        //parent ref , child obj = polymorphism
        animal a1 = new animal();
        animal a2 = new dog();
        animal a3 = new puppy();

        System.out.println("Method overriding");
        a1.sound();
        a2.sound();
        a3.sound();
        System.out.println("----------------------------------------------");

        //direct calling
        dog d1 = new dog();
        d1.sound();
        d1.sleep();

        puppy p1 = new puppy();
        p1.sound();
        p1.play();
    }
    }
