package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl();

        // Создаем таблицу
        userService.createUsersTable();

        // Добавляем пользователей
        userService.saveUser("Иван", "Иванов", (byte) 25);
        userService.saveUser("Петр", "Петров", (byte) 30);
        userService.saveUser("Мария", "Сидорова", (byte) 28);
        userService.saveUser("Анна", "Смирнова", (byte) 35);

        // Получаем всех пользователей
        System.out.println("Все пользователи:");
        userService.getAllUsers().forEach(System.out::println);

        // Очищаем таблицу
        userService.cleanUsersTable();

        // Удаляем таблицу
        userService.dropUsersTable();

        // Закрываем фабрику сессий (важно!)
        jm.task.core.jdbc.util.Util.closeSessionFactory();
    }
}
