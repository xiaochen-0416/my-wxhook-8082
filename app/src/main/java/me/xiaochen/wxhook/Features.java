package me.xiaochen.wxhook;

import android.content.Context;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Feature registry. Add new hooks here one by one, each behind its own switch.
 */
public final class Features {

    private Features() {
    }

    public static void init(Context context, XC_LoadPackage.LoadPackageParam lpparam) {
        XposedBridge.log("[MYWXHOOK] Features.init: framework ready for "
                + lpparam.packageName + " / " + lpparam.processName);

        // Feature hooks will be registered here, e.g.:
        //   if (isEnabled("anti_revoke")) AntiRevoke.install(lpparam.classLoader);
    }
}
