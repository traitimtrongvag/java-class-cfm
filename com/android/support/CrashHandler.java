package com.android.support;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
public final class CrashHandler {
    public static final Thread.UncaughtExceptionHandler DEFAULT_UNCAUGHT_EXCEPTION_HANDLER = Thread.getDefaultUncaughtExceptionHandler();

    public static void init(final Context context, boolean z) {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable th) {
                Log.e("AppCrash", "Error just lunched ");
                try {
                    tryUncaughtException(thread, th);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    if (CrashHandler.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER != null) {
                        CrashHandler.DEFAULT_UNCAUGHT_EXCEPTION_HANDLER.uncaughtException(thread, th);
                    } else {
                        System.exit(2);
                    }
                }
            }

            private void tryUncaughtException(Thread thread, Throwable th) {
                String valueOf;
                Log.e("AppCrash", "Try saving log");
                String format = new SimpleDateFormat("yyyy_MM_dd-HH_mm_ss").format(new Date());
                String stringBuffer = new StringBuffer().append(new StringBuffer().append("mod_menu_crash_").append(format).toString()).append(".txt").toString();
                if (Build.VERSION.SDK_INT >= 30) {
                    valueOf = "/storage/emulated/0/Documents/";
                } else {
                    valueOf = String.valueOf(context.getExternalFilesDir(null));
                }
                File file = new File(valueOf, stringBuffer);
                String str = "unknown";
                long j = 0;
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    str = packageInfo.versionName;
                    j = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                } catch (PackageManager.NameNotFoundException e) {
                }
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                String stringWriter2 = stringWriter.toString();
                printWriter.close();
                StringBuilder sb = new StringBuilder();
                sb.append("************* Crash Head ****************\n");
                sb.append("Time Of Crash      : ").append(format).append("\n");
                sb.append("Device Manufacturer: ").append(Build.MANUFACTURER).append("\n");
                sb.append("Device Model       : ").append(Build.MODEL).append("\n");
                sb.append("Android Version    : ").append(Build.VERSION.RELEASE).append("\n");
                sb.append("Android SDK        : ").append(Build.VERSION.SDK_INT).append("\n");
                sb.append("App VersionName    : ").append(str).append("\n");
                sb.append("App VersionCode    : ").append(j).append("\n");
                sb.append("************* Crash Head ****************\n");
                sb.append("\n").append(stringWriter2);
                try {
                    writeFile(file, sb.toString());
                } catch (IOException e2) {
                }
                Toast.makeText(context, "Game has crashed unexpectedly", 1).show();
                Toast.makeText(context, new StringBuffer().append("Log saved to: ").append(String.valueOf(file).replace("/storage/emulated/0/", "")).toString(), 1).show();
                Log.e("AppCrash", "Done");
                System.exit(2);
            }

            private void writeFile(File file, String str) throws IOException {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(str.getBytes());
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                }
            }
        });
    }
}
