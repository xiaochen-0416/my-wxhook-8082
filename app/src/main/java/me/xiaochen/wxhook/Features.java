package me.xiaochen.wxhook;

import android.content.Context;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Feature registry. Every feature is wired behind its own switch from FeatureCatalog,
 * with hooks written independently against WeChat 8.0.82 (3240).
 */
public final class Features {

    private Features() {
    }

    public static void init(Context context, XC_LoadPackage.LoadPackageParam lpparam) {
        String config = Prefs.load(context);
        int enabled = 0;
        for (FeatureCatalog.Group g : FeatureCatalog.GROUPS) {
            for (FeatureCatalog.Item item : g.items) {
                if (Prefs.isEnabled(context, item.key)) enabled++;
            }
        }
        XposedBridge.log("[MYWXHOOK] Features.init: " + lpparam.packageName
                + " / " + lpparam.processName + ", catalog=" + FeatureCatalog.count()
                + ", enabled=" + enabled + ", configBytes=" + config.length());

        // Hook registration goes here, one feature per switch, e.g.:
        //   if (Prefs.isEnabled(context, "anti_revoke")) AntiRevoke.install(lpparam.classLoader);
    }
}
