package hansa.utils;

public final class InputDelay {

    private static final long DELAY_MILLIS = 1000;

    private InputDelay() {
    }

    public static void pause() {
        try {
            Thread.sleep(DELAY_MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted during input delay", e);
        }
    }
}
