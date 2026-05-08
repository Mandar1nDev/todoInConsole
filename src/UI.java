import java.util.List;
import java.util.Scanner;

public class UI {
    private static Scanner scanner = new Scanner(System.in);

    public static void start() {
        while (true) {
            printHeader("TODO");
            System.out.println("Выберите хранилище:");
            System.out.println("  1. Память");
            System.out.println("  2. Файл");
            System.out.println("  0. Закрыть программу");
            System.out.println();

            int choice = readCommand();

            switch (choice) {
                case (0):
                    System.out.println("\nПрограмма завершена.");
                    System.exit(0);
                case (1):
                    getCommandForMemory();
                    break;
                case (2):
                    getCommandForFile();
                    break;
            }
        }
    }

    private static void getCommandForMemory() {
        printStorageMenu("Память");

        int command = readCommand();

        switch (command) {
            case (1):
                Commander.CommanderForMemory(command, createTheNote());
                break;
            case (2):
                Commander.CommanderForMemory(command);
                break;
            case (3):
                Commander.CommanderForMemory(3);
                break;
            case (4):
                Commander.CommanderForMemory(4);
                break;
            case (5):
                break;
        }
    }

    private static void getCommandForFile() {
        printStorageMenu("Файл");

        int command = readCommand();

        switch (command) {
            case (1):
                Commander.CommanderForFile(1, createTheNote());
                break;
            case (2):
                Commander.CommanderForFile(2);
                break;
            case (3):
                Commander.CommanderForFile(3);
                break;
            case (4):
                Commander.CommanderForFile(4);
                break;
            case (5):
                break;
        }
    }

    private static Note createTheNote() {
        printHeader("Новая заметка");
        String title = getTheTitle();
        String todo = getTheNote();
        return new Note(title, todo);
    }

    public static void printTitles(List<String> titles) {
        printHeader("Список заметок");

        for (int i = 0; i < titles.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + titles.get(i));
        }

        System.out.println();
    }

    public static String getTheTitle() {
        System.out.println("Введите название заметки:");
        return readText();
    }

    public static String getTheNote() {
        System.out.println("Введите текст заметки:");
        return readText();
    }

    public static String printTheTitle(List<String> titles) {
        printTitles(titles);
        return titles.get(readCommand() - 1);
    }

    public static void printTheNote(Note note) {
        printHeader("Заметка");
        System.out.println("Название: " + note.getTitle());
        System.out.println("Текст: " + note.getNote());
        System.out.println();
    }

    private static void printStorageMenu(String storageName) {
        printHeader("Хранилище: " + storageName);
        System.out.println("Выберите действие:");
        System.out.println("  1. Добавить заметку");
        System.out.println("  2. Получить заметку");
        System.out.println("  3. Получить все заметки");
        System.out.println("  4. Удалить заметку");
        System.out.println("  5. Назад");
        System.out.println();
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("================================");
        System.out.println(title);
        System.out.println("================================");
    }

    private static int readCommand() {
        System.out.print("> ");
        return Integer.parseInt(scanner.nextLine());
    }

    private static String readText() {
        System.out.print("> ");
        return scanner.nextLine();
    }
}
