//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        for (int b = 10; b >= 1; b--) {
            System.out.println(b);
        }

        for (int c = 2; c <= 17; c += 2){
            System.out.println(c);
        }

        for (int y = 10; y >= -10; y--) {
            System.out.println(y);
        }

        for (int u = 1904; u <= 2096; u += 4) {
            System.out.println(u + " год является високосным");
        }

        for (int q = 7; q <= 98; q += 7) {
            System.out.print(q + " ");
        }
        System.out.println();

        for (int w = 1; w <= 512; w *= 2) {
            System.out.print(w + " ");
        }
        System.out.println();

        int summSaved = 29000;
        int totalSumm = 0;
        for (int i = 1; i <= 12; i++) {
            totalSumm += summSaved;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + totalSumm + " рублей");
        }

        float totalSumm2 = 0f;
        for (int i = 1; i <= 12; i++) {
            totalSumm2 += summSaved + totalSumm2 * 0.01f;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + totalSumm2 + " рублей");
        }

        int two = 2;
        for (int i = 1; i <= 10; i++){
            System.out.println(two + "*" + i + "=" + two * i);
        }
    }
}