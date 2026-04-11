package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
         userService.createUsersTable ();
         userService.saveUser ("Alex", "Kim",(byte)30);
         userService.saveUser ("Olga", "Kim",(byte)25);
         userService.saveUser ("Kirill", "Ivanov",(byte)35);
         userService.saveUser ("Bogdan", "Petrov",(byte)40);
         userService.getAllUsers().forEach(System.out::println);
         userService.cleanUsersTable();
         userService.dropUsersTable();
         // реализуйте алгоритм здесь
    }
}
