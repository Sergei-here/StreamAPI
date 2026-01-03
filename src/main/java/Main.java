/*
Задача #1. Преобразование потока строк в строку
Задача состоит в том, чтобы метод getStringFromStream(Stream<String>) превращал входящий поток строк стримов в строку, слова в которой нужно разделить пробелом. Порядок слов в строке должен быть равен порядку слов в потоке.

Подсказка: Для реализации можно использовать метод collect() у  Stream<String>. В качестве параметра нужно передать коллектор (объект типа Collector<String>). Коллектор можно получить, вызвав метод joining() у класса Collectors.

public static String getStringFromStream(Stream<String> stringStream) {
        //напишите тут ваш код
        return "";
}
 */

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        Stream<String> test = Stream.of("Stream1", "Stream2");
        System.out.println(getStringFromStream(test));
    }

    public static String getStringFromStream(Stream<String> stringStream) {
        return stringStream.collect(Collectors.joining(" "));
    }
}
