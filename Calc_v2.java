import java.util.Scanner;


public class Calc_v2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите действие:");
        System.out.println("1 -- Калькулятор");
        System.out.println("2 -- Перевод систем счисления");
        int action = scanner.nextInt();

        if (action == 1) {
            while (true) {
                float res = 0;
                boolean error = false;
                boolean exit = false;
                boolean restart = false;
                int i = 2;

                System.out.print("Введите 1 число: ");
                float a = scanner.nextFloat();

                System.out.print("Выберите операцию (+, -, /, %, *): ");
                String op_1 = scanner.next();

                System.out.print("Введите 2 число: ");
                float b = scanner.nextFloat();

                switch (op_1) {
                    case "+":
                        res = sum(a, b);
                        System.out.println("Результат: " + res);
                        break;
                    case "-":
                        res = sub(a, b);
                        System.out.println("Результат: " + res);
                        break;
                    case "/":
                        if (b == 0) error = true;
                        else {
                            res = div(a, b);
                            System.out.println("Результат: " + res);
                        }
                        break;
                    case "%":
                        if (b == 0) error = true;
                        else {
                            res = rem(a, b);
                            System.out.println("Результат: " + res);
                        }
                        break;
                    case "*":
                        res = mul(a, b);
                        System.out.println("Результат: " + res);
                        break;
                    default:
                        System.out.println("Неправильный оператор!");
                        restart = true;
                }
                if (error) {
                    System.out.println("Делить на ноль нельзя!");
                    restart = true;
                }
                if (restart) continue;

                while (true) {
                    error = false;
                    restart = false;

                    System.out.print("Добавить число (+, -)? ");
                    String number = scanner.next();

                    switch (number) {
                        case "+":
                            break;
                        case "-":
                            exit = true;
                            break;
                        default:
                            System.out.println("Введите + или -");
                            restart = true;
                    }
                    if (exit) break;
                    if (restart) continue;

                    System.out.print("Выберите операцию (+, -, /, %, *): ");
                    String op_3 = scanner.next();

                    System.out.print("Введите число: ");
                    float c = scanner.nextFloat();

                    i++;
                    switch (op_3) {
                        case "+":
                            res = sum(res, c);
                            System.out.println("Результат: " + res);
                            break;
                        case "-":
                            res = sub(res, c);
                            System.out.println("Результат: " + res);
                            break;
                        case "/":
                            if (c == 0) error = true;
                            else {
                                res = div(res, c);
                                System.out.println("Результат: " + res);
                            }
                            break;
                        case "%":
                            if (c == 0) error = true;
                            else {
                                res = rem(res, c);
                                System.out.println("Результат: " + res);
                            }
                            break;
                        case "*":
                            res = mul(res, c);
                            System.out.println("Результат: " + res);
                            break;
                        default:
                            System.out.println("Неправильный оператор!");
                            restart = true;
                    }
                    if (error) {
                        System.out.println("Делить на ноль нельзя!");
                        restart = true;
                    }
                    if (restart) continue;
                    if (i == 5) break;
                }
                if (exit) break;
                System.out.print("true для выхода, false для перезапуска: ");
                exit = scanner.nextBoolean();
                if (exit) break;
            }
        } else if (action == 2) {
            System.out.print("В какой системе счисления число: ");
            int ns = scanner.nextInt();

            System.out.print("Введите число: ");
            String number = scanner.next();

            System.out.print("Введите в какую систему счисления нужно преобразовать число: ");
            int ns_2 = scanner.nextInt();

            System.out.println("Результат: " + convertNumberToNewBase(number, ns , ns_2));
        } else {
            System.out.println("Введите 1 или 2!");
        }
    }

    public static String convertNumberToNewBase(String number, int base, int newBase){
        return Integer.toString(Integer.parseInt(number, base), newBase);
    }

    public static float sum(float a, float b) {
        float res;
        res = a + b;
        return res;
    }
    public static float sub(float a, float b) {
        float res;
        res = a - b;
        return res;
    }
    public static float div(float a, float b) {
        float res;
        res = a / b;
        return res;
    }
    public static float rem(float a, float b) {
        float res;
        res = a % b;
        return res;
    }
    public static float mul(float a, float b) {
        float res;
        res = a * b;
        return res;
    }
}