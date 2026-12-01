package hansa.utils;

public final class InputDelay {

    private static final long DELAY_MILLIS = 1000;

    private InputDelay() {
    }

    public static void pause() {
        pauseSeconds(DELAY_MILLIS / 1000);
    }

    public static void pauseSeconds(long seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted during delay", e);
        }
    }
}
