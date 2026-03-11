import java.util.*;

public class ParkingLotSystem {

    private String[] table;
    private int capacity;

    public ParkingLotSystem(int size) {
        capacity = size;
        table = new String[size];
    }

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % capacity;
    }

    public int parkVehicle(String plate) {

        int index = hash(plate);

        while (table[index] != null)
            index = (index + 1) % capacity;

        table[index] = plate;

        return index;
    }

    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index] != null) {

            if (table[index].equals(plate)) {
                table[index] = null;
                return;
            }

            index = (index + 1) % capacity;
        }
    }
}