package service;

import exception.LibraryException;
import model.Student;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public Student register(String name, String login, String password) throws LibraryException {
        if (name.isEmpty() || login.isEmpty() || password.isEmpty()) {
            throw new LibraryException("Имя, логин и пароль не могут быть пустыми");
        }
        for (User user : users) {
            if (user.getLogin().equals(login)) {
                throw new LibraryException("Логин «" + login + "» уже занят");
            }
        }
        Student student = new Student(users.size() + 1, name, login, password);
        users.add(student);
        return student;
    }

    public User login(String login, String password) throws LibraryException {
        for (User user : users) {
            if (user.getLogin().equals(login) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new LibraryException("Неверный логин или пароль");
    }
}
