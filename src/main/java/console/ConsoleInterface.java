package console;

import entity.User;
import service.UserService;
import service.UserServiceImpl;

import java.util.List;
import java.util.Scanner;

public class ConsoleInterface {

    private final UserService userService = new UserServiceImpl();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createUser();
                    break;
                case "2":
                    findUserById();
                    break;
                case "3":
                    findAllUsers();
                    break;
                case "4":
                    updateUsers();
                    break;
                case "5":
                    deleteUser();
                    break;
                case "0":
                    System.out.println("ПОКА!!!");
                    return;
                default:
                    System.out.println("Неверный ввод!!!");
            }
        }
    }

    public void printMenu() {
        System.out.println("\n*****Основное меню*****");
        System.out.println("1. Создать пользователя");
        System.out.println("2. Найти пользователя по ID");
        System.out.println("3. Показать всех пользователей");
        System.out.println("4. Обновить пользователя");
        System.out.println("5. Удалить пользователя");
        System.out.println("0. Выход");
        System.out.print("Выберите опцию: ");
    }

    public void createUser() {
        try {
            System.out.println("Имя:  ");
            String name = scanner.nextLine();
            System.out.println("Email:  ");
            String email = scanner.nextLine();
            System.out.println("Возраст:  ");
            int age = Integer.parseInt(scanner.nextLine());

            userService.createUser(name, email, age);
        } catch (NumberFormatException e) {
            System.out.println("Возраст должен быть числом");
        } catch (IllegalArgumentException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
    }

    private void findUserById() {
        try {
            System.out.println("Введите ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            User user = userService.getUserById(id);
            if (user != null) {
                System.out.println("Пользователь найден: " + user);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом");
        }
    }

    private void findAllUsers() {
        List<User> users = userService.getAllUsers();
        if(users.isEmpty()){
            System.out.println("Список пуст");
        }else {
            System.out.println("\n СПИСОК ПОЛЬЗОВАТЕЛЕЙ ");
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    private void updateUsers(){
        try {
            System.out.println("ID пользователя для обновления: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.println("Новое имя(оставьте пустым, если не меняется): ");
            String name = scanner.nextLine();
            System.out.println("Новый email(оставьте пустым, если не меняется): ");
            String email = scanner.nextLine();
            System.out.print("Новый возраст (оставьте пустым, если не меняется): ");
            String ageStr = scanner.nextLine();
            Integer age = ageStr.isEmpty() ? null : Integer.parseInt(ageStr);

            userService.updateUser(id, name.isEmpty() ? null : name, email.isEmpty() ? null : email, age);

        } catch (NumberFormatException e) {
            System.out.println("ID и возраст должны быть числами");

        }
    }

    private void deleteUser() {
        try { System.out.print("ID пользователя для удаления: ");
            int id = Integer.parseInt(scanner.nextLine());
            userService.deleteUser(id);
        }catch (NumberFormatException e) {
            System.out.println("ID должен быть числом");
        }
    }
}





