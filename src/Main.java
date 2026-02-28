import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.println("Выберите фигуру: 1 - Параллелепипед, 2 - Цилиндр");
            int choice = scanner.nextInt();

            if (choice == 1) {

                System.out.println("Введите длину:");
                double length = scanner.nextDouble();

                System.out.println("Введите ширину:");
                double width = scanner.nextDouble();

                System.out.println("Введите высоту:");
                double height = scanner.nextDouble();

                if (length <= 0 || width <= 0 || height <= 0) {
                    throw new WrongDescription("Параметры не могут быть отрицательными или равными 0");
                }

                Parallelepiped p = new Parallelepiped(length, width, height);

                p.getP();
                p.getS();

            } else if (choice == 2) {

                System.out.println("Введите радиус:");
                double radius = scanner.nextDouble();

                System.out.println("Введите высоту:");
                double height = scanner.nextDouble();

                if (radius <= 0 || height <= 0) {
                    throw new WrongDescription("Параметры не могут быть отрицательными или равными 0");
                }

                Cylinder c = new Cylinder(radius, height);

                c.getP();
                c.getS();

            } else {
                throw new WrongDescription("Неверный выбор фигуры");
            }

        } catch (WrongDescription e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка: введены некорректные данные (возможно, буквы вместо числа)");
        }

    }
}