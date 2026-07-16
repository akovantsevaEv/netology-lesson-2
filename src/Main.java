import java.util.Scanner;
import ru.netology.service.CustomsService;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите цену товара (в руб.):");
        final int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг.):");
        final int weight = scanner.nextInt();
        int duty=CustomsService.calculateCustoms(price,weight);
        System.out.print("Госпошлина :"+duty);
    }

}
