package Model;

import Model.enums.HouseTye;

import java.time.LocalDate;

public class House {
    private long ID;
    private String address;
    private int room;
    private double price;
    private HouseTye houseTye;
    private LocalDate buildingDate;

    public House(long ID, String address, int room, double price, HouseTye houseTye) {
        this.ID = ID;
        this.address = address;
        this.room = room;
        this.price = price;
        this.houseTye = houseTye;
        this.buildingDate = LocalDate.now();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getBuildingDate() {
        return buildingDate;
    }

    public void setBuildingDate(LocalDate buildingDate) {
        this.buildingDate = buildingDate;
    }

    public HouseTye getHouseTye() {
        return houseTye;
    }

    public void setHouseTye(HouseTye houseTye) {
        this.houseTye = houseTye;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRoom() {
        return room;
    }

    public void setRoom(int room) {
        this.room = room;
    }
}
