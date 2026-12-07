
public class MemoryLab {

    // 1. StackOverflowError experiment
    static int depth = 0;

    static void recursiveCall() {
        depth++;
        recursiveCall();
    }

    static void testStack() {
        depth = 0;

        try {
            recursiveCall();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError occurred!");
            System.out.println("Maximum recursion depth reached: " + depth);
        }
    }

    // 2. OutOfMemoryError experiment
    static void testHeap() {
        java.util.List<byte[]> memory = new java.util.ArrayList<>();
        long totalAllocated = 0;

        try {
            while (true) {
                // Allocate 1 MB at a time
                byte[] block = new byte[1024 * 1024];
                memory.add(block);
                totalAllocated += block.length;

                System.out.println(
                        "Allocated: " + (totalAllocated / (1024 * 1024)) + " MB"
                );
            }
        } catch (OutOfMemoryError e) {
            System.out.println("OutOfMemoryError occurred!");
            System.out.println(
                    "Total allocated before error: "
                            + (totalAllocated / (1024 * 1024)) + " MB"
            );
        }
    }

    // 3. String concatenation performance
    static void testStrings() {
        int count = 30000;

        long start = System.nanoTime();

        String result1 = "";

        for (int i = 0; i < count; i++) {
            result1 += "a";
        }

        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < count; i++) {
            builder.append("a");
        }

        String result2 = builder.toString();

        long builderTime = System.nanoTime() - start;

        System.out.println("String length: " + result1.length());
        System.out.println("String += time: " + stringTime + " ns");
        System.out.println("StringBuilder time: " + builderTime + " ns");
        System.out.println("Results equal: " + result1.equals(result2));
    }

    // 4. Integer cache == pitfall
    static void testIntegerCache() {
        Integer a = 100;
        Integer b = 100;

        Integer x = 200;
        Integer y = 200;

        System.out.println("a == b (100): " + (a == b));
        System.out.println("x == y (200): " + (x == y));

        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("x.equals(y): " + x.equals(y));
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Choose an experiment:");
            System.out.println("stack");
            System.out.println("heap");
            System.out.println("strings");
            System.out.println("integer");
            return;
        }

        switch (args[0].toLowerCase()) {

            case "stack":
                testStack();
                break;

            case "heap":
                testHeap();
                break;

            case "strings":
                testStrings();
                break;

            case "integer":
                testIntegerCache();
                break;

            default:
                System.out.println("Invalid experiment name.");
        }
    }
}
