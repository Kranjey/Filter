public class Main {

    public interface Filter<T> {
        T apply(T o);
    }

    public static <T> T[] filter(T[] array, Filter<T> filter) {
        @SuppressWarnings("unchecked")
        T[] result = (T[]) java.lang.reflect.Array.newInstance(
                array.getClass().getComponentType(),
                array.length
        );
        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        String[] strings = {"hello", "world", "java"};
        Filter<String> toUpperCaseFilter = new Filter<String>() {
            @Override
            public String apply(String o) {
                return o.toUpperCase();
            }
        };
        String[] filteredStrings = filter(strings, toUpperCaseFilter);
        System.out.println(java.util.Arrays.toString(filteredStrings));
        Integer[] numbers = {1, 2, 3, 4, 5};
        Filter<Integer> squareFilter = new Filter<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o * o;
            }
        };
        Integer[] squaredNumbers = filter(numbers, squareFilter);
        System.out.println(java.util.Arrays.toString(squaredNumbers));
        Integer[] doubledNumbers = filter(numbers, n -> n * 2);
        System.out.println(java.util.Arrays.toString(doubledNumbers));
    }
}
