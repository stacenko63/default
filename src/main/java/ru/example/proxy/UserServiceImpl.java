package ru.example.proxy;

public class UserServiceImpl implements UserService {
    @Override
    public String getName(Long id) {
        return "User_" + id;
    }
}