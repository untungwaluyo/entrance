package com.facetec.sdk;

import java.io.Closeable;
import java.nio.charset.Charset;

public abstract class ok implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public static int f12269c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12270d;

    public static int c() {
        int i6 = f12269c;
        int i9 = i6 % 8524085;
        f12269c = i6 + 1;
        if (i9 != 0) {
            return f12270d;
        }
        int priority = Thread.currentThread().getPriority();
        f12270d = priority;
        return priority;
    }

    public abstract qy a();

    public abstract long b();

    public void close() {
        or.b((Closeable) a());
    }

    public abstract og d();

    public final String e() {
        Charset charset;
        qy a3 = a();
        try {
            og d9 = d();
            if (d9 != null) {
                charset = d9.d(or.f12339c);
            } else {
                charset = or.f12339c;
            }
            String c9 = a3.c(or.c(a3, charset));
            or.b((Closeable) a3);
            return c9;
        } catch (Throwable th) {
            or.b((Closeable) a3);
            throw th;
        }
    }
}
