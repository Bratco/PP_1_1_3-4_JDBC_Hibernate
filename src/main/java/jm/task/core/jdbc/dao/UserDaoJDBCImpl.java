package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    private static final String CREAT_TABLE = "CREATE TABLE IF NOT EXISTS users"
                                            +"(id BIGINT PRIMARY KEY AUTO_INCREMENT,"
                                            +"name VARCHAR (60),"
                                            +"lastname VARCHAR (60)"
                                            +"age TINYINT";

    private static final String DROP_TABLE = "DROP TABLE IF EXIST users";

    private static final String CLEAN_TABLE = "DELETE FROM users";

    private static final String SAVE_USER = "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)";

    private static final String DELETE_BY_ID = "DELETE FROM users WHERE id = ?";

    private static final String SELECT_ALL = "SELECT id, name, lastName,age FROM users";




    public UserDaoJDBCImpl() {

    }

    @Override
    public void createUsersTable() {
        try (Connection conn = Util.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(CREAT_TABLE);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка создания таблицы.", e);
        }

    }

    @Override
    public void dropUsersTable() {
        try (Connection conn = Util.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(CLEAN_TABLE);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления таблицы", e);
        }

    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Connection conn = Util.getConnection(); PreparedStatement pstmt = conn.prepareStatement(SAVE_USER)) {
            pstmt.setString (1, name);
            pstmt.setString (2, lastName);
            pstmt.setByte (3, age);
            pstmt.executeUpdate();
            System.out.println("User с именем - " + name +"добавлен в базу данных");
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка сохранения пользователя", e);
        }


    }

    @Override
    public void removeUserById(long id) {
        try (Connection conn = Util.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(DELETE_BY_ID)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления пользователя", e);
        }

    }

    @Override
    public List<User> getAllUsers() {
        List<User>users = new ArrayList<>();
        try (
                Connection conn = Util.getConnection();
                Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(SELECT_ALL);

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setLastName(rs.getString("lastName"));
                user.setAge(rs.getByte("age"));
                users.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения пользователей", e);
        }

        return users;
    }

    @Override
    public void cleanUsersTable() {
        try (Connection conn = Util.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(CLEAN_TABLE);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки таблицы", e);
        }

    }
}
