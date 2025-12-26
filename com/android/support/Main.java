package com.android.support;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.widget.Toast;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
public class Main {
    public static Context context;
    private static ProgressDialog pDialog;

    private static native void CheckOverlayPermission(Context context2);

    public static void StartWithoutPermission(Context context2) {
        context = context2;
        CrashHandler.init(context2, true);
        new ApkKiller().attachBaseContext(context2);
        if (context2 instanceof Activity) {
            Menu menu = new Menu(context2);
            menu.SetWindowManagerActivity();
            menu.ShowMenu();
            FakeSign.s(Parcel.obtain());
            return;
        }
        CheckOverlayPermission(context2);
    }

    public static void Start(Context context2) {
        CrashHandler.init(context2, false);
        CheckOverlayPermission(context2);
        new ApkKiller().attachBaseContext(context2);
        FakeSign.s(Parcel.obtain());
    }

    public static void LoadSkin() {
        new SkinDL(context).execute(new Void[0]);
    }

    public static void offSkin() {
        renameFolder("/sdcard/Android/data/com.android.support/files/Resources_default", "Resources");
        Toast.makeText(context, "Khôi phục mặc định", 0).show();
    }

    public static boolean isFolderExists(String str) {
        File file = new File(str);
        return file.exists() && file.isDirectory();
    }

    private static void renameFolder(String str, String str2) {
        File file = new File(str);
        File file2 = new File(file.getParent(), str2);
        if (file2.exists()) {
            deleteFolder(file2);
        }
        file.renameTo(file2);
    }

    private static void deleteFolder(File file) {
        if (file.isDirectory()) {
            for (String str : file.list()) {
                deleteFolder(new File(file, str));
            }
        }
        file.delete();
    }

    public static void unzip(String str, String str2) throws IOException {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                String stringBuffer = new StringBuffer().append(new StringBuffer().append(str2).append(File.separator).toString()).append(nextEntry.getName()).toString();
                if (!nextEntry.isDirectory()) {
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(stringBuffer));
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, read);
                        }
                        bufferedOutputStream.close();
                    } finally {
                    }
                } else {
                    new File(stringBuffer).mkdirs();
                }
                zipInputStream.closeEntry();
            }
        } finally {
        }
    }

    private static class SkinDL extends AsyncTask<Void, Integer, Boolean> {
        private Context context;
        private ProgressDialog progressDialog;

        @Override
        protected Boolean doInBackground(Void[] voidArr) {
            return doInBackground2(voidArr);
        }

        @Override
        protected void onPostExecute(Boolean bool) {
            onPostExecute2(bool);
        }

        @Override
        protected void onProgressUpdate(Integer[] numArr) {
            onProgressUpdate2(numArr);
        }

        public SkinDL(Context context) {
            this.context = context;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            ProgressDialog progressDialog = new ProgressDialog(this.context);
            this.progressDialog = progressDialog;
            progressDialog.setMessage("Đang tải xuống...");
            this.progressDialog.setProgressStyle(1);
            this.progressDialog.setIndeterminate(false);
            this.progressDialog.setCancelable(false);
            this.progressDialog.show();
        }

        protected Boolean doInBackground2(Void... voidArr) {
            try {
                URL url = new URL("https://shopgamedvl.online/skin3.zip");
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    int contentLength = httpURLConnection.getContentLength();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream());
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(this.context.getFilesDir(), "skin3.zip"));
                    try {
                        byte[] bArr = new byte[1024];
                        long j = 0;
                        while (true) {
                            int read = bufferedInputStream.read(bArr);
                            if (read != -1) {
                                j += read;
                                publishProgress(new Integer((int) ((100 * j) / contentLength)));
                                fileOutputStream.write(bArr, 0, read);
                            } else {
                                fileOutputStream.close();
                                return new Boolean(true);
                            }
                        }
                    } catch (Throwable th) {
                        fileOutputStream.close();
                        throw th;
                    }
                }
            } catch (Exception e) {
                new Handler(Looper.getMainLooper()).post(new Runnable(this) {
                    private final SkinDL this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override
                    public void run() {
                        Toast.makeText(this.this$0.context, new StringBuffer().append("").append(e).toString(), 0).show();
                    }
                });
            }
            return new Boolean(false);
        }

        protected void onProgressUpdate2(Integer... numArr) {
            super.onProgressUpdate((Object[]) numArr);
            this.progressDialog.setProgress(numArr[0].intValue());
        }

        protected void onPostExecute2(Boolean bool) {
            this.progressDialog.dismiss();
            if (bool.booleanValue()) {
                new Handler(Looper.getMainLooper()).post(new Runnable(this) {
                    private final SkinDL this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override
                    public void run() {
                        try {
                            if (Main.isFolderExists("/sdcard/Android/data/com.android.support/files/Resources_default")) {
                                return;
                            }
                            new CopyFolderTask(this.this$0.context, new File("/sdcard/Android/data/com.android.support/files", "Resources"), new File("/sdcard/Android/data/com.android.support/files", "Resources_default")).execute(new Void[0]);
                        } catch (Exception e) {
                        }
                    }
                });
            } else {
                Toast.makeText(this.context, "Mod Skin Thất Bại", 0).show();
            }
        }
    }
}
