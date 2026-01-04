/*
Задача #2. Замена for на forEach
Перед вами готовый к использованию метод printList(ArrayList<Integer>), который  все элементы списка по порядку выводит в консоль.

Сейчас метод реализован с использованием оператора for.

Задача: переписать реализацию метода printList(ArrayList<Integer>), используя метод списка forEach(), принимающий лямбда-выражение. Логика работы метода остается той же.

Подсказка: нужно использовать лямбда-выражение, передавая его в метод forEach().

public static void printList(ArrayList<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
 */

import java.util.ArrayList;

public class Main {

    public static void printList(ArrayList<Integer> list) {
        list.forEach(element -> System.out.println(element));
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(11);
        numbers.add(25);
        numbers.add(35);

        printList(numbers);
    }
}
