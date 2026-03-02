package Service.ServiceImpl;

import DAO.DaoImpl.Dao.HouseDao;
import DAO.DaoImpl.HouseDaoImpl;
import Model.Exceptions.ERROR;
import Model.House;
import Model.enums.HouseTye;
import Service.ServiceImpl.Service.HouseService;

public class HouseServiceImpl implements HouseService {
    private HouseDaoImpl houseDaoImpl;

    public HouseServiceImpl() {
        this.houseDaoImpl = new HouseDaoImpl();
    }
    @Override
    public String createHouse(House house) throws ERROR {
        if (house == null) {
            throw new ERROR("House is null");
        }
        if (house.getRoom() == 0) {
            throw new ERROR("Room is null");
        }
        if (house.getID() == 0) {
            throw new ERROR("ID is null");
        }
        if (house.getHouseTye() == null) {
            throw new ERROR("type is null");
        }
        if (house.getAddress() == null || house.getAddress().isEmpty()) {
            throw new ERROR("address is null");
        }
        if (house.getPrice() == 0) {
            throw new ERROR("price is null");
        }
        houseDaoImpl.createHouse(house);
        return "House has been created";
    }

    @Override
    public String updateHouse(House house, long ID) throws ERROR {
        if (house == null) {
            throw new ERROR("House is null");
        }
        if (house.getRoom() == 0) {
            throw new ERROR("Room is null");
        }
        if (house.getID() == 0) {
            throw new ERROR("ID is null");
        }
        if (house.getHouseTye() == null) {
            throw new ERROR("type is null");
        }
        if (house.getAddress() == null || house.getAddress().isEmpty()) {
            throw new ERROR("address is null");
        }
        if (house.getPrice() == 0) {
            throw new ERROR("price is null");
        }
        houseDaoImpl.updateHouse(house, house.getID());
        return  "House has been updated";
    }

    @Override
    public String deleteHouseByld(Long ID) throws ERROR {
        houseDaoImpl.deleteHouseByld(ID);
        return  "House has been deleted";
    }

    @Override
    public House[] getHouseByHouseType(HouseTye houseTye) {

        if (houseTye == null) {
            throw new ERROR("type is null");
        }
        return houseDaoImpl.getHouseByHouseType(houseTye);
    }

    @Override
    public House getHouseByld(Long ID) {
        return houseDaoImpl.getHouseByld(ID);
    }
}
