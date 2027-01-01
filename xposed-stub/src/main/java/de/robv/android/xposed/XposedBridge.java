package de.robv.android.xposed;

/** Compile-only declaration of the public Xposed API. Provided at runtime by LSPosed. */
public final class XposedBridge {
    private XposedBridge() {
    }

    public static void log(String text) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static void log(Throwable t) {
        throw new UnsupportedOperationException("compile-only stub");
    }
}
