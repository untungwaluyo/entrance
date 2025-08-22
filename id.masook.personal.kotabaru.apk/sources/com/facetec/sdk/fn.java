package com.facetec.sdk;

import android.os.Process;

public final class fn {

    /* renamed from: a  reason: collision with root package name */
    public static int f11358a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11359b;

    public static int d() {
        int i6 = f11359b;
        int i9 = i6 % 7658014;
        f11359b = i6 + 1;
        if (i9 != 0) {
            return f11358a;
        }
        int myUid = Process.myUid();
        f11358a = myUid;
        return myUid;
    }

    public static <T> Class<T> e(Class<T> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Void.TYPE) {
            return Void.class;
        }
        return cls;
    }
}
