package com.android.support;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Base64;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public class Tools {
    public static String TAG = "Tools";
    public static Context context;

    public static void Awake(Context context2) {
        context = context2;
    }

    public static boolean isActivityActive(Context context2) {
        if (context2 instanceof Activity) {
            Activity activity = (Activity) context2;
            return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
        }
        return false;
    }

    public static String bytesToString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i += 8192) {
            stringBuffer.append(new String(bArr, i, Math.min(8192, bArr.length - i)));
        }
        return stringBuffer.toString();
    }

    public static String readStream(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } finally {
        }
    }

    public static boolean loadLibraryFromAssets(String str) {
        Context context2 = context;
        if (context2 == null) {
            return false;
        }
        try {
            InputStream open = context2.getAssets().open(str);
            if (str.contains("/")) {
                String[] split = str.split("/");
                str = split[split.length - 1];
            }
            File file = new File(new StringBuffer().append(new StringBuffer().append(context.getFilesDir()).append("/").toString()).append(str).toString());
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    open.close();
                    System.load(file.getAbsolutePath());
                    file.delete();
                    return true;
                }
            }
        } catch (Exception e) {
            LogDialog(TAG, new StringBuffer().append("").append(e).toString());
            return false;
        }
    }

    public static void setSaveData(String str, String str2, String str3) {
        context.getSharedPreferences(str3, 0).edit().putString(str, str2).apply();
    }

    public static String getSaveData(String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str2, 0);
        return sharedPreferences.contains(str) ? sharedPreferences.getString(str, "") : "";
    }

    public static int ArmBIT() {
        return System.getProperty("os.arch").contains("aarch64") ? 64 : 32;
    }

    public static String getPackageName() {
        Context context2 = context;
        return context2 == null ? "" : context2.getPackageName();
    }

    public static boolean isValidJson(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            return false;
        }
    }

    public static String getAppName() {
        Context context2 = context;
        if (context2 == null) {
            return "";
        }
        try {
            PackageManager packageManager = context2.getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException e) {
            LogDialog(TAG, new StringBuffer().append("").append(e).toString());
            return "";
        }
    }

    private static boolean isFolderExists(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.isDirectory();
            }
            return false;
        } catch (Exception e) {
            LogDialog(TAG, new StringBuffer().append("").append(e).toString());
            return false;
        }
    }

    private static void deleteFolder(File file) {
        try {
            if (file.isDirectory()) {
                for (String str : file.list()) {
                    deleteFolder(new File(file, str));
                }
            }
            file.delete();
        } catch (Exception e) {
            LogDialog(TAG, new StringBuffer().append("").append(e).toString());
        }
    }

    public static boolean isObbFileExists(String str) {
        return new File(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(Environment.getExternalStorageDirectory()).append("/Android/obb/").toString()).append(context.getPackageName()).toString()).append("/").toString()).append(str).toString()).exists();
    }

    public static void LogDialog(final String str, final String str2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder builder = new AlertDialog.Builder(Tools.context);
                builder.setTitle(new StringBuffer().append("Thông Báo: ").append(str).toString());
                TextView textView = new TextView(Tools.context);
                textView.setText(str2);
                textView.setTextIsSelectable(true);
                int i = (int) (Tools.context.getResources().getDisplayMetrics().density * 16);
                textView.setPadding(i, i, i, i);
                builder.setView(textView);
                builder.setPositiveButton("OK", (DialogInterface.OnClickListener) null);
                builder.show();
            }
        });
    }

    public static String getDeviceId() {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public static void OpenUrl(String str) {
        OpenUrl(str, "com.android.chrome");
    }

    public static void OpenUrl(final String str, final String str2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                try {
                    Tools.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).setPackage(str2));
                } catch (Exception e) {
                    try {
                        Tools.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    } catch (Exception e2) {
                        Tools.LogDialog(Tools.TAG, new StringBuffer().append("Fall To Open Url: ").append(e2).toString());
                    }
                }
            }
        });
    }

    public static String getClipboardText() {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager != null && clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClipDescription().hasMimeType("text/plain")) {
            return clipboardManager.getPrimaryClip().getItemAt(0).getText().toString();
        }
        return "";
    }

    public static void copyFileToObb(InputStream inputStream, String str) throws IOException {
        File file = new File(new StringBuffer().append(new StringBuffer().append(System.getenv("EXTERNAL_STORAGE")).append("/Android/obb/").toString()).append(context.getPackageName()).toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileOutputStream.flush();
                fileOutputStream.close();
                inputStream.close();
                return;
            }
        }
    }

    public static void copyFileToObb(File file, String str) {
        File file2 = new File(new StringBuffer().append(new StringBuffer().append(Environment.getExternalStorageDirectory()).append("/Android/obb/").toString()).append(context.getPackageName()).toString());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, str);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    file.delete();
                    return;
                }
            }
        } catch (IOException e) {
            LogDialog(TAG, new StringBuffer().append("").append(e).toString());
        }
    }

    public static String extractKey(String str) {
        int indexOf = str.indexOf("KEY : ");
        if (indexOf == -1) {
            return str;
        }
        int length = indexOf + "KEY : ".length();
        int indexOf2 = str.indexOf(10, length);
        if (indexOf2 == -1) {
            indexOf2 = str.length();
        }
        return str.substring(length, indexOf2).trim();
    }

    public static String toBase64(String str) {
        return Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 2);
    }

    public static String toBase64(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static byte[] fromBase64(String str) {
        return Base64.decode(str, 2);
    }

    public static String fromBase64String(String str) {
        return new String(Base64.decode(str, 2), StandardCharsets.UTF_8);
    }

    public static void downloadAndMoveFile(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.getContentLength();
        InputStream inputStream = httpURLConnection.getInputStream();
        File file = new File(context.getFilesDir(), str2);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileOutputStream.close();
                inputStream.close();
                moveFileToObb(file, str2);
                return;
            }
        }
    }

    public static void moveFileToObb(File file, String str) {
        File file2 = new File(new StringBuffer().append("/sdcard/Android/obb/").append(context.getPackageName()).toString());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        file.renameTo(new File(file2, str));
    }

    public static void downloadFileDrive(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        InputStream inputStream = httpURLConnection.getInputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(new StringBuffer().append(new StringBuffer().append(context.getFilesDir()).append("/").toString()).append(str2).toString());
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileOutputStream.close();
                inputStream.close();
                httpURLConnection.disconnect();
                copyFileToObb(new File(new StringBuffer().append(new StringBuffer().append(context.getFilesDir()).append("/").toString()).append(str2).toString()), str2);
                return;
            }
        }
    }

    public static String getFileNameFromURL(String str) {
        try {
            return str.substring(str.lastIndexOf(47) + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "null";
        }
    }

    public static String addLinkToJson(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            jSONArray.put(str2);
            return jSONArray.toString();
        } catch (JSONException e) {
            return str;
        }
    }

    public static boolean unzip(String str, String str2) {
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        byte[] bArr = new byte[8192];
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                File file2 = new File(new StringBuffer().append(new StringBuffer().append(str2).append(File.separator).toString()).append(nextEntry.getName()).toString());
                new File(file2.getParent()).mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    int read = zipInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                zipInputStream.closeEntry();
            }
            zipInputStream.closeEntry();
            zipInputStream.close();
            fileInputStream.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String pathTaiNguyen(String str) {
        return new StringBuffer().append(new StringBuffer().append(context.getFilesDir()).append("/tainguyen/").toString()).append(str).toString();
    }

    public static void setFontFromFile(TextView textView, String str) {
        try {
            textView.setTypeface(Typeface.createFromFile(new File(pathTaiNguyen(str))), 1);
        } catch (Exception e) {
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = 1;
        if (i4 > i2 || i3 > i) {
            int i6 = i4 / 2;
            int i7 = i3 / 2;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static Bitmap decodeSampleBitmapFromPath(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = calculateInSampleSize(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static void setImagePath(ImageView imageView, String str) {
        imageView.setImageBitmap(decodeSampleBitmapFromPath(pathTaiNguyen(str), 1024, 1024));
    }
}
