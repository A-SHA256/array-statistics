public class Calculate {

    private final Collector collector = new Collector();

    public int max, min, avg, sum = 0;

    private void calculations() {
        collector.numOfItems();
        collector.storeItems();

        max = collector.array[0];
        min = collector.array[0];
        for (int i : collector.array) {
            if (i > max) {
                max = i;
            }
            if (i < min) {
                min = i;
            }
            sum += i;
        }
        avg = sum / collector.array.length;
    }

    public void displayResults() {
        calculations();
        System.out.printf("Max value: %d%n", max);
        System.out.printf("Min value: %d%n", min);
        System.out.printf("Sum: %d%n", sum);
        System.out.printf("Average: %d%n", avg);
    }
}
