import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача № 1");
        for (int i = 1; i < 11; i++) {
            System.out.print("- " + i + " -");
        }
        System.out.println();
        System.out.println("Задача № 2");
        for (int z = 10; z > 0; z--) {
            System.out.print("- " + z + " -");
        }
        System.out.println();
        System.out.println("Задача № 3");
        for (int c = 2; c < 17; c = c + 2) {
            System.out.print("- " + c + " -");
        }
        System.out.println();
        System.out.println("Задача № 4");
        for (int m = 10; m > -11; m--) {
            System.out.print(": " + m + " :");
        }
        System.out.println();
        System.out.println("Задача № 5");
        for (int y = 1904; y < 2097; y = y + 4) {
            System.out.println(y + "год - является високосным.");
        }
        System.out.println("Задача № 6");
        for (int s = 7; s < 100; s = s + 7) {
            System.out.print(s + " ");
        }
        System.out.println();
        System.out.println("Задача № 7");
        for (int g = 1; g < 513; g = g * 2) {
            System.out.print(g + " ");
        }
        System.out.println();
        System.out.println("Задача № 8");
        int bank = 0;
        for (int month = 1; month < 13; month++) {
            bank = bank + 29000;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + bank + " рублей");
        }
        System.out.println("Задача № 9");
        int bank2 = 0;
        for (int month = 1; month < 13; month++) {
            bank2 = bank2 + 29000;
            bank2 = bank2 + bank2 / 100;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + bank2 + " рублей");

        }
        System.out.println("Задача № 10");
        // можно было и не объявлять переменную t, но так вроде красивее
        int t = 2;
        int prod = 0;
        for (int n = 1; n < 11; n++) {
            prod = n * t;
            System.out.println(t + "*" + n + "=" + prod);
        }
    }


}