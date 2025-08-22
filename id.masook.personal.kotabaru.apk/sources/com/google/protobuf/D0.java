package com.google.protobuf;

public abstract class D0 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0 f14348a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0 f14349b = new Object();

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, com.google.protobuf.C0] */
    static {
        C0 c02;
        try {
            c02 = (C0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c02 = null;
        }
        f14348a = c02;
    }
}
