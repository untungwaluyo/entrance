package com.facetec.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import com.facetec.sdk.bu;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class od {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static int f12146a = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f12147c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static int f12148d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12149e;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f12150b;

    static {
        init$0();
    }

    public od(d dVar) {
        List<String> list = dVar.f12153d;
        this.f12150b = (String[]) list.toArray(new String[list.size()]);
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 17
            int r1 = 18 - r7
            int r5 = r5 * 2
            int r5 = r5 + 97
            int r6 = r6 * 17
            int r6 = 20 - r6
            byte[] r1 = new byte[r1]
            int r7 = 17 - r7
            r2 = -1
            if (r0 != 0) goto L_0x0018
            r5 = r6
            r3 = r7
            goto L_0x002f
        L_0x0018:
            int r2 = r2 + 1
            byte r3 = (byte) r5
            r1[r2] = r3
            int r6 = r6 + 1
            if (r2 != r7) goto L_0x002a
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L_0x002a:
            byte r3 = r0[r6]
            r4 = r6
            r6 = r5
            r5 = r4
        L_0x002f:
            int r3 = -r3
            int r6 = r6 + r3
            int r6 = r6 + 3
            r4 = r6
            r6 = r5
            r5 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.od.f(byte, short, byte, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{16, 68, -108, -88, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 36;
    }

    public final int a() {
        return this.f12150b.length / 2;
    }

    public final String b(String str) {
        String[] strArr = this.f12150b;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String c(int i6) {
        return this.f12150b[(i6 << 1) + 1];
    }

    public final String d(int i6) {
        return this.f12150b[i6 << 1];
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof od) || !Arrays.equals(((od) obj).f12150b, this.f12150b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12150b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int a3 = a();
        for (int i6 = 0; i6 < a3; i6++) {
            sb.append(d(i6));
            sb.append(": ");
            sb.append(c(i6));
            sb.append("\n");
        }
        return sb.toString();
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static int f12151a;

        /* renamed from: c  reason: collision with root package name */
        public static int f12152c;

        /* renamed from: d  reason: collision with root package name */
        final List<String> f12153d = new ArrayList(20);

        public final d a(String str, String str2) {
            od.a(str);
            od.b(str2, str);
            return b(str, str2);
        }

        public final d b(String str, String str2) {
            this.f12153d.add(str);
            this.f12153d.add(str2.trim());
            return this;
        }

        public final d c(String str, String str2) {
            od.a(str);
            od.b(str2, str);
            d(str);
            b(str, str2);
            return this;
        }

        public final d d(String str, String str2) {
            od.a(str);
            return b(str, str2);
        }

        public static int b() {
            int i6 = f12152c;
            int i9 = i6 % 7769716;
            f12152c = i6 + 1;
            if (i9 != 0) {
                return f12151a;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f12151a = uptimeMillis;
            return uptimeMillis;
        }

        public final d d(String str) {
            int i6 = 0;
            while (i6 < this.f12153d.size()) {
                if (str.equalsIgnoreCase(this.f12153d.get(i6))) {
                    this.f12153d.remove(i6);
                    this.f12153d.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            }
            return this;
        }

        public final od c() {
            return new od(this);
        }
    }

    public static void a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(or.b("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public final d d() {
        d dVar = new d();
        Collections.addAll(dVar.f12153d, this.f12150b);
        return dVar;
    }

    public static void d(long j, long j5) {
        f12146a = (f12147c + 85) % 128;
        Class<bu.a> cls = bu.a.class;
        Object obj = cls.getField("c").get((Object) null);
        int i6 = f12146a;
        int i9 = i6 & 71;
        int i10 = ((i6 ^ 71) | i9) << 1;
        int i11 = -((i6 | 71) & (~i9));
        int i12 = ((i10 ^ i11) + ((i11 & i10) << 1)) % 128;
        f12147c = i12;
        f12146a = ((i12 ^ 39) + ((i12 & 39) << 1)) % 128;
        try {
            Object[] objArr = new Object[2];
            objArr[1] = obj;
            objArr[0] = null;
            byte[] bArr = $$a;
            byte b9 = (byte) bArr[9];
            byte b10 = (byte) b9;
            Object[] objArr2 = new Object[1];
            f(b9, b10, (byte) (b10 - 1), objArr2);
            Class<?> cls2 = Class.forName((String) objArr2[0]);
            byte b11 = bArr[9];
            byte b12 = (byte) (b11 - 1);
            Object[] objArr3 = new Object[1];
            f(b12, (byte) b12, (byte) b11, objArr3);
            Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
            method.setAccessible(true);
            method.invoke((Object) null, objArr);
            int i13 = f12146a;
            int i14 = (i13 & 71) + (i13 | 71);
            f12147c = i14 % 128;
            if (i14 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void b(String str, String str2) {
        if (str != null) {
            int length = str.length();
            int i6 = 0;
            while (i6 < length) {
                char charAt = str.charAt(i6);
                if ((charAt > 31 || charAt == 9) && charAt < 127) {
                    i6++;
                } else {
                    throw new IllegalArgumentException(or.b("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str2, str));
                }
            }
            return;
        }
        StringBuilder sb = new StringBuilder("value for name ");
        sb.append(str2);
        sb.append(" == null");
        throw new NullPointerException(sb.toString());
    }

    public static int b() {
        int i6 = f12148d;
        int i9 = i6 % 5422034;
        f12148d = i6 + 1;
        if (i9 != 0) {
            return f12149e;
        }
        int h5 = h.h();
        f12149e = h5;
        return h5;
    }
}
