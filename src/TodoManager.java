import java.util.ArrayList;
import java.util.Scanner;

public class TodoManager {
    private ArrayList<String> todoList;
    private Scanner scanner;

    public TodoManager() {
        todoList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void exec() {
        System.out.println("=== Менеджер списка дел ===");

        while (true) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice >= 0 && choice <= 4) {
                switch (choice) {
                    case 0:
                        System.out.println("Выход из программы.");
                        return;
                    case 1:
                        add();
                        break;
                    case 2:
                        displayTodo();
                        break;
                    case 3:
                        deleteByNumber();
                        break;
                    case 4:
                        deleteByText();
                        break;
                }
            }
            else {
                System.out.println("Неверный выбор. Пожалуйста, выберите от 0 до 4.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\nВыберите операцию:");
        System.out.println("0 - Выход");
        System.out.println("1 - Добавить дело");
        System.out.println("2 - Показать дела");
        System.out.println("3 - Удалить дело по номеру");
        System.out.println("4 - Удалить дело по тексту");
        System.out.print("Ваш выбор: ");
    }

    private void add() {
        System.out.print("Введите название задачи: ");
        String todo = scanner.nextLine();

        if (todo.isEmpty()) {
            System.out.println("Дело не может быть пустым!");
            return;
        }

        // Проверяем уникальность
        if (todoList.contains(todo)) {
            System.out.println("Такое дело уже существует в списке!");
            return;
        }

        todoList.add(todo);
        System.out.println("Добавлено!");
    }

    private void displayTodo() {
        if (todoList.isEmpty()) {
            System.out.println("Список дел пуст.");
            return;
        }

        System.out.println("\nВаш список дел:");
        for (int i = 0; i < todoList.size(); i++) {
            System.out.println((i + 1) + ". " + todoList.get(i));
        }
    }

    private void deleteByNumber() {
        if (todoList.isEmpty()) {
            System.out.println("Список дел пуст.");
            return;
        }

        displayTodo();
        System.out.print("Введите номер дела для удаления: ");

        try {
            int number = Integer.parseInt(scanner.nextLine());

            if (number < 0 || number > todoList.size()) {
                System.out.println("Нет дела с номером " + number + ".");
            } else {
                String removedTodo = todoList.remove(number - 1);
                System.out.println("Удалено!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Введите корректный номер дела.");
        }
    }

    private void deleteByText() {
        if (todoList.isEmpty()) {
            System.out.println("Список дел пуст. Нечего удалять.");
            return;
        }

        System.out.print("Введите задачу для удаления: ");
        String text = scanner.nextLine();

        if (text.isEmpty()) {
            System.out.println("Текст не может быть пустым!");
            return;
        }

        if (todoList.contains(text)) {
            todoList.remove(text);
            System.out.println("Удалено!");
        } else {
            System.out.println("Не найдено дело с текстом \"" + text + "\".");
        }
    }
}