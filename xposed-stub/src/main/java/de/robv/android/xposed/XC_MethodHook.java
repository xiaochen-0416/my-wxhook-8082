package de.robv.android.xposed;

import java.lang.reflect.Member;

/** Compile-only declaration of the public Xposed API. Provided at runtime by LSPosed. */
public abstract class XC_MethodHook {
    public static class MethodHookParam {
        public Member method;
        public Object thisObject;
        public Object[] args;
        public Object result;
        public Throwable throwable;

        public boolean hasResult() {
            throw new UnsupportedOperationException("compile-only stub");
        }

        public void setResult(Object result) {
            throw new UnsupportedOperationException("compile-only stub");
        }

        public Throwable getThrowable() {
            throw new UnsupportedOperationException("compile-only stub");
        }

        public void setThrowable(Throwable throwable) {
            throw new UnsupportedOperationException("compile-only stub");
        }
    }

    public class Unhook {
        public void unhook() {
            throw new UnsupportedOperationException("compile-only stub");
        }
    }

    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
    }

    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
    }
}
