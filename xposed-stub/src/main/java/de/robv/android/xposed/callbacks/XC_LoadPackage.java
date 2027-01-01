package de.robv.android.xposed.callbacks;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/** Compile-only declaration of the public Xposed API. Provided at runtime by LSPosed. */
public class XC_LoadPackage extends XC_Callback {
    public static final class LoadPackageParam extends XC_LoadPackage {
        public String packageName;
        public String processName;
        public ClassLoader classLoader;
        public ApplicationInfo appInfo;
    }
}
