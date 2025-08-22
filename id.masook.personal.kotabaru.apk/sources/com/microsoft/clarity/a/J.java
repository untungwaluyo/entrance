package com.microsoft.clarity.a;

public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final long f14644a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f14645b;

    /* renamed from: c  reason: collision with root package name */
    public static final long f14646c;

    /* renamed from: d  reason: collision with root package name */
    public static final long f14647d;

    static {
        double d9 = (double) 1000.0f;
        if (!Double.isNaN(d9)) {
            long round = Math.round(d9);
            f14644a = round;
            f14645b = round;
            f14646c = ((long) 10) * round;
            f14647d = ((long) 45) * round;
            return;
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }
}
