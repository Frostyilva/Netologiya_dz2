import java.util.Scanner;

import static ru.netology.service.CustomsService.*;


public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите цену товара в рублях: ");
        int cost = scanner.nextInt();
        System.out.print("Введите вес  товара в килограммах: ");
        int weight = scanner.nextInt();

        System.out.println("Размер пошлины (в руб.) составит: " + calculation(cost, weight) + " руб.");


    }
}
