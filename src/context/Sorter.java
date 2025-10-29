package context;

import strategy.ISortStrategy;

public class Sorter {
    private ISortStrategy strategy;

    public Sorter(ISortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ISortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sort(int[] array) {
        strategy.sort(array);
    }
}
