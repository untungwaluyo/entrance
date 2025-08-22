package io.sentry;

import Y1.e;
import io.sentry.vendor.gson.stream.a;
import io.sentry.vendor.gson.stream.b;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.sentry.x0  reason: case insensitive filesystem */
public final class C1266x0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19533a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f19534b;

    public C1266x0(Reader reader) {
        this.f19534b = new a(reader);
    }

    public final b A0() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).x0();
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
                if (arrayDeque.isEmpty()) {
                    return b.END_DOCUMENT;
                }
                Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
                if (entry == null) {
                    return b.END_DOCUMENT;
                }
                if (entry.getKey() != null) {
                    return b.NAME;
                }
                Object value = entry.getValue();
                if (value instanceof Map) {
                    return b.BEGIN_OBJECT;
                }
                if (value instanceof List) {
                    return b.BEGIN_ARRAY;
                }
                if (value instanceof String) {
                    return b.STRING;
                }
                if (value instanceof Number) {
                    return b.NUMBER;
                }
                if (value instanceof Boolean) {
                    return b.BOOLEAN;
                }
                if (value instanceof b) {
                    return (b) value;
                }
                return b.END_DOCUMENT;
        }
    }

    public final void B0(boolean z9) {
        switch (this.f19533a) {
            case 0:
                ((a) this.f19534b).f19495b = z9;
                return;
            default:
                return;
        }
    }

    public void b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
        Map.Entry entry = (Map.Entry) arrayDeque.removeLast();
        if (entry != null) {
            Object value = entry.getValue();
            if (value instanceof List) {
                arrayDeque.addLast(new AbstractMap.SimpleEntry((Object) null, b.END_ARRAY));
                List list = (List) value;
                for (int size = list.size() - 1; size >= 0; size--) {
                    arrayDeque.addLast(new AbstractMap.SimpleEntry((Object) null, list.get(size)));
                }
                return;
            }
            throw new IOException("Current token is not an object");
        }
        throw new IOException("No more entries");
    }

    public final void close() {
        switch (this.f19533a) {
            case 0:
                ((a) this.f19534b).close();
                return;
            default:
                ((ArrayDeque) this.f19534b).clear();
                return;
        }
    }

    public final void e() {
        switch (this.f19533a) {
            case 0:
                ((a) this.f19534b).e();
                return;
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
                Map.Entry entry = (Map.Entry) arrayDeque.removeLast();
                if (entry != null) {
                    Object value = entry.getValue();
                    if (value instanceof Map) {
                        arrayDeque.addLast(new AbstractMap.SimpleEntry((Object) null, b.END_OBJECT));
                        for (Map.Entry addLast : ((Map) value).entrySet()) {
                            arrayDeque.addLast(addLast);
                        }
                        return;
                    }
                    throw new IOException("Current token is not an object");
                }
                throw new IOException("No more entries");
        }
    }

    public final void n() {
        switch (this.f19533a) {
            case 0:
                ((a) this.f19534b).t();
                return;
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
                if (arrayDeque.size() > 1) {
                    arrayDeque.removeLast();
                    return;
                }
                return;
        }
    }

    public final Integer n0() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return Integer.valueOf(aVar.p0());
                }
                aVar.t0();
                return null;
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return Integer.valueOf(((Number) z0).intValue());
                }
                return null;
        }
    }

    public final Boolean p() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return Boolean.valueOf(aVar.y());
                }
                aVar.t0();
                return null;
            default:
                return (Boolean) z0();
        }
    }

    public final ArrayList p0(ILogger iLogger, C1233o0 o0Var) {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() == b.NULL) {
                    aVar.t0();
                    return null;
                }
                aVar.b();
                ArrayList arrayList = new ArrayList();
                int i6 = aVar.f19501h;
                if (i6 == 0) {
                    i6 = aVar.p();
                }
                if (i6 == 2 || i6 == 4) {
                    aVar.r();
                    return arrayList;
                }
                do {
                    try {
                        arrayList.add(o0Var.a(this, iLogger));
                    } catch (Exception e9) {
                        iLogger.q(S1.WARNING, "Failed to deserialize object in list.", e9);
                    }
                } while (aVar.x0() == b.BEGIN_OBJECT);
                aVar.r();
                return arrayList;
            default:
                if (A0() != b.NULL) {
                    try {
                        b();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
                        if (!arrayDeque.isEmpty()) {
                            do {
                                try {
                                    arrayList2.add(o0Var.a(this, iLogger));
                                } catch (Exception e10) {
                                    iLogger.q(S1.WARNING, "Failed to deserialize object in list.", e10);
                                }
                            } while (A0() == b.BEGIN_OBJECT);
                        }
                        if (arrayDeque.size() > 1) {
                            arrayDeque.removeLast();
                        }
                        return arrayList2;
                    } catch (Exception e11) {
                        throw new IOException(e11);
                    }
                } else if (z0() == null) {
                    return null;
                } else {
                    throw new IOException("Expected null but was " + A0());
                }
        }
    }

    public final long q0() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).q0();
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return ((Number) z0).longValue();
                }
                throw new IOException("Expected long");
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0045, code lost:
        r5.q(io.sentry.S1.ERROR, "Error when deserializing millis timestamp format.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return k4.u0.i(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return k4.u0.i(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        r5.q(io.sentry.S1.ERROR, "Error when deserializing millis timestamp format.", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0014 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Date r(io.sentry.ILogger r5) {
        /*
            r4 = this;
            int r0 = r4.f19533a
            switch(r0) {
                case 0: goto L_0x0022;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r4.z0()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            if (r0 != 0) goto L_0x000f
            goto L_0x0021
        L_0x000f:
            java.util.Date r1 = k4.u0.h(r0)     // Catch:{ Exception -> 0x0014 }
            goto L_0x0021
        L_0x0014:
            java.util.Date r1 = k4.u0.i(r0)     // Catch:{ Exception -> 0x0019 }
            goto L_0x0021
        L_0x0019:
            r0 = move-exception
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            java.lang.String r3 = "Error when deserializing millis timestamp format."
            r5.q(r2, r3, r0)
        L_0x0021:
            return r1
        L_0x0022:
            java.lang.Object r0 = r4.f19534b
            io.sentry.vendor.gson.stream.a r0 = (io.sentry.vendor.gson.stream.a) r0
            io.sentry.vendor.gson.stream.b r1 = r0.x0()
            io.sentry.vendor.gson.stream.b r2 = io.sentry.vendor.gson.stream.b.NULL
            r3 = 0
            if (r1 != r2) goto L_0x0033
            r0.t0()
            goto L_0x004c
        L_0x0033:
            java.lang.String r0 = r0.v0()
            if (r0 != 0) goto L_0x003a
            goto L_0x004c
        L_0x003a:
            java.util.Date r3 = k4.u0.h(r0)     // Catch:{ Exception -> 0x003f }
            goto L_0x004c
        L_0x003f:
            java.util.Date r3 = k4.u0.i(r0)     // Catch:{ Exception -> 0x0044 }
            goto L_0x004c
        L_0x0044:
            r0 = move-exception
            io.sentry.S1 r1 = io.sentry.S1.ERROR
            java.lang.String r2 = "Error when deserializing millis timestamp format."
            r5.q(r1, r2, r0)
        L_0x004c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1266x0.r(io.sentry.ILogger):java.util.Date");
    }

    public final Long r0() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return Long.valueOf(aVar.q0());
                }
                aVar.t0();
                return null;
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return Long.valueOf(((Number) z0).longValue());
                }
                return null;
        }
    }

    public final HashMap s0(ILogger iLogger, C1233o0 o0Var) {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() == b.NULL) {
                    aVar.t0();
                    return null;
                }
                aVar.e();
                HashMap hashMap = new HashMap();
                int i6 = aVar.f19501h;
                if (i6 == 0) {
                    i6 = aVar.p();
                }
                if (!(i6 == 2 || i6 == 4)) {
                    while (true) {
                        try {
                            hashMap.put(aVar.r0(), o0Var.a(this, iLogger));
                        } catch (Exception e9) {
                            iLogger.q(S1.WARNING, "Failed to deserialize object in map.", e9);
                        }
                        if (aVar.x0() == b.BEGIN_OBJECT || aVar.x0() == b.NAME) {
                        }
                    }
                }
                aVar.t();
                return hashMap;
            default:
                if (A0() != b.NULL) {
                    try {
                        e();
                        HashMap hashMap2 = new HashMap();
                        if (!((ArrayDeque) this.f19534b).isEmpty()) {
                            while (true) {
                                try {
                                    hashMap2.put(t0(), o0Var.a(this, iLogger));
                                } catch (Exception e10) {
                                    iLogger.q(S1.WARNING, "Failed to deserialize object in map.", e10);
                                }
                                if (A0() == b.BEGIN_OBJECT || A0() == b.NAME) {
                                }
                            }
                        }
                        n();
                        return hashMap2;
                    } catch (Exception e11) {
                        throw new IOException(e11);
                    }
                } else if (z0() == null) {
                    return null;
                } else {
                    throw new IOException("Expected null but was " + A0());
                }
        }
    }

    public final double t() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).n0();
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return ((Number) z0).doubleValue();
                }
                throw new IOException("Expected double");
        }
    }

    public final String t0() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).r0();
            default:
                Map.Entry entry = (Map.Entry) ((ArrayDeque) this.f19534b).peekLast();
                if (entry != null && entry.getKey() != null) {
                    return (String) entry.getKey();
                }
                throw new IOException("Expected a name but was " + A0());
        }
    }

    public final Double u() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return Double.valueOf(aVar.n0());
                }
                aVar.t0();
                return null;
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return Double.valueOf(((Number) z0).doubleValue());
                }
                return null;
        }
    }

    public final Object u0() {
        switch (this.f19533a) {
            case 0:
                e eVar = new e(1);
                eVar.k(this);
                C1251s0 h5 = eVar.h();
                if (h5 != null) {
                    return h5.getValue();
                }
                return null;
            default:
                return z0();
        }
    }

    public final Object v0(ILogger iLogger, C1233o0 o0Var) {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return o0Var.a(this, iLogger);
                }
                aVar.t0();
                return null;
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
                Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
                if (entry == null) {
                    return null;
                }
                Object value = entry.getValue();
                if (iLogger != null) {
                    return o0Var.a(this, iLogger);
                }
                arrayDeque.removeLast();
                return value;
        }
    }

    public final float w() {
        switch (this.f19533a) {
            case 0:
                return (float) ((a) this.f19534b).n0();
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return ((Number) z0).floatValue();
                }
                throw new IOException("Expected float");
        }
    }

    public final String w0() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).v0();
            default:
                String str = (String) z0();
                if (str != null) {
                    return str;
                }
                throw new IOException("Expected string");
        }
    }

    public final Float x() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return Float.valueOf(w());
                }
                aVar.t0();
                return null;
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return Float.valueOf(((Number) z0).floatValue());
                }
                return null;
        }
    }

    public final String x0() {
        switch (this.f19533a) {
            case 0:
                a aVar = (a) this.f19534b;
                if (aVar.x0() != b.NULL) {
                    return aVar.v0();
                }
                aVar.t0();
                return null;
            default:
                return (String) z0();
        }
    }

    public final int y() {
        switch (this.f19533a) {
            case 0:
                return ((a) this.f19534b).p0();
            default:
                Object z0 = z0();
                if (z0 instanceof Number) {
                    return ((Number) z0).intValue();
                }
                throw new IOException("Expected int");
        }
    }

    public final void y0(ILogger iLogger, AbstractMap abstractMap, String str) {
        switch (this.f19533a) {
            case 0:
                try {
                    abstractMap.put(str, u0());
                    return;
                } catch (Exception e9) {
                    iLogger.m(S1.ERROR, e9, "Error deserializing unknown key: %s", str);
                    return;
                }
            default:
                try {
                    abstractMap.put(str, z0());
                    return;
                } catch (Exception e10) {
                    iLogger.m(S1.ERROR, e10, "Error deserializing unknown key: %s", str);
                    return;
                }
        }
    }

    public Object z0() {
        try {
            ArrayDeque arrayDeque = (ArrayDeque) this.f19534b;
            Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
            if (entry == null) {
                return null;
            }
            Object value = entry.getValue();
            arrayDeque.removeLast();
            return value;
        } catch (Exception e9) {
            throw new IOException(e9);
        }
    }

    public C1266x0(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f19534b = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry((Object) null, map));
    }

    private final void D0() {
    }

    private final void C0(boolean z9) {
    }
}
