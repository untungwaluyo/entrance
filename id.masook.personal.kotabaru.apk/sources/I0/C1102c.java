package i0;

import androidx.datastore.preferences.protobuf.C0294s;
import androidx.datastore.preferences.protobuf.C0296u;
import androidx.datastore.preferences.protobuf.G;
import androidx.datastore.preferences.protobuf.P;
import androidx.datastore.preferences.protobuf.T;
import java.util.Collections;
import java.util.Map;
import z.e;

/* renamed from: i0.c  reason: case insensitive filesystem */
public final class C1102c extends C0296u {
    private static final C1102c DEFAULT_INSTANCE;
    private static volatile P PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private G preferences_ = G.f7356b;

    static {
        C1102c cVar = new C1102c();
        DEFAULT_INSTANCE = cVar;
        C0296u.l(C1102c.class, cVar);
    }

    public static G n(C1102c cVar) {
        G g5 = cVar.preferences_;
        if (!g5.f7357a) {
            cVar.preferences_ = g5.b();
        }
        return cVar.preferences_;
    }

    public static C1100a p() {
        return (C1100a) ((C0294s) DEFAULT_INSTANCE.e(5));
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.io.IOException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i0.C1102c q(java.io.InputStream r4) {
        /*
            i0.c r0 = DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.i r1 = new androidx.datastore.preferences.protobuf.i
            r1.<init>(r4)
            androidx.datastore.preferences.protobuf.m r4 = androidx.datastore.preferences.protobuf.C0289m.a()
            androidx.datastore.preferences.protobuf.u r0 = r0.k()
            androidx.datastore.preferences.protobuf.Q r2 = androidx.datastore.preferences.protobuf.Q.f7380c     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            r2.getClass()     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            java.lang.Class r3 = r0.getClass()     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            androidx.datastore.preferences.protobuf.U r2 = r2.a(r3)     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            H0.w r3 = r1.f7454b     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            if (r3 == 0) goto L_0x0021
            goto L_0x0026
        L_0x0021:
            H0.w r3 = new H0.w     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            r3.<init>((androidx.datastore.preferences.protobuf.C0286j) r1)     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
        L_0x0026:
            r2.f(r0, r3, r4)     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            r2.b(r0)     // Catch:{ y -> 0x004b, a0 -> 0x0049, IOException -> 0x0047, RuntimeException -> 0x0045 }
            r4 = 1
            boolean r4 = androidx.datastore.preferences.protobuf.C0296u.h(r0, r4)
            if (r4 == 0) goto L_0x0036
            i0.c r0 = (i0.C1102c) r0
            return r0
        L_0x0036:
            androidx.datastore.preferences.protobuf.a0 r4 = new androidx.datastore.preferences.protobuf.a0
            r4.<init>()
            androidx.datastore.preferences.protobuf.y r0 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
        L_0x0045:
            r4 = move-exception
            goto L_0x004d
        L_0x0047:
            r4 = move-exception
            goto L_0x005d
        L_0x0049:
            r4 = move-exception
            goto L_0x0076
        L_0x004b:
            r4 = move-exception
            goto L_0x0080
        L_0x004d:
            java.lang.Throwable r0 = r4.getCause()
            boolean r0 = r0 instanceof androidx.datastore.preferences.protobuf.C0300y
            if (r0 == 0) goto L_0x005c
            java.lang.Throwable r4 = r4.getCause()
            androidx.datastore.preferences.protobuf.y r4 = (androidx.datastore.preferences.protobuf.C0300y) r4
            throw r4
        L_0x005c:
            throw r4
        L_0x005d:
            java.lang.Throwable r0 = r4.getCause()
            boolean r0 = r0 instanceof androidx.datastore.preferences.protobuf.C0300y
            if (r0 == 0) goto L_0x006c
            java.lang.Throwable r4 = r4.getCause()
            androidx.datastore.preferences.protobuf.y r4 = (androidx.datastore.preferences.protobuf.C0300y) r4
            throw r4
        L_0x006c:
            androidx.datastore.preferences.protobuf.y r0 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            throw r0
        L_0x0076:
            androidx.datastore.preferences.protobuf.y r0 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
        L_0x0080:
            boolean r0 = r4.f7497a
            if (r0 == 0) goto L_0x008e
            androidx.datastore.preferences.protobuf.y r0 = new androidx.datastore.preferences.protobuf.y
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            r4 = r0
        L_0x008e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.C1102c.q(java.io.InputStream):i0.c");
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [androidx.datastore.preferences.protobuf.P, java.lang.Object] */
    public final Object e(int i6) {
        P p5;
        switch (e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new T(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", C1101b.f17412a});
            case 3:
                return new C1102c();
            case 4:
                return new C0294s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                P p7 = PARSER;
                P p9 = p7;
                if (p7 == null) {
                    synchronized (C1102c.class) {
                        try {
                            P p10 = PARSER;
                            p5 = p10;
                            if (p10 == null) {
                                ? obj = new Object();
                                PARSER = obj;
                                p5 = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    p9 = p5;
                }
                return p9;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map o() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
