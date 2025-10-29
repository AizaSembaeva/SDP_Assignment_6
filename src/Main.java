import context.Sorter;
import sort.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {6, 9, 15, 34, 3, 8, 12};

        Sorter sorter = new Sorter(new BubbleSort());
        sorter.sort(numbers);
        System.out.println("Result: " + Arrays.toString(numbers));

        sorter.setStrategy(new QuickSort());
        numbers = new int[]{7, 10, 1, 5, 12, 4};
        sorter.sort(numbers);
        System.out.println("Result: " + Arrays.toString(numbers));
    }
}
