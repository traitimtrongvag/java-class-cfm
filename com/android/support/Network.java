package com.android.support;

import android.app.ProgressDialog;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class Network {
    private static final String TAG = "Network";
    private static Context context;
    private static ExecutorService executorService = Executors.newSingleThreadExecutor();
    private static ProgressDialog progressDialog;

    public static void Awake(Context context2) {
        context = context2;
    }

    public static boolean isAwake() {
        return context != null;
    }

    public static String GET(String str) {
        try {
            return sendGetRequest(str).get();
        } catch (Exception e) {
            Tools.LogDialog("Network", new StringBuffer().append("Error GET: ").append(e.getMessage()).toString());
            return new StringBuffer().append("ERRO: ").append(e).toString();
        }
    }

    public static String POST(String str, String str2) {
        try {
            return sendPostRequest(str, str2).get();
        } catch (Exception e) {
            Tools.LogDialog("Network", new StringBuffer().append("Error POST: ").append(e.getMessage()).toString());
            return new StringBuffer().append("ERRO: ").append(e).toString();
        }
    }

    public static boolean Download(String str, String str2) {
        try {
            Boolean bool = downloadFile(str, str2).get();
            Boolean bool2 = bool;
            return bool.booleanValue();
        } catch (Exception e) {
            Tools.LogDialog("Network", new StringBuffer().append("Error Download: ").append(e.getMessage()).toString());
            return false;
        }
    }

    public static boolean isLink(String str) {
        try {
            Boolean bool = isLinkAccessible(str).get();
            Boolean bool2 = bool;
            return bool.booleanValue();
        } catch (Exception e) {
            Tools.LogDialog("Network", new StringBuffer().append("Error isLinkAccessible: ").append(e.getMessage()).toString());
            return false;
        }
    }

    public static Future<String> sendGetRequest(final String str) {
        return executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                return call2();
            }

            @Override
            public String call2() throws Exception {
                Throwable th;
                try {
                    URL url = new URL(str);
                    HttpURLConnection.setFollowRedirects(false);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(10000);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine != null) {
                                    sb.append(readLine);
                                } else {
                                    httpURLConnection.disconnect();
                                    String sb2 = sb.toString();
                                    bufferedReader.close();
                                    return sb2;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                if (th == null) {
                                    throw th;
                                } else if (th != th) {
                                    th.addSuppressed(th);
                                    throw th;
                                } else {
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = null;
                    }
                } catch (Exception e) {
                    Tools.LogDialog("Network", new StringBuffer().append("Error Send GET: ").append(e.getMessage()).toString());
                    return null;
                }
            }
        });
    }

    public static Future<String> sendPostRequest(final String str, final String str2) {
        return executorService.submit(new Callable<String>() {
            @Override
            public String call() throws Exception {
                return call2();
            }

            @Override
            public String call2() throws Exception {
                Throwable th;
                Throwable th2;
                try {
                    URL url = new URL(str);
                    HttpURLConnection.setFollowRedirects(false);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(10000);
                    try {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        try {
                            dataOutputStream.write(str2.getBytes());
                            dataOutputStream.flush();
                            dataOutputStream.close();
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                dataOutputStream.close();
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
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
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                            try {
                                StringBuilder sb = new StringBuilder();
                                while (true) {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine != null) {
                                        sb.append(readLine);
                                    } else {
                                        httpURLConnection.disconnect();
                                        String sb2 = sb.toString();
                                        bufferedReader.close();
                                        return sb2;
                                    }
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                try {
                                    bufferedReader.close();
                                    throw th2;
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (th2 != null) {
                                        if (th2 != th) {
                                            th2.addSuppressed(th);
                                            throw th2;
                                        }
                                        throw th2;
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            th2 = null;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        th = null;
                    }
                } catch (Exception e) {
                    Tools.LogDialog("Network", new StringBuffer().append("Error Send POST: ").append(e.getMessage()).toString());
                    return null;
                }
            }
        });
    }

    public static Future<Boolean> downloadFile(final String str, final String str2) {
        return executorService.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                return call();
            }

            @Override
            public Boolean call() throws Exception {
                HttpURLConnection httpURLConnection;
                BufferedInputStream bufferedInputStream;
                Exception e;
                FileOutputStream fileOutputStream = null;
                try {
                    if (Network.isFileModified(str, str2)) {
                        return new Boolean(true);
                    }
                    httpURLConnection = (HttpURLConnection) new URL(new StringBuffer().append(new StringBuffer().append(str).append("?timestamp=").toString()).append(System.currentTimeMillis()).toString()).openConnection();
                    try {
                        try {
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setReadTimeout(10000);
                            httpURLConnection.connect();
                            if (httpURLConnection.getResponseCode() != 200) {
                                Boolean bool = new Boolean(false);
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception e2) {
                                        Tools.LogDialog("Network", new StringBuffer().append("").append(e2).toString());
                                    }
                                }
                                return bool;
                            }
                            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                            try {
                                try {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(str2);
                                    try {
                                        try {
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int read = bufferedInputStream.read(bArr);
                                                if (read == -1) {
                                                    break;
                                                }
                                                fileOutputStream2.write(bArr, 0, read);
                                            }
                                            Network.setFileModified(str, str2);
                                            Boolean bool2 = new Boolean(true);
                                            try {
                                                fileOutputStream2.close();
                                                bufferedInputStream.close();
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                            } catch (Exception e3) {
                                                Tools.LogDialog("Network", new StringBuffer().append("").append(e3).toString());
                                            }
                                            return bool2;
                                        } catch (Exception e4) {
                                            e = e4;
                                            fileOutputStream = fileOutputStream2;
                                            Tools.LogDialog("Network", new StringBuffer().append("Error downloading file: ").append(e.getMessage()).toString());
                                            Boolean bool3 = new Boolean(false);
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Exception e5) {
                                                    Tools.LogDialog("Network", new StringBuffer().append("").append(e5).toString());
                                                    return bool3;
                                                }
                                            }
                                            if (bufferedInputStream != null) {
                                                bufferedInputStream.close();
                                            }
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            return bool3;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream = fileOutputStream2;
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e6) {
                                                Tools.LogDialog("Network", new StringBuffer().append("").append(e6).toString());
                                                throw th;
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedInputStream = null;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        bufferedInputStream = null;
                    }
                } catch (Exception e9) {
                    bufferedInputStream = null;
                    e = e9;
                    httpURLConnection = null;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = null;
                    bufferedInputStream = null;
                }
            }
        });
    }

    public static Future<Boolean> isLinkAccessible(final String str) {
        return executorService.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                return call();
            }

            @Override
            public Boolean call() throws Exception {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setRequestMethod("HEAD");
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    return new Boolean(httpURLConnection.getResponseCode() == 200);
                } catch (Exception e) {
                    Tools.LogDialog("Network", new StringBuffer().append("").append(e).toString());
                    return new Boolean(false);
                }
            }
        });
    }

    private static boolean isConnectedToInternet() {
        NetworkInfo activeNetworkInfo;
        if (!isAwake()) {
            Tools.LogDialog("Network", "Context Null");
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) ? false : true;
    }

    public static boolean isFileModified(String str, String str2) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(new StringBuffer().append(new StringBuffer().append(str).append("?timestamp=").toString()).append(System.currentTimeMillis()).toString()).openConnection();
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            long lastModified = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getLastModified() : 0;
            httpURLConnection.disconnect();
            File file = new File(str2);
            if (file.exists()) {
                return lastModified == file.lastModified();
            }
            return false;
        } catch (Exception e) {
            Tools.LogDialog("Network", new StringBuffer().append("").append(e).toString());
            return false;
        }
    }

    public static void setFileModified(String str, String str2) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(new StringBuffer().append(new StringBuffer().append(str).append("?timestamp=").toString()).append(System.currentTimeMillis()).toString()).openConnection();
            long lastModified = httpURLConnection.getLastModified();
            httpURLConnection.disconnect();
            File file = new File(str2);
            if (!file.exists()) {
                return;
            }
            file.setLastModified(lastModified);
        } catch (IOException e) {
            Tools.LogDialog("Network", new StringBuffer().append("").append(e).toString());
        }
    }

    public static long getFileLastModified(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(new StringBuffer().append(new StringBuffer().append(str).append("?timestamp=").toString()).append(System.currentTimeMillis()).toString()).openConnection();
            long lastModified = httpURLConnection.getLastModified();
            httpURLConnection.disconnect();
            return lastModified;
        } catch (IOException e) {
            Tools.LogDialog("Network", new StringBuffer().append("").append(e).toString());
            return 0;
        }
    }

    public static boolean isShowingProgressDialog() {
        ProgressDialog progressDialog2 = progressDialog;
        return progressDialog2 != null && progressDialog2.isShowing();
    }
}
