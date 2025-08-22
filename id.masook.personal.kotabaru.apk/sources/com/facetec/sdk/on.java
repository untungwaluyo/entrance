package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.bu;
import com.facetec.sdk.od;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class on {

    /* renamed from: g  reason: collision with root package name */
    public static int f12288g;

    /* renamed from: h  reason: collision with root package name */
    public static int f12289h;

    /* renamed from: a  reason: collision with root package name */
    final om f12290a;

    /* renamed from: b  reason: collision with root package name */
    final Map<Class<?>, Object> f12291b;

    /* renamed from: c  reason: collision with root package name */
    final String f12292c;

    /* renamed from: d  reason: collision with root package name */
    final od f12293d;

    /* renamed from: e  reason: collision with root package name */
    final oc f12294e;

    /* renamed from: f  reason: collision with root package name */
    private volatile nn f12295f;

    public static class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: f  reason: collision with root package name */
        private static int f12296f = 1;

        /* renamed from: g  reason: collision with root package name */
        public static int f12297g;

        /* renamed from: h  reason: collision with root package name */
        public static int f12298h;
        private static int j = 0;

        /* renamed from: a  reason: collision with root package name */
        public od.d f12299a;

        /* renamed from: b  reason: collision with root package name */
        Map<Class<?>, Object> f12300b;

        /* renamed from: c  reason: collision with root package name */
        om f12301c;

        /* renamed from: d  reason: collision with root package name */
        String f12302d;

        /* renamed from: e  reason: collision with root package name */
        oc f12303e;

        static {
            init$0();
        }

        public c() {
            this.f12300b = Collections.emptyMap();
            this.f12302d = "GET";
            this.f12299a = new od.d();
        }

        public static void c(long j5, long j9) {
            int i6 = f12296f + 47;
            j = i6 % 128;
            if (i6 % 2 == 0) {
                byte[] bArr = $$a;
                byte b9 = (byte) (bArr[9] - 1);
                byte b10 = (byte) b9;
                Object[] objArr = new Object[1];
                i(b9, b10, (byte) b10, objArr);
                if (Class.forName((String) objArr[0]).getDeclaredField("b").getBoolean((Object) null)) {
                    f12296f = (j + 77) % 128;
                    return;
                }
                byte b11 = (byte) (bArr[9] - 1);
                byte b12 = (byte) b11;
                Object[] objArr2 = new Object[1];
                i(b11, b12, (byte) b12, objArr2);
                Class.forName((String) objArr2[0]).getDeclaredField("b").setBoolean((Object) null, true);
                int i9 = f12296f;
                j = (((i9 & -18) | ((~i9) & 17)) + ((i9 & 17) << 1)) % 128;
                j = (((i9 & -20) | ((~i9) & 19)) + ((i9 & 19) << 1)) % 128;
                try {
                    Constructor<bu.AnonymousClass1> declaredConstructor = bu.AnonymousClass1.class.getDeclaredConstructor((Class[]) null);
                    declaredConstructor.setAccessible(true);
                    Object[] objArr3 = {declaredConstructor.newInstance((Object[]) null)};
                    Method method = db.class.getMethod("d", new Class[]{Runnable.class});
                    method.setAccessible(true);
                    method.invoke((Object) null, objArr3);
                    int i10 = f12296f;
                    int i11 = i10 ^ 69;
                    int i12 = -(-((i10 & 69) << 1));
                    int i13 = (i11 ^ i12) + ((i12 & i11) << 1);
                    j = i13 % 128;
                    if (i13 % 2 != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                byte b13 = (byte) ($$a[9] - 1);
                byte b14 = (byte) b13;
                Object[] objArr4 = new Object[1];
                i(b13, b14, (byte) b14, objArr4);
                Class.forName((String) objArr4[0]).getDeclaredField("b").getBoolean((Object) null);
                throw null;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:7:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void i(byte r4, short r5, byte r6, java.lang.Object[] r7) {
            /*
                byte[] r0 = $$a
                int r5 = r5 * 3
                int r5 = 99 - r5
                int r6 = r6 * 3
                int r1 = r6 + 18
                int r4 = r4 * 2
                int r4 = r4 + 4
                byte[] r1 = new byte[r1]
                int r6 = r6 + 17
                r2 = -1
                if (r0 != 0) goto L_0x0018
                r5 = r4
                r3 = r6
                goto L_0x002a
            L_0x0018:
                int r2 = r2 + 1
                byte r3 = (byte) r5
                r1[r2] = r3
                if (r2 != r6) goto L_0x0028
                java.lang.String r4 = new java.lang.String
                r5 = 0
                r4.<init>(r1, r5)
                r7[r5] = r4
                return
            L_0x0028:
                byte r3 = r0[r4]
            L_0x002a:
                int r4 = r4 + 1
                int r3 = -r3
                int r5 = r5 + r3
                int r5 = r5 + 3
                goto L_0x0018
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.on.c.i(byte, short, byte, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{21, 115, -37, 72, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
            $$b = 52;
        }

        public final c a(oc ocVar) {
            if (ocVar != null) {
                this.f12303e = ocVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public final c b(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    StringBuilder sb = new StringBuilder("http:");
                    sb.append(str.substring(3));
                    str = sb.toString();
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    StringBuilder sb2 = new StringBuilder("https:");
                    sb2.append(str.substring(4));
                    str = sb2.toString();
                }
                return a(oc.b(str));
            }
            throw new NullPointerException("url == null");
        }

        public final c d(String str) {
            this.f12299a.d(str);
            return this;
        }

        public final c e(om omVar) {
            return b("POST", omVar);
        }

        public static int e() {
            int i6 = f12297g;
            int i9 = i6 % 9285696;
            f12297g = i6 + 1;
            if (i9 != 0) {
                return f12298h;
            }
            int myUid = Process.myUid();
            f12298h = myUid;
            return myUid;
        }

        public final c a(String str, String str2) {
            this.f12299a.c(str, str2);
            return this;
        }

        public final on a() {
            if (this.f12303e != null) {
                return new on(this);
            }
            throw new IllegalStateException("url == null");
        }

        public c(on onVar) {
            Map<Class<?>, Object> map;
            this.f12300b = Collections.emptyMap();
            this.f12303e = onVar.f12294e;
            this.f12302d = onVar.f12292c;
            this.f12301c = onVar.f12290a;
            if (onVar.f12291b.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(onVar.f12291b);
            }
            this.f12300b = map;
            this.f12299a = onVar.f12293d.d();
        }

        public final c b(String str, String str2) {
            this.f12299a.a(str, str2);
            return this;
        }

        public final c b(String str, om omVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (omVar != null && !pn.e(str)) {
                StringBuilder sb = new StringBuilder("method ");
                sb.append(str);
                sb.append(" must not have a request body.");
                throw new IllegalArgumentException(sb.toString());
            } else if (omVar != null || !pn.d(str)) {
                this.f12302d = str;
                this.f12301c = omVar;
                return this;
            } else {
                StringBuilder sb2 = new StringBuilder("method ");
                sb2.append(str);
                sb2.append(" must have a request body.");
                throw new IllegalArgumentException(sb2.toString());
            }
        }
    }

    public on(c cVar) {
        this.f12294e = cVar.f12303e;
        this.f12292c = cVar.f12302d;
        this.f12293d = cVar.f12299a.c();
        this.f12290a = cVar.f12301c;
        this.f12291b = or.b(cVar.f12300b);
    }

    public static int f() {
        int i6 = f12289h;
        int i9 = i6 % 6049820;
        f12289h = i6 + 1;
        if (i9 != 0) {
            return f12288g;
        }
        int myTid = Process.myTid();
        f12288g = myTid;
        return myTid;
    }

    public final od a() {
        return this.f12293d;
    }

    public final om b() {
        return this.f12290a;
    }

    public final c c() {
        return new c(this);
    }

    public final String d() {
        return this.f12292c;
    }

    public final oc e() {
        return this.f12294e;
    }

    public final nn g() {
        nn nnVar = this.f12295f;
        if (nnVar != null) {
            return nnVar;
        }
        nn d9 = nn.d(this.f12293d);
        this.f12295f = d9;
        return d9;
    }

    public final boolean j() {
        return this.f12294e.b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f12292c);
        sb.append(", url=");
        sb.append(this.f12294e);
        sb.append(", tags=");
        sb.append(this.f12291b);
        sb.append('}');
        return sb.toString();
    }

    public final String e(String str) {
        return this.f12293d.b(str);
    }
}
