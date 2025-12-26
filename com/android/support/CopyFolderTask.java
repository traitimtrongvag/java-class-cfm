package com.android.support;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class CopyFolderTask extends AsyncTask<Void, Long, Void> {
    private static final String TAG;
    private Context context;
    private File destinationFolder;
    private ProgressDialog progressDialog;
    private File sourceFolder;

    static {
        try {
            TAG = Class.forName("com.android.support.CopyFolderTask").getSimpleName();
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override
    protected Void doInBackground(Void[] voidArr) {
        return doInBackground2(voidArr);
    }

    @Override
    protected void onPostExecute(Void r1) {
        onPostExecute2(r1);
    }

    @Override
    protected void onProgressUpdate(Long[] lArr) {
        onProgressUpdate2(lArr);
    }

    public CopyFolderTask(Context context, File file, File file2) {
        this.context = context;
        this.sourceFolder = file;
        this.destinationFolder = file2;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        ProgressDialog progressDialog = new ProgressDialog(this.context);
        this.progressDialog = progressDialog;
        progressDialog.setMessage("Copying...");
        this.progressDialog.setProgressStyle(1);
        this.progressDialog.setCancelable(false);
        this.progressDialog.show();
    }

    protected Void doInBackground2(Void... voidArr) {
        try {
            copyFolder(this.sourceFolder, this.destinationFolder);
        } catch (IOException e) {
            Log.e(TAG, "Error copying folder", e);
        }
        return null;
    }

    protected void onProgressUpdate2(Long... lArr) {
        super.onProgressUpdate((Object[]) lArr);
        this.progressDialog.setProgress((int) ((lArr[0].longValue() * 100) / lArr[1].longValue()));
    }

    protected void onPostExecute2(Void r3) {
        super.onPostExecute((CopyFolderTask) r3);
        this.progressDialog.dismiss();
        try {
            File file = new File(this.context.getFilesDir(), "skin3.zip");
            Main.unzip(file.getAbsolutePath(), "/sdcard/Android/data/com.android.support/files");
            file.delete();
            new AlertDialog.Builder(this.context).setMessage("Mod Skin Thành Công\nThoát Ứng dụng để áp dụng thay đổi").setPositiveButton("Thoát ứng dụng", new DialogInterface.OnClickListener(this) {
                private final CopyFolderTask this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    System.exit(0);
                }
            }).setNegativeButton("Hủy", new DialogInterface.OnClickListener(this) {
                private final CopyFolderTask this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } catch (Exception e) {
        }
    }

    private void copyFolder(File file, File file2) throws IOException {
        String[] list;
        if (file.isDirectory()) {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            for (String str : file.list()) {
                copyFolder(new File(file, str), new File(file2, str));
            }
            return;
        }
        copyFile(file, file2);
    }

    private void copyFile(File file, File file2) throws IOException {
        ?? r0 = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ?? fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            long length = file.length();
            long j = 0;
            while (true) {
                r0 = fileInputStream.read(bArr);
                if (r0 <= 0) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, r0);
                j += (long) r0;
                publishProgress(new Long(j), new Long(length));
            }
        } finally {
        }
    }
}
