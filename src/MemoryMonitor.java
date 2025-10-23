public class MemoryMonitor {
    public static void printMemoryUsage(String label) {
        Runtime runtime = Runtime.getRuntime();

        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();

        IO.println("\n=== Memory Usage: " + label + " ===");
        IO.println(String.format("Used Memory:  %.2f MB", usedMemory / (1024.0 * 1024.0)));
        IO.println(String.format("Free Memory:  %.2f MB", freeMemory / (1024.0 * 1024.0)));
        IO.println(String.format("Total Memory: %.2f MB", totalMemory / (1024.0 * 1024.0)));
        IO.println(String.format("Max Memory:   %.2f MB", maxMemory / (1024.0 * 1024.0)));
    }

    public static void forceGarbageCollection() {
        System.gc();
        try {
            Thread.sleep(100); // Give GC time to run
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
