
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class MyClass {

    /**
     * Практическое задание - Collection - фильтрация
     * Напишите метод filter, который принимает на вход массив любого типа, вторым арументом метод должен принимать класс,
     * реализующий интерфейс Filter, в котором один метод - T apply(T o) (параметризованный).
     * Метод должен быть реализован так чтобы возвращать новый массив, к каждому элементу которого была применена функция apply
     */
    public <T> T[] filter(T[] array, Filter<T> filter){
        Objects.requireNonNull(array,"Array cannot be null");
        Objects.requireNonNull(filter,"Filter cannot be null");

        T []result = Arrays.copyOf(array,array.length);
        for(int i =0;i<array.length;i++){
            result[i] = filter.apply(result[i]);
        }
        return result;
    }

    /**
     * Напишите метод, который получает на вход массив элементов и возвращает Map ключи
     * в котором - элементы, а значения - сколько раз встретился этот элемент
     */

    public <T> Map<T,Integer> countOfElements(T[] array){
        Objects.requireNonNull(array,"Array cannot be null");
        Map<T,Integer> resultMap = new ConcurrentHashMap<>();

        for (T element : array){
            resultMap.merge(element, 1, Integer::sum);
        }
        return resultMap;
    }

}
