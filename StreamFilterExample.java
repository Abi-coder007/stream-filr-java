import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        int sum = numbers.stream()
                         .mapToInt(n -> n)
                         .sum();

        System.out.println("Sum = " + sum);
    }
}