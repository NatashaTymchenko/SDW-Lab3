import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

// Клас, що описує сутність "Абітурієнт"
class Abiturient {
    private int id;
    private String surname;
    private String address;
    private String phone;
    private int[] grades;

    public Abiturient(int id, String surname, String address, String phone, int[] grades) {
        this.id = id;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
        this.grades = grades;
    }

    public String getSurname() { return surname; }
    public int[] getGrades() { return grades; }

    // Обчислення середнього балу
    public double getAverageGrade() {
        if (grades == null || grades.length == 0) return 0;
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    // Перевірка на наявність незадовільних оцінок (нижче вказаного порогу)
    public boolean hasUnsatisfactoryGrades(int passThreshold) {
        if (grades == null) return false;
        for (int grade : grades) {
            if (grade < passThreshold) {
                return true;
            }
        }
        return false;
    }

    // Метод для виведення заголовка таблиці
    public static void printTableHeader() {
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-4s | %-15s | %-25s | %-15s | %-15s | %-12s |\n",
                "ID", "Прізвище", "Адреса", "Телефон", "Оцінки", "Середній бал");
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }

    // Метод для виведення об'єкта у вигляді рядка таблиці
    public void printRow() {
        // Перетворюємо масив оцінок у рядок для красивого виведення
        String gradesStr = Arrays.toString(grades).replaceAll("[\\[\\]]", "");

        System.out.printf("| %-4d | %-15s | %-25s | %-15s | %-15s | %-12.2f |\n",
                id, surname, address, phone, gradesStr, getAverageGrade());
    }
}

public class Task1 {

    // Поріг для незадовільної оцінки (наприклад, все що нижче 60 за 100-бальною шкалою)
    private static final int PASSING_GRADE_THRESHOLD = 60;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Створення масиву об'єктів (не менше 5)
        Abiturient[] abiturients = {
                new Abiturient(1, "Коваленко", "вул. Борщагівська, 15", "+380501112233", new int[]{85, 90, 78, 92}),
                new Abiturient(2, "Шевченко", "пр-т Берестейський, 42", "+380672223344", new int[]{55, 65, 70, 80}), // має 55 (незадовільно)
                new Abiturient(3, "Бойко", "вул. Хрещатик, 1", "+380633334455", new int[]{95, 98, 100, 96}),
                new Abiturient(4, "Ткаченко", "вул. Гарматна, 10", "+380994445566", new int[]{45, 50, 58, 60}), // має кілька незадовільних
                new Abiturient(5, "Мельник", "вул. Вадима Гетьмана, 2", "+380975556677", new int[]{75, 80, 85, 79})
        };

        // Виведення вихідних даних
        System.out.println("\n--- БАЗА ДАНИХ АБІТУРІЄНТІВ ---");
        printAbiturientArray(abiturients);

        // 2. Завдання 1: Список абітурієнтів з незадовільними оцінками
        System.out.println("\n[Пошук 1] Абітурієнти, що отримали незадовільні оцінки (нижче " + PASSING_GRADE_THRESHOLD + " балів):");
        filterByUnsatisfactoryGrades(abiturients);

        // 3. Завдання 2: Список абітурієнтів, у яких середній бал вище заданого
        System.out.println("\n[Пошук 2] Абітурієнти, у яких середній бал вище заданого.");
        double targetAverage = getValidDouble(scanner, "Введіть мінімальний середній бал для пошуку: ");
        filterByMinAverage(abiturients, targetAverage);

        scanner.close();
    }

// --- МЕТОДИ ФІЛЬТРАЦІЇ ---


    private static void filterByUnsatisfactoryGrades(Abiturient[] abiturients) {
        boolean found = false;
        Abiturient.printTableHeader();
        for (Abiturient abiturient : abiturients) {
            if (abiturient.hasUnsatisfactoryGrades(PASSING_GRADE_THRESHOLD)) {
                abiturient.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Відсутні дані за заданим критерієм пошуку (Жоден абітурієнт не має оцінок нижче " + PASSING_GRADE_THRESHOLD + ").");
        }
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }

    private static void filterByMinAverage(Abiturient[] abiturients, double minAverage) {
        boolean found = false;
        Abiturient.printTableHeader();
        for (Abiturient abiturient : abiturients) {
            if (abiturient.getAverageGrade() > minAverage) {
                abiturient.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Відсутні дані за заданим критерієм пошуку (Немає абітурієнтів із середнім балом вище " + minAverage + ").");
        }
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }

    // Допоміжний метод для виведення всього масиву
    private static void printAbiturientArray(Abiturient[] abiturients) {
        Abiturient.printTableHeader();
        for (Abiturient abiturient : abiturients) {
            abiturient.printRow();
        }
        System.out.println("----------------------------------------------------------------------------------------------------------");
    }

    // --- ОБРОБКА ВИКЛЮЧЕНЬ ---

    // Метод для безпечного зчитування числа з плаваючою крапкою (з обробкою помилок)
    private static double getValidDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // очищення буфера після успішного зчитування
                if (value < 0 || value > 100) {
                    System.out.println("Помилка: Середній бал має бути в межах від 0 до 100. Спробуйте ще раз.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка типу даних! Очікується число (використовуйте кому ',' для дробової частини). Спробуйте ще раз.");
                scanner.nextLine(); // очищення некоректного вводу, щоб уникнути нескінченного циклу
            }
        }
    }
}
