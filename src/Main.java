import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

//        01.
//        Сумма от 1 до N Ввод: одно целое N (N ≥ 1). Вывести: сумму 1 + 2 + … + N.

       /* int sum = 0;
        if (n < 1)return;
        for (int i = 1;i <= n;i++){
            sum += i;
            System.out.println(sum);
        }*/

//        02.
//        Сумма квадратов нечётных ≤ N Ввод: N. Вывести: 1² + 3² + 5² + ... ≤ N. Подсказка: шаг цикла i += 2.

        /*if (n < 1)return;
        int sum = 0;
        for (int i = 1;i <= n; i += 2){
            sum += i * i;
        }
        System.out.println(sum);*/

//        03.
//        Факториал N (0 ≤ N ≤ 20) Ввод: N. Вывести: N!. Подсказка: используйте long

        /*if (n <= 0 || n > 20)return;
        long Num = 1;
        for (long i = 0; i < n;i++){
            Num += Num * i;
            System.out.println(Num);
        }*/

//        04.
//        Среднее арифметическое N чисел Ввод: N, затем N целых. Вывести: среднее с точностью, например, до 3 знаков.

       /* double sum = 0;
        double nCopy = n;
        for (double i = 0; i < nCopy; i++){
            sum += sc.nextDouble();
        }
        double average = (double)(sum / n);
        System.out.printf("%.3f%n",average);*/

//        05.
//        Подсчёт положительных из N вводимых Ввод: N, затем N целых. Вывести: сколько из них > 0.

        /*int count = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num > 0) {
                count++;
            }
        }
        System.out.println(count);*/




    }
}