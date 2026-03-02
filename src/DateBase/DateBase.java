package DateBase;

import Model.House;

public class DateBase {
    private House[] houses;
    private int size;

    public DateBase(House[] houses) {
        this.houses = houses;
        this.size = houses.length;
    }

    public House[] getHouses() {
        return houses;
    }

    public void setHouses(House[] houses) {
        this.houses = houses;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
