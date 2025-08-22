package com.google.protobuf;

/* renamed from: com.google.protobuf.e  reason: case insensitive filesystem */
public abstract class C0664e {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f14489a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f14490b;

    static {
        Class<?> cls;
        boolean z9;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14489a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        f14490b = z9;
    }

    public static boolean a() {
        if (f14489a == null || f14490b) {
            return false;
        }
        return true;
    }
}
