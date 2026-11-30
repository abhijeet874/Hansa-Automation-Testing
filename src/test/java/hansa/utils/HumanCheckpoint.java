package hansa.utils;

public final class HumanCheckpoint {

    private static final long OTP_WINDOW_MILLIS = 5000;

    private HumanCheckpoint() {
    }

    public static void awaitOtpEntry() {
        try {
            Thread.sleep(OTP_WINDOW_MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted during OTP window", e);
        }
    }
}
