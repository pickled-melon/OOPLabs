import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * @author Daniil Knaub
 * @version 1.0
 * */
public class FirstLabWork {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] words; // Список слов, на которые разбивается предложение
        String choice_response; // Ответ пользователя на вопрос о номере задания
        String userSentence; // Строка-предложение, введённая пользователем

        do {
            System.out.print("Выберите номер задания (a-d): ");

            // Считываем номер задания
            choice_response = scanner.nextLine().toLowerCase();

            // Определяем задание или просим пользователя ввести номер ещё раз
            switch (choice_response) {
                case "a":
                    System.out.println("Текст задания " + choice_response + "\nВыпишите все возможные комбинации, состоящие из двух слов заданного предложения");

                    do {
                        userSentence = removeRedundantChars(getStringFromUser(scanner));

                        words = removeEmptyElements(userSentence.split(" "));

                        if (words.length < 2)
                            System.out.println("В предложении должно быть 2 слова или больше!");
                    } while (words.length < 2);

                    System.out.println("Всевозможные комбинации из двух строк");
                    for (int i = 0; i < words.length; i++) {
                        for (int j = 0; j < words.length; j++)
                            System.out.println((i * words.length + j) + ". " + words[i] + " " + words[j]);
                    }
                    break;
                case "b":
                    System.out.println("Текст задания " + choice_response + "\nОпределите количество возможных комбинаций из трех слов заданного предложения");

                    do {
                        userSentence = removeRedundantChars(getStringFromUser(scanner));

                        words = removeEmptyElements(userSentence.split(" "));

                        if (words.length < 3)
                            System.out.println("В предложении должно быть 3 слова или больше!");
                    } while (words.length < 3);

                    System.out.print("Число упорядоченных комбинаций (число сочетаний): ");
                    System.out.println(getFactorial(words.length) / (getFactorial(words.length - 3) * getFactorial(3)));

                    System.out.print("Число неупорядоченных комбинаций (число размещений): ");
                    System.out.println(getFactorial(words.length) / getFactorial(words.length - 3));

                    System.out.print("Число размещений с повторениями: ");
                    System.out.println((int) Math.pow(words.length, 3));
                    break;
                case "c":
                    System.out.println("Текст задания " + choice_response + "\nДан одномерный числовой массив, определить число всевозможных комбинаций из двух элементов данного массива таким образом чтобы первый элемент в паре был меньше второго более чем в два раза;");

                    String arrayLengthString; // Длина одномерного массива, полученная от пользователя
                    int arrayLength = 0; // Длина одномерного массива

                    do {
                        System.out.print("Введите длину одномерного массива: ");
                        arrayLengthString = scanner.next();

                        if (!isIntegerNumber(arrayLengthString))
                            System.out.println("Длина массива должна быть натуральным числом!");
                        else {
                            arrayLength = Integer.parseInt(arrayLengthString);

                            if (arrayLength < 1)
                                System.out.println("Длина массива должна быть натуральным числом!");
                        }
                    } while (!isIntegerNumber(arrayLengthString) || arrayLength < 1);

                    double[] numbersArray = new double[arrayLength]; // Одномерный числовой массив

                    String tempNumber; // Переменная для хранения значения элемента массива, введённого пользователем

                    // Ввод элементов массива
                    for (int i = 0; i < arrayLength; i++) {
                        do {
                            System.out.print("array[" + i + "] = ");
                            tempNumber = scanner.next();

                            if (isDoubleNumber(tempNumber))
                                numbersArray[i] = Double.parseDouble(tempNumber);
                            else
                                System.out.println("Элемент массива должен быть вещественным числом!");
                        } while (!isDoubleNumber(tempNumber));
                    }

                    int combinationNumber = 0; // Число подходящих комбинаций

                    // Подсчёт количества пар, в которых первое число меньше второго в 2 раза
                    for (int i = 0; i < arrayLength; i++) {
                        for (int j = 0; j < arrayLength; j++) {
                            // Проверяем, чтобы числа были разными элементами, числа имени один знак и первое число было более, чем в 2 раза меньше второго
                            if (i != j && numbersArray[i] * numbersArray[j] > 0 && numbersArray[i] < numbersArray[j] / 2)
                                combinationNumber++;
                        }
                    }

                    System.out.println("Число подходящих комбинаций равно " + combinationNumber);
                    break;
                case "d":
                    System.out.println("Текст задания " + choice_response + "\nНайдите число согласных букв в предложении");
                    userSentence = removeRedundantChars(getStringFromUser(scanner)).toLowerCase();

                    System.out.println("Число согласных в введённом предложении равно " + getConsonantCount(userSentence));
                    break;
                default:
                    System.out.println("Некорректный номер задания! Попробуйте ещё раз!");
            }
        } while (!(choice_response.equals("a") || choice_response.equals("b") || choice_response.equals("c") || choice_response.equals("d")));

        scanner.close();
    }

    /**
     * Функция для ввода предложения с клавиатуры
     * @param scanner Экземпляр класса scanner
     * @return Предложение, введённое пользователем
     * */
    private static String getStringFromUser(Scanner scanner) {
        String userSentence; // Предложение, введённое пользователем

        do {
            System.out.print("Введите предложение: ");

            userSentence = scanner.nextLine();

            if (userSentence.isEmpty())
                System.out.println("Предложение не может быть пустым! Попробуйте ещё раз!");
        } while (userSentence.isEmpty());

        return userSentence;
    }

    /**
     * Функция для вычисления факториала
     * @param number Число для вычисления факториала
     * @return Вычисленный факториал
     * */
    private static int getFactorial(int number) {
        int factorial = 1;

        for (int i = 2; i <= number; i++)
            factorial *= i;

        return factorial;
    }

    /**
     * Функция для удаления специальных символов из строки.
     * Оставляет только буквы и пробелы
     * @param rawString Строка, из которой будут удалены специальные символы
     * @return Строка без специальных символов
     * */
    private static String removeRedundantChars(String rawString) {
        StringBuilder clearString = new StringBuilder();

        for (char ch: rawString.toCharArray()) {
            if (Character.isLetter(ch) || Character.isSpaceChar(ch))
                clearString.append(ch);
        }

        return clearString.toString();
    }

    /**
     * Функция для подсчёта количества согласных букв в заданной строке
     * @param sourceString Строка, в которой будет произведён подсчёт согласных букв
     * @return Число согласных букв
     * */
    private static int getConsonantCount(String sourceString) {
        int consonantCount = 0;

        for (int i=0; i < sourceString.length(); i++) {
            if (isConsonantLetter(sourceString.charAt(i)))
                consonantCount++;
        }

        return consonantCount;
    }

    /**
     * Функция для определения, является ли символ согласной буквой (поддерживает буквы русского и латинского алфавитов)
     * @param checkChar Символ, который необходимо проверить на принадлежность к согласным буквам
     * @return true - если символ является согласной буквой, иначе - false
     * */
    private static boolean isConsonantLetter(char checkChar) {
        String consonantLettersSet = "бвгджзйклмнпрстфхцчшщbcdfgjklmnpqstvxzhrwy";

        for (int i=0; i < consonantLettersSet.length(); i++) {
            if (consonantLettersSet.charAt(i) == checkChar)
                return true;
        }

        return false;
    }

    /**
     * Функция для удаления пустых элементов из массива строк
     * @param initialArray Массив строк, из которого будут удалены пустые строки
     * @return Массив без пустых строк
     * */
    private  static String[] removeEmptyElements(String[] initialArray) {
        List<String> resultArray = new ArrayList<>();

        for (String element: initialArray) {
            if (!element.isEmpty())
                resultArray.add(element);
        }

        return resultArray.toArray(new String[0]);
    }

    /**
     * Функция, определяющая, можно ли представить строку как целое число
     * @param sourceString Строка для проверки
     * @return true - если строку можно представить как целое, иначе - false
     */
    private static boolean isIntegerNumber(String sourceString) {
        try {
            Integer.parseInt(sourceString);
            return true;
        }
        catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Функция, определяющая, можно ли представить строку как вещественное число
     * @param sourceString Строка для проверки
     * @return true - если строку можно представить как вещественное, иначе - false
     */
    private static boolean isDoubleNumber(String sourceString) {
        try {
            Double.parseDouble(sourceString);
            return true;
        }
        catch (NumberFormatException e) {
            return false;
        }
    }
}
