package com.android.support;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.util.Base64;
import androidx.multidex.MultiDexApplication;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
public class ApkKiller extends MultiDexApplication implements InvocationHandler {
    private static String c = "";
    private static Signature[] d;
    private Object a;
    private File b = null;

    @Override
    public void attachBaseContext(Context context) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode("AQAABYowggWGMIIDbqADAgECAhQyqrtXJgd9m5QfO9cdtEMvIb5/8TANBgkqhkiG9w0BAQsFADB0MQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEUMBIGA1UEChMLR29vZ2xlIEluYy4xEDAOBgNVBAsTB0FuZHJvaWQxEDAOBgNVBAMTB0FuZHJvaWQwHhcNMTkxMTA4MDUxNTQ3WhcNNDkxMTA4MDUxNTQ3WjB0MQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEUMBIGA1UEChMLR29vZ2xlIEluYy4xEDAOBgNVBAsTB0FuZHJvaWQxEDAOBgNVBAMTB0FuZHJvaWQwggIiMA0GCSqGSIb3DQEBAQUAA4ICDwAwggIKAoICAQCf9krbyyJcWqKhvClSV7Ak3P30zUFudg62RdU+NdMyMbETbzMVn/ZsMfL/XBg46V7cULI4IvjcwRSVqTVWDb8AqajDFU8aXqLLrn9DedtuExiJsD8lkZN0lMsHwLfjf/NJscW8jBxpN0CtIcWSHg25ZofxyKlRoMoLbHtzDOnH6htUzPgnW6GWknOccQasuKQs3j+CT8bXDIvREKPKuRDDS03hfkddmdp9tBX6rBrbNNw2FOz5/NKAnsw+sm4lKg73XL/Alo7/PdPMVDc1VKd496JMmzggDzukTHfJGzH5WMPQa1JNZ1dTpVytjx0mD5SP0nqzBg/IVLAeEgP3gJror3zAACaFvUYKbqgEQ7YVOq8mOmezYDobiyhsiLCCySejiARPE7accbfjfFg4sr9EKIKnY0dJbVuhliEN1oWYSPXCj82aqcu5vD5S0vexMmOsSKsxuUWXWitNKmlQU+plOd8qoX/KBpktchEZvnQxExvQBwzyCKLGageE6WFuqwSB61mdMPVH10TA7C9gL2Y2IPZBqW15I4m4quPi0YwYfK1NKdrf663ARlLY0WBJ8xtkQBt27btwru/pjVYzCJlcFqnNOGwUNfDom0ba4k5JX6d/BFpVOQHrkrKAwPrUyCko+GrBoXxxeCj3sgDMnUbHVGvlytvBdTzDtDiJnlFViQIDAQABoxAwDjAMBgNVHRMEBTADAQH/MA0GCSqGSIb3DQEBCwUAA4ICAQBhPCT3s3RU7bPlDnO3RzZViv4Uw0vTKiPesdbxonbf6ABcnK1C6JjiOZtGSuCSqdosnxhGmXwN4h74Eaeg2AqV0AU9l7jVZwmwJ3IwsdDL9MaUupSJxYjheGghqaf7HXPIMgAwkfOEhuRI0Oqj71aNOKZSPDl87a0vDZ8Qn3Du2TvsL9t/UWz8s5n3rtttwb+rqh8wWTinWzRxgWxr6dXjKaGn/OuZvDCrJp1t1LD+2/A/mpoWqS4Rl82vKMe4ePpxF3mgHD7CbiBK5eWSAgZEWDNXEvKgqh7nntWQR67/RUqCAffTHf3/zLBN53n1X1bT24JpI4dAxyJoHsrUV2pm/xLxGWBMyBuptXTE2v92fa1CHvVsDVFkYJ8lh6VUr0F4J5q5oU6K8m1vBBOW5E5k5Xu4L8EkJEmDg+KGuG8E3vm/eKULUb8wdewivrr0ty0BWlJTfTplJpfajqoT76OXDmyXwQKx0t3pmIUBtlfgkztLdpceJ8ZuInVdWfm+mwNe//zwKu8XhkpDPWkJuCraRrkYTlnTpahVg10dUya1dwPVtJZam7Rdj6jXnkazZvyxSISSiHpV/o1mLcHWp7gL/nqNjZ2nsXRNWYOTrFodSMrjwXL2Aw61SOK5JeB5xX+a9JTik6aWJ2IoEIqXYfjsJLW5AunQUF2OTItcMBoWvg==", 0)));
            int read = dataInputStream.read() & 255;
            byte[][] bArr = new byte[read];
            for (int i = 0; i < read; i++) {
                byte[] bArr2 = new byte[dataInputStream.readInt()];
                bArr[i] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            if (d == null) {
                d = new Signature[read];
                int i2 = 0;
                while (true) {
                    Signature[] signatureArr = d;
                    if (i2 >= signatureArr.length) {
                        break;
                    }
                    signatureArr[i2] = new Signature(bArr[i2]);
                    i2++;
                }
            }
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object obj = null;
            Object invoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("sPackageManager");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(invoke);
            Class<?> cls2 = Class.forName("android.content.pm.IPackageManager");
            this.a = obj2;
            c = context.getPackageName();
            Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, this);
            declaredField.set(invoke, newProxyInstance);
            PackageManager packageManager = context.getPackageManager();
            Field declaredField2 = packageManager.getClass().getDeclaredField("mPM");
            declaredField2.setAccessible(true);
            declaredField2.set(packageManager, newProxyInstance);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            String name = new File(context.getApplicationInfo().sourceDir).getName();
            Class<?> cls3 = context.getClass();
            Class<?>[] clsArr = new Class[1];
            try {
                clsArr[0] = Class.forName("java.lang.String");
                File file = (File) cls3.getMethod("getFileStreamPath", clsArr).invoke(context, name);
                this.b = file;
                if (!file.exists()) {
                    Class[] clsArr2 = null;
                    Object[] objArr = null;
                    AssetManager assetManager = (AssetManager) context.getClass().getMethod("getAssets", null).invoke(context, null);
                    Class<?> cls4 = assetManager.getClass();
                    Class<?>[] clsArr3 = new Class[1];
                    try {
                        clsArr3[0] = Class.forName("java.lang.String");
                        InputStream inputStream = (InputStream) cls4.getMethod("open", clsArr3).invoke(assetManager, "sjhks");
                        FileOutputStream fileOutputStream = new FileOutputStream(this.b);
                        byte[] bArr3 = new byte[1024];
                        for (int i3 = 0; i3 != -1; i3 = inputStream.read(bArr3)) {
                            fileOutputStream.write(bArr3, 0, i3);
                            fileOutputStream.flush();
                        }
                        inputStream.close();
                        fileOutputStream.close();
                    } catch (ClassNotFoundException e) {
                        throw new NoClassDefFoundError(e.getMessage());
                    }
                }
                File file2 = this.b;
                if (file2 != null && file2.exists()) {
                    String path = this.b.getPath();
                    Field declaredField3 = ClassLoader.getSystemClassLoader().loadClass("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
                    declaredField3.setAccessible(true);
                    Object obj3 = null;
                    Object obj4 = declaredField3.get(null);
                    Field declaredField4 = obj4.getClass().getDeclaredField("mPackages");
                    declaredField4.setAccessible(true);
                    Object obj5 = ((WeakReference) ((Map) declaredField4.get(obj4)).get(context.getPackageName())).get();
                    Field declaredField5 = obj5.getClass().getDeclaredField("mAppDir");
                    declaredField5.setAccessible(true);
                    declaredField5.set(obj5, path);
                    Field declaredField6 = obj5.getClass().getDeclaredField("mApplicationInfo");
                    declaredField6.setAccessible(true);
                    ApplicationInfo applicationInfo = (ApplicationInfo) declaredField6.get(obj5);
                    applicationInfo.publicSourceDir = path;
                    applicationInfo.sourceDir = path;
                }
            } catch (ClassNotFoundException e2) {
                throw new NoClassDefFoundError(e2.getMessage());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.attachBaseContext(context);
    }

    @Override
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method != null && "getPackageInfo".equals(method.getName()) && c.equals(objArr[0])) {
            PackageInfo packageInfo = (PackageInfo) method.invoke(this.a, objArr);
            Signature[] signatureArr = d;
            Signature[] signatureArr2 = new Signature[signatureArr.length];
            packageInfo.signatures = signatureArr2;
            System.arraycopy(signatureArr, 0, signatureArr2, 0, signatureArr.length);
            return packageInfo;
        } else if (method != null && "getApplicationInfo".equals(method.getName()) && c.equals(objArr[0])) {
            ApplicationInfo applicationInfo = (ApplicationInfo) method.invoke(this.a, objArr);
            applicationInfo.sourceDir = this.b.getPath();
            applicationInfo.publicSourceDir = this.b.getPath();
            return applicationInfo;
        } else {
            byte b = (byte) 103;
            byte b2 = (byte) 101;
            byte b3 = (byte) 116;
            byte b4 = (byte) 97;
            byte b5 = (byte) 108;
            return new String(new byte[]{b, b2, b3, (byte) 73, (byte) 110, (byte) 115, b3, b4, b5, b5, b2, (byte) 114, (byte) 80, b4, (byte) 99, (byte) 107, b4, b, b2, (byte) 78, b4, (byte) 109, b2}).equals(method.getName()) ? "com.android.vending" : method.invoke(this.a, objArr);
        }
    }
}
