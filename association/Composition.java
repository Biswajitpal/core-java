class Room {
    void display() {
        System.out.println("Room belongs to House");
    }
}

class House {

    private final Room room;

    House() {
        // House creates and owns the Room
        this.room = new Room();
    }

    void showHouse() {
        room.display();
    }
}

public class Composition {
    public static void main(String[] args) {

        House house = new House();

        house.showHouse();
    }
}