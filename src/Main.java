import Model.House;
import Model.enums.HouseTye;
import Service.ServiceImpl.HouseServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HouseServiceImpl houseServiceImpl = new HouseServiceImpl();
        long houseID = 0;
        String address = "";
        double price = 0;
        int rooms = 0;

        while (true) {
            getMenu();
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter house ID: ");
                     houseID = scanner.nextLong();
                    System.out.println("Enter house address: ");
                     address = scanner.next();
                    System.out.println("Enter house rooms: ");
                     rooms = scanner.nextInt();
                    System.out.println("Enter house price: ");
                     price = scanner.nextDouble();
                    System.out.println("Enter house type (APARTMENT, VILLA, COTTAGE):");
                    HouseTye type = HouseTye.valueOf(scanner.next().toUpperCase());
                    House house = new House(houseID, address, rooms, price, type);
                    houseServiceImpl.createHouse(house);
                    break;
                case 2:
                    System.out.println("Enter house ID: ");
                     houseID = scanner.nextLong();
                    System.out.println("Enter house address: ");
                     address = scanner.next();
                    System.out.println("Enter house rooms: ");
                     rooms = scanner.nextInt();
                    System.out.println("Enter house price: ");
                     price = scanner.nextDouble();
                    System.out.println("Enter house type (APARTMENT, VILLA, COTTAGE):");
                    HouseTye type1 = HouseTye.valueOf(scanner.next().toUpperCase());
                     House house1 = new House(houseID,address, rooms, price, type1);
                     houseServiceImpl.updateHouse(house1, houseID);
                     break;
                case 3:
                    System.out.println("Enter house ID: ");
                    houseID = scanner.nextLong();
                    houseServiceImpl.deleteHouseByld( houseID);
                    break;
                case 4:
                    System.out.println("Enter house ID: ");
                    houseID = scanner.nextLong();
                    houseServiceImpl.getHouseByld( houseID);
                    break;
                case 5:
                    houseServiceImpl.getHouseByHouseType(HouseTye.COTTAGE);
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
    public static void getMenu() {
        System.out.println("""
                menu:
                1. create House
                2. update House
                3. delete House by byld
                4. get house by byld
                5. get house by type""");
    }
}