package Service.ServiceImpl.Service;

import Model.House;
import Model.enums.HouseTye;

public interface HouseService {
    public abstract String createHouse(House house);
    public abstract String updateHouse(House house, long ID);
    public abstract String deleteHouseByld(Long ID);
    public abstract House[] getHouseByHouseType(HouseTye houseTye);
    public abstract House getHouseByld(Long ID);
}
