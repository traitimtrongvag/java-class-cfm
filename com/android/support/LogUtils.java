package com.android.support;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class LogUtils {
    private static final String LOG_FILE_NAME = "log.txt";
    private static final int MAX_LOG_SIZE = 5242880;
    private static final String TAG = "LogUtils";
    private static Context appContext;
    private static File logFile;

    public static void init(Context context) {
        Context applicationContext = context.getApplicationContext();
        appContext = applicationContext;
        try {
            File file = new File(applicationContext.getFilesDir(), "log.txt");
            logFile = file;
            if (!file.exists()) {
                logFile.createNewFile();
                writeToFile("=== LOG FILE INITIALIZED ===\n");
            }
            if (logFile.length() > 5242880) {
                logFile.delete();
                logFile.createNewFile();
                writeToFile("=== LOG FILE ROTATED (MAX SIZE REACHED) ===\n");
            }
        } catch (Exception e) {
            Log.e("LogUtils", new StringBuffer().append("Error initializing log file: ").append(e.getMessage()).toString());
        }
    }

    private static void writeToFile(String str) {
        if (logFile == null || appContext == null) {
            return;
        }
        try {
            String stringBuffer = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("[").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date())).toString()).append("] ").toString()).append(str).toString()).append("\n").toString();
            FileWriter fileWriter = new FileWriter(logFile, true);
            fileWriter.append((CharSequence) stringBuffer);
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception e) {
            Log.e("LogUtils", new StringBuffer().append("Error writing to log file: ").append(e.getMessage()).toString());
        }
    }

    public static void d(String str, String str2) {
        Log.d(str, str2);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("DEBUG/").append(str).toString()).append(": ").toString()).append(str2).toString());
    }

    public static void i(String str, String str2) {
        Log.i(str, str2);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("INFO/").append(str).toString()).append(": ").toString()).append(str2).toString());
    }

    public static void w(String str, String str2) {
        Log.w(str, str2);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("WARN/").append(str).toString()).append(": ").toString()).append(str2).toString());
    }

    public static void e(String str, String str2) {
        Log.e(str, str2);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("ERROR/").append(str).toString()).append(": ").toString()).append(str2).toString());
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("ERROR/").append(str).toString()).append(": ").toString()).append(str2).toString()).append("\n").toString()).append(getStackTrace(th)).toString());
    }

    public static void exception(String str, Exception exc) {
        Log.e(str, "Exception", exc);
        writeToFile(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("EXCEPTION/").append(str).toString()).append(": ").toString()).append(exc.getMessage()).toString()).append("\n").toString()).append(getStackTrace(exc)).toString());
    }

    private static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String getLogFilePath() {
        File file = logFile;
        if (file != null && file.exists()) {
            return logFile.getAbsolutePath();
        }
        return null;
    }

    public static void clearLog() {
        try {
            File file = logFile;
            if (file == null || !file.exists()) {
                return;
            }
            logFile.delete();
            logFile.createNewFile();
            writeToFile("=== LOG FILE CLEARED ===\n");
        } catch (Exception e) {
            Log.e("LogUtils", new StringBuffer().append("Error clearing log file: ").append(e.getMessage()).toString());
        }
    }
}
