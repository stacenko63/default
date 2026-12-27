package ru.example;

import ru.example.proxy.UserService;
import ru.example.proxy.UserServiceImpl;

import java.lang.reflect.Proxy;

public class Main {


    public static void main(String[] args) {
        UserService realService = new UserServiceImpl();

        // Первый аргумент - Загрузчик классов, который будет использоваться для определения класса прокси.
        // Обычно используется тот же загрузчик, что и у интерфейса.

        // Второй аргумент - Список интерфейсов, которые должен реализовывать прокси. В данном случае только UserService.
        // Прокси может реализовывать несколько интерфейсов одновременно.

        // Третий аргумент - Это обработчик вызовов методов, который определяет поведение прокси. Параметры:
        // proxyObj — сам прокси-объект (редко используется)
        // method — объект Method, представляющий вызываемый метод
        // arg — массив аргументов метода (Object[])

        // add feature-2
        // fix error
        // fix error-2
        // add new feature

    }
}
