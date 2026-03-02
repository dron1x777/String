package DAO.DaoImpl;

import DAO.DaoImpl.Dao.HouseDao;
import DateBase.DateBase;
import Model.Exceptions.ERROR;
import Model.House;
import Model.enums.HouseTye;

import java.util.Arrays;

public class HouseDaoImpl implements HouseDao {
    private DateBase  dataBase;

    public HouseDaoImpl() {
        this.dataBase = new DateBase(new House[0]);
    }

    @Override
    public void createHouse(House house) {
        House[] hospitals = Arrays.copyOf(dataBase.getHouses(), dataBase.getHouses().length+1);
        hospitals[hospitals.length-1] = house;
        dataBase.setHouses(hospitals);
        dataBase.getHouses();
        System.out.println("house created successfully ");
    }

    @Override
    public String updateHouse(House house, long ID) throws ERROR{
        for (int i = 0; i < dataBase.getHouses().length; i++) {
            if (dataBase.getHouses()[i].getID() == ID) {
                House house1 = dataBase.getHouses()[i];
                if(house1.getAddress() != null && !house1.getAddress().equals(house.getAddress())) {
                    house1.setAddress(house.getAddress());
                }
                if(house1.getPrice() != house.getPrice()) {
                    house1.setPrice(house.getPrice());
                }
                if(house1.getID() != house.getID()) {
                    house1.setID(house.getID());
                }
                if(house1.getRoom() != house.getRoom()) {
                    house1.setRoom(house.getRoom());
                }
                if(house1.getHouseTye() != null && !house1.getHouseTye().equals(house.getHouseTye())) {
                    house1.setHouseTye(house.getHouseTye());
                }
                if(house1.getBuildingDate() != null && !house1.getBuildingDate().equals(house.getBuildingDate())) {
                    house1.setBuildingDate(house.getBuildingDate());
                }
                dataBase.getHouses()[i] = house1;
                return "house updated successfully";
            }
        }
        throw new ERROR("House not found");
    }

    @Override
    public String deleteHouseByld(Long ID) throws ERROR{
        House[] houses = new House[dataBase.getHouses().length-1];
        int counter = 0;
        boolean exists = false;
        for (int i = 0; i < dataBase.getHouses().length; i++) {
            if (dataBase.getHouses()[i].getID() == ID) {
                exists = true;
            }
        }
        if (exists) {
            for (int i = 0; i < dataBase.getHouses().length; i++) {
                if (dataBase.getHouses()[i].getID() != ID) {
                    houses[counter++] = dataBase.getHouses()[i];
                }
            }
            dataBase.setHouses(houses);
        } else {
             throw new ERROR("House not found");
        }
        return "house deleted successfully";
    }

    @Override
    public House[] getHouseByHouseType(HouseTye houseTye) throws ERROR {

        int count = 0;
        for (int i = 0; i < dataBase.getHouses().length; i++) {
            if (dataBase.getHouses()[i].getHouseTye() == houseTye) {
                count++;
            }
        }

        if (count == 0) {
            throw new ERROR("HouseType not found");
        }

        House[] houses = new House[count];
        int index = 0;

        for (int i = 0; i < dataBase.getHouses().length; i++) {
            if (dataBase.getHouses()[i].getHouseTye() == houseTye) {
                houses[index++] = dataBase.getHouses()[i];
            }
        }
        return houses;
    }

    @Override
    public House getHouseByld(Long ID) throws ERROR{
        for (int i = 0; i < dataBase.getHouses().length; i++) {
            if (dataBase.getHouses()[i].getID() == ID) {
                return dataBase.getHouses()[i];
            }
        }
        throw new ERROR("HouseTye not found");
    }
}
