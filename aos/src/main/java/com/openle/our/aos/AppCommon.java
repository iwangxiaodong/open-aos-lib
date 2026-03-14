package com.openle.our.aos;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

public class AppCommon {

    //  or public static boolean IS_FULL_CHANNEL = BuildConfig.APPLICATION_ID.toLowerCase().endsWith(".fullchannel");
    public static boolean isFullChannelAtRuntime(Context context) {
        return context.getPackageName().toLowerCase().endsWith(".fullchannel");
    }

    //  启用 BuildConfig 后，可直接用 BuildConfig.DEBUG
    public static boolean isDebugAtRuntime(Context context) {
        return (context.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0;
    }

    //  非Android Library项目建议直接使用 int 类型的 BuildConfig.VERSION_CODE
    public static int versionCode(Context context) {
        PackageInfo info = null;
        try {
            //  PackageManager.GET_CONFIGURATIONS 缩小了包信息的字段量，仅包含Version等基本信息
            info = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.GET_CONFIGURATIONS);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace(System.err);
        }
        return info != null ? Math.toIntExact(info.getLongVersionCode()) : 0;
    }

    //  Godot 项目则可换用 ProjectSettings.GetSetting("application/config/version");
    public static String versionName(Context context) {
        PackageInfo info = null;
        try {
            info = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.GET_CONFIGURATIONS);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace(System.err);
        }
        return info != null ? info.versionName : null;
    }

    public static String appName(Context context) {
        String appName = null;
        try {
            appName = context.getPackageManager().getPackageInfo(
                            context.getPackageName(), PackageManager.GET_CONFIGURATIONS).applicationInfo
                    .loadLabel(context.getPackageManager()).toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace(System.err);
        }
        return appName;
    }
}
