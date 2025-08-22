package com.google.protobuf;

public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final I f14365a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final I f14366b;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.I, java.lang.Object] */
    static {
        I i6;
        try {
            i6 = (I) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            i6 = null;
        }
        f14366b = i6;
    }
}
