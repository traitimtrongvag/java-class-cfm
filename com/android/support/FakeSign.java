package com.android.support;

import android.os.Parcel;
import java.security.Signature;
public class FakeSign {
    public static String a = "";
    public static boolean b;

    static native long Hash_1();

    static native long Hash_2();

    public static void s(Parcel parcel) {
        int readInt = parcel.readInt();
        String readString = parcel.readString();
        int dataPosition = parcel.dataPosition();
        if (readInt == 1) {
            parcel.setDataPosition(dataPosition);
            parcel.writeInt(0);
            if (readString != null) {
                long currentTimeMillis = System.currentTimeMillis();
                String[] split = readString.split("\\|");
                split[0] = "0";
                StringBuilder sb = new StringBuilder();
                long Hash_1 = Hash_1() + currentTimeMillis;
                sb.append(Hash_1);
                sb.append(":GR=10&VT=");
                sb.append(Hash_1 + 1);
                sb.append("&GT=");
                sb.append(currentTimeMillis + Hash_2());
                split[5] = sb.toString();
                StringBuilder sb2 = sb;
                readString = "";
                for (int i = 0; i < split.length; i++) {
                    if (i < split.length - 1) {
                        sb2.append(readString);
                        sb2.append(split[i]);
                        sb2.append("|");
                        readString = sb2.toString();
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(readString);
                        sb2.append(split[i]);
                        readString = sb2.toString();
                    }
                }
            }
            a = readString;
            parcel.writeString(readString);
            parcel.setDataPosition(dataPosition);
            return;
        }
        parcel.setDataPosition(dataPosition);
    }

    public static void enforceInterface(Parcel parcel, String str) {
        if (str.equals("com.android.vending.licensing.ILicenseResultListener")) {
            try {
                Class<?> cls = parcel.getClass();
                String str2 = "enforceInterface";
                Class<?>[] clsArr = new Class[1];
                try {
                    clsArr[0] = Class.forName("java.lang.String");
                    cls.getMethod(str2, clsArr).invoke(parcel, new Integer(0));
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            s(parcel);
            return;
        }
        try {
            Class<?> cls2 = parcel.getClass();
            String str3 = "enforceInterface";
            Class<?>[] clsArr2 = new Class[1];
            try {
                clsArr2[0] = Class.forName("java.lang.String");
                cls2.getMethod(str3, clsArr2).invoke(parcel, new Integer(0));
            } catch (ClassNotFoundException e2) {
                throw new NoClassDefFoundError(e2.getMessage());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void update(Signature signature, byte[] bArr) throws Throwable {
        if (a.equals("") || !new String(bArr).equals(a)) {
            b = false;
        } else {
            b = true;
        }
        Class cls = signature.getClass();
        String str = "update";
        Class<?>[] clsArr = new Class[1];
        try {
            clsArr[0] = Class.forName("[B");
            cls.getMethod(str, clsArr).invoke(signature, bArr);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static boolean verify(Signature signature, byte[] bArr) throws Throwable {
        if (b) {
            return true;
        }
        Class cls = signature.getClass();
        String str = "verify";
        Class<?>[] clsArr = new Class[1];
        try {
            clsArr[0] = Class.forName("[B");
            return ((Boolean) cls.getMethod(str, clsArr).invoke(signature, bArr)).booleanValue();
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }
}
