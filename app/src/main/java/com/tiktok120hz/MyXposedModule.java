package com.tiktok120hz;

import android.app.Activity;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class MyXposedModule implements IXposedHookLoadPackage {
    private static final String TAG = "TikTok120Hz";
    private static final String TARGET_PKG = "com.zhiliaoapp.musically";

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (!lpparam.packageName.equals(TARGET_PKG)) return;

        XposedBridge.log(TAG + ": loaded in " + lpparam.packageName);
        Log.i(TAG, "loaded in " + lpparam.packageName);

        try {
            XposedHelpers.findAndHookMethod(Window.class, "setAttributes", WindowManager.LayoutParams.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        WindowManager.LayoutParams lp = (WindowManager.LayoutParams) param.args[0];
                        if (lp != null) {
                            lp.preferredRefreshRate = 120.0f;
                            param.args[0] = lp;
                        }
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": error setting refresh rate: " + t);
                    }
                }
            });
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": hook Window.setAttributes failed: " + t);
        }

        // Placeholder for quality hooks (ExoPlayer / OkHttp) - add once you identify exact classes in TikTok apk.
    }
}
