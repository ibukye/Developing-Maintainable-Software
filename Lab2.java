import java.util.ArrayList;

class Zoo {
    private String location;
    private int numCompounds;
    private int zooID;
    static int numZoos = 0;

    public Zoo(String location, int numCompounds) {
        this.location = location;
        this.numCompounds = numCompounds;
        numZoos++;
    }
    public Zoo() {
        this("Default City", 30);
    }


    public void printInfo() {
        System.out.println("location: "+location+"numCompounds: "+numCompounds+"zooID: "+zooID);
    }

    public static void addZoos() { numZoos++; }
}


class Animal {
    private String name;
    private String species;
}


class Compound {
    private ArrayList<Animal> animalList = new ArrayList<>();

    public void addAnimal(Animal a) { animalList.add(a); }
}


abstract class Employee {
    private String name;
    private int salary;
    Employable employable = new Employable();
}

interface Employable {
    public String getName();
    public int getSalary();
    public int calculateChristmasBonus();
}




class Zookeeper extends Employee {
    @Override
    public double calculateChristmasBonus() {
        return salary * 0.05 + 100;
    }
}


class Admin extends Employee {
    @Override
    public double calculateChristmasBonus() {
        return salary * 0.08;
    }
}


class ZooCorp {
    private ArrayList<Zoo> zooList = new ArrayList<>();
    private ArrayList<Employable> employeeList = new ArrayList<>();

    public void addZoo(Zoo z) { zooList.add(z); }
    public void addEmployee(Employable e) { employeeList.add(e); }
}




public class Lab2 {
    public static void main(String[] args) {
        Zoo a = new Zoo("A", 2);
        Zoo b = new Zoo("B", 5);
        Zoo c = new Zoo("C", 6);
        Zoo[] zooList = {a, b, c};
        ZooCorp zooCorp = new ZooCorp();
        for (Zoo z : zooList) {
            zooCorp.addZoo(z);
        }
        Zookeeper zooKeeper = new Zookeeper();
        Admin admin = new Admin();
        zooCorp.addEmployee(zooKeeper);
        zooCorp.addEmployee(admin);


        for (Zoo z : zooList) {
            z.printInfo();
        }

    }
}
