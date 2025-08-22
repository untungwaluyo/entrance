package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

public final class H {

    /* renamed from: b  reason: collision with root package name */
    public static volatile H f14361b;

    /* renamed from: c  reason: collision with root package name */
    public static final H f14362c = new H();

    /* renamed from: a  reason: collision with root package name */
    public final Map f14363a = Collections.emptyMap();

    public static H b() {
        H h5 = f14361b;
        if (h5 == null) {
            synchronized (H.class) {
                try {
                    h5 = f14361b;
                    if (h5 == null) {
                        Class cls = F.f14358a;
                        H h9 = null;
                        if (cls != null) {
                            try {
                                h9 = (H) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                            } catch (Exception unused) {
                            }
                        }
                        if (h9 == null) {
                            h9 = f14362c;
                        }
                        f14361b = h9;
                        h5 = h9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h5;
    }

    public final Z a(int i6, G0 g0) {
        return (Z) this.f14363a.get(new G(i6, g0));
    }
}
