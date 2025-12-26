package com.android.support;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
public class Auth extends AsyncTask<String, Void, String> {
    public static String KEY;
    public static String KeyTime;
    public static String TAG = "Auth";
    private static Context context;
    public static String libURL;
    private ProgressDialog pDialog;
    private WeakReference<Context> weakActivity;
    private String urlLogin = "";
    private String phienban = "2";

    @Override
    protected String doInBackground(String[] strArr) {
        return doInBackground2(strArr);
    }

    @Override
    protected void onPostExecute(String str) {
        onPostExecute2(str);
    }

    public Auth(Context context2) {
        context = context2;
        this.weakActivity = new WeakReference<>(context2);
        ProgressDialog progressDialog = new ProgressDialog(context2);
        this.pDialog = progressDialog;
        progressDialog.setCancelable(false);
    }

    @Override
    protected void onPreExecute() {
        ProgressDialog progressDialog;
        if (this.weakActivity.get() == null || (progressDialog = this.pDialog) == null) {
            return;
        }
        progressDialog.setMessage("Đọc Mã...");
        this.pDialog.show();
    }

    protected String doInBackground2(String... strArr) {
        Throwable th;
        Context context2 = this.weakActivity.get();
        if (context2 == null || !isInternetAvailable(context2)) {
            return "Không có kết nối Internet";
        }
        new Handler(Looper.getMainLooper()).post(new Runnable(this) {
            private final Auth this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                if (this.this$0.pDialog != null) {
                    this.this$0.pDialog.setMessage("Kiểm Tra Key...");
                }
            }
        });
        try {
            if (strArr[0].equals("")) {
                return "Hãy Nhập KEY";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("auth", strArr[0]);
            jSONObject.put("phienban", this.phienban);
            jSONObject.put("device", Tools.getDeviceId());
            jSONObject.put("package","com.Example"); //pacakge
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.urlLogin).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setDoOutput(true);
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream.write(jSONObject.toString().getBytes());
                    dataOutputStream.close();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    }
                    bufferedReader.close();
                    httpURLConnection.disconnect();
                    String sb2 = sb.toString();
                    if (!Tools.isValidJson(sb2)) {
                        return sb2;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(sb2);
                        if (jSONObject2.getString("ketqua").equals("thanhcong")) {
                            KEY = jSONObject2.getString("auth");
                            KeyTime = jSONObject2.getString("hansudung");
                            Info.Awake(jSONObject2);
                            loadLib(jSONObject2.getString("lib"));
                            return "OK";
                        }
                        return jSONObject2.getString("mes");
                    } catch (Exception e) {
                        return new StringBuffer().append(new StringBuffer().append(e).append("\n\n").toString()).append(sb2).toString();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        dataOutputStream.close();
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        if (th != null) {
                            if (th != th) {
                                th.addSuppressed(th);
                                throw th;
                            }
                            throw th;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th = null;
            }
        } catch (Exception e2) {
            Tools.LogDialog(new StringBuffer().append(TAG).append("/doInBackground").toString(), e2.toString());
            return null;
        }
    }

    protected void onPostExecute2(String str) {
        ProgressDialog progressDialog;
        Context context2 = this.weakActivity.get();
        if (context2 != null && (progressDialog = this.pDialog) != null) {
            progressDialog.dismiss();
        }
        if (context2 == null || str == null || str.isEmpty()) {
            Tools.LogDialog(TAG, "Lỗi Không Xác Định");
            MainActivity.Login(context);
        } else if (str.equals("OK")) {
            new AlertDialog.Builder(context2).setTitle("Thành Công!").setMessage(new StringBuffer().append("Hạn Sử Dụng: ").append(KeyTime).toString()).setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
            Main.StartWithoutPermission(context);
        } else {
            Tools.LogDialog(TAG, str);
            MainActivity.Login(context);
        }
    }

    public void loadLib(String str) {
        String absolutePath = context.getFilesDir().getAbsolutePath();
        File file = new File(new StringBuffer().append(new StringBuffer().append(absolutePath).append("/").toString()).append("libmodule.so").toString());
        try {
            if (file.exists()) {
                file.delete();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(Tools.fromBase64(str));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
        }
        System.load(new StringBuffer().append(new StringBuffer().append(absolutePath).append("/").toString()).append("libmodule.so").toString());
        file.delete();
    }

    public void SaveLib(String str, String str2) {
        File file = new File(new StringBuffer().append(new StringBuffer().append(context.getFilesDir().getAbsolutePath()).append("/").toString()).append(str).toString());
        try {
            if (file.exists()) {
                file.delete();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(Tools.fromBase64(str2));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
        }
    }

    private static boolean isInternetAvailable(final Context context2) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(context2, new StringBuffer().append(new StringBuffer().append(Auth.TAG).append("/isInternetAvailable\n").toString()).append(e.toString()).toString(), 0).show();
                }
            });
            return false;
        }
    }
}
