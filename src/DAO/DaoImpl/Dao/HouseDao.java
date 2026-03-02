package DAO.DaoImpl.Dao;

import Model.House;
import Model.enums.HouseTye;

public interface HouseDao {
    public abstract void createHouse(House house);
    public abstract String updateHouse(House house, long ID);
    public abstract String deleteHouseByld(Long ID);
    public abstract House[] getHouseByHouseType(HouseTye houseTye);
    public abstract House getHouseByld(Long ID);
}
