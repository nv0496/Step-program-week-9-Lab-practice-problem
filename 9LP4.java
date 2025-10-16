class Address implements Cloneable {
    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String toString() {
        return city + ", " + state;
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    protected Object clone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = (Address) address.clone();
        return cloned;
    }

    public String toString() {
        return name + " - " + address;
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Address a1 = new Address("Kochi", "Kerala");
        Person p1 = new Person("Rahul", a1);
        Person p2 = (Person) p1.clone();

        System.out.println("Original: " + p1);
        System.out.println("Cloned: " + p2);

        p2.address.city = "Trivandrum";
        System.out.println("After modification:");
        System.out.println("Original: " + p1);
        System.out.println("Cloned: " + p2);
    }
}
