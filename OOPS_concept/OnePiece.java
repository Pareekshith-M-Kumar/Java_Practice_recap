package OOPS_concept;

/// oops contain 4 pillers 1.abstract 2.encapsulation 3.polymorpism 4.Ineritance
/// and we use all of these

// abstract class
abstract class Pirate {
    private String name; // encapsulation
    private int bounty;

    public String getName() { // using getters and setters
        return name;
    }

    public int getBounty() {
        return bounty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBounty(int bounty) {
        if (bounty >= 0) {
            this.bounty = bounty;
        } else {
            System.out.println("Invalid bounty");
        }
    }

    Pirate(String name, int bounty) { // constructor
        this.name = name; // this keyword
        this.bounty = bounty;
    }

    abstract void attack();

    abstract void showinfo();
}

class Captain extends Pirate { // inheritence
    Captain(String name, int bounty) {
        super(name, bounty);
    }

    @Override // polymorphism
    void attack() {
        System.out.println("Gear 5th");
    }

    void showinfo() {
        System.out.println("Name: " + getName() + "\n" + "Bounty: " + getBounty());
    }
}

class CrewMem extends Pirate {
    private String fighting;
    CrewMem(String name, int bounty, String fighting) {
        super(name, bounty); // using super keyword to get constructor
        this.fighting=fighting;
    }

    @Override
    void attack() {
        System.out.println(fighting);
    }
    void showinfo() {
        System.out.println("Name: " + getName());
        System.out.println("Bounty: " + getBounty()); 
        /// using getter and setter so others cannot change name or 
        // give bounty -ve value
    }
}

class Ship {
    String name;
    int capacity;
    int speed;

    Ship(String name, int capacity, int speed) {
        this.name = name;
        this.capacity = capacity;
        this.speed = speed;
    }

    void sail() {
        System.out.println(name + " is sailing at " + speed + " km/hr.");
    }
}

public class OnePiece {
    public static void main(String[] args) {
        System.out.println("StrawHat Pirates");
        System.out.println("===========================");
        Captain luffy = new Captain("Monkey D Luffy", 3000000);
        CrewMem zoro = new CrewMem("Zoro", 2500000, "Three Sword Style");
        CrewMem sanji = new CrewMem("sanji", 2000000, "Diable Jambe");
        CrewMem nami = new CrewMem("nami", 1000000, "ThunderBolt tempo");

        Pirate[] crew = new Pirate[4];
        crew[0] = luffy;
        crew[1] = zoro;
        crew[2] = sanji;
        crew[3] = nami;
        for (Pirate p : crew) {
            p.showinfo();
            p.attack();
            System.out.println("-----------------------");
        }

        Ship sunny = new Ship("sunny", 15, 35);
        sunny.sail();
        System.out.println("================================");
    }
}