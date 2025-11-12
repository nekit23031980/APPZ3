package com.example.lab;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository; // Додано

// Рівень DAL: Репозиторій для користувачів (імітація БД)
@Repository // Вказуємо, що це компонент рівня DAL
public class UserRepository {
    // Імітація таблиці користувачів
    private static List<User> users = new ArrayList<>();
    
    // Початкове наповнення даними
    static {
        users.add(new User(1, "ivan"));
        users.add(new User(2, "petro"));
    }

    public User getByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    public User getById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }
}