package me.xiaochen.wxhook;

import android.app.Application;
import android.content.Context;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Entry point of the standalone WeChat hook module.
 * Only the WeChat package is targeted; no third-party module code is used.
 */
public final class HookEntry implements IXposedHookLoadPackage {

    public static final String TARGET_PACKAGE = "com.tencent.mm";
    private static final String TAG = "[MYWXHOOK]";

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (lpparam == null || !TARGET_PACKAGE.equals(lpparam.packageName)) {
            return;
        }

        XposedBridge.log(TAG + " handleLoadPackage: " + lpparam.packageName
                + " / " + lpparam.processName + " / classLoader=" + lpparam.classLoader);

        // Framework class hook: stable across WeChat versions, gives us a real Context.
        XposedHelpers.findAndHookMethod(
                Application.class,
                "onCreate",
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        Context context = (Context) param.thisObject;
                        if (context == null || !TARGET_PACKAGE.equals(context.getPackageName())) {
                            return;
                        }
                        try {
                            XposedBridge.log(TAG + " Application.onCreate: attached to "
                                    + context.getPackageName() + ", module=" + BuildConfig.VERSION_NAME);
                            Features.init(context, lpparam);
                        } catch (Throwable t) {
                            XposedBridge.log(TAG + " init failed: " + t);
                        }
                    }
                });
    }
}
