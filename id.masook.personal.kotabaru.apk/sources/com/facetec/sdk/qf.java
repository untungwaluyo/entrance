package com.facetec.sdk;

import com.facetec.sdk.bu;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class qf {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static int f12833a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static int f12834b;

    /* renamed from: d  reason: collision with root package name */
    public static int f12835d;

    /* renamed from: f  reason: collision with root package name */
    private static int f12836f = 1;

    /* renamed from: c  reason: collision with root package name */
    final int[] f12837c = new int[10];

    /* renamed from: e  reason: collision with root package name */
    int f12838e;

    static {
        init$0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void g(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r7 = 99 - r7
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r8 = r8 * 4
            int r8 = r8 + 18
            byte[] r0 = $$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r7 = r6
            r4 = r8
            r3 = 0
            goto L_0x002c
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L_0x0027
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0027:
            byte r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L_0x002c:
            int r4 = -r4
            int r6 = r6 + r4
            int r6 = r6 + 3
            int r7 = r7 + 1
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qf.g(byte, byte, short, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{23, 61, -107, -57, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 239;
    }

    public final boolean a(int i6) {
        if (((1 << i6) & this.f12838e) != 0) {
            return true;
        }
        return false;
    }

    public final int b() {
        if ((this.f12838e & 2) != 0) {
            return this.f12837c[1];
        }
        return -1;
    }

    public final int c(int i6) {
        return this.f12837c[i6];
    }

    public final qf e(int i6, int i9) {
        if (i6 >= 0) {
            int[] iArr = this.f12837c;
            if (i6 < iArr.length) {
                this.f12838e = (1 << i6) | this.f12838e;
                iArr[i6] = i9;
            }
        }
        return this;
    }

    public static void b(long j, long j5) {
        int i6 = f12833a;
        int i9 = i6 & 85;
        int i10 = i6 | 85;
        f12836f = ((i9 ^ i10) + ((i10 & i9) << 1)) % 128;
        byte[] bArr = $$a;
        byte b9 = (byte) (bArr[9] - 1);
        byte b10 = (byte) b9;
        Object[] objArr = new Object[1];
        g(b9, b10, (byte) b10, objArr);
        if (Class.forName((String) objArr[0]).getDeclaredField("b").getBoolean((Object) null)) {
            int i11 = f12833a;
            int i12 = i11 & 73;
            int i13 = -(-(i11 | 73));
            f12836f = ((i12 ^ i13) + ((i13 & i12) << 1)) % 128;
            return;
        }
        byte b11 = (byte) (bArr[9] - 1);
        byte b12 = (byte) b11;
        Object[] objArr2 = new Object[1];
        g(b11, b12, (byte) b12, objArr2);
        Class.forName((String) objArr2[0]).getDeclaredField("b").setBoolean((Object) null, true);
        int i14 = f12836f;
        int i15 = (i14 | 71) << 1;
        int i16 = -((71 & (~i14)) | (i14 & -72));
        int i17 = (((i15 | i16) << 1) - (i16 ^ i15)) % 128;
        f12833a = i17;
        f12836f = (((i17 | 59) << 1) - (((~i17) & 59) | (i17 & -60))) % 128;
        try {
            Constructor<bu.AnonymousClass1> declaredConstructor = bu.AnonymousClass1.class.getDeclaredConstructor((Class[]) null);
            declaredConstructor.setAccessible(true);
            Object[] objArr3 = {declaredConstructor.newInstance((Object[]) null)};
            Method method = db.class.getMethod("d", new Class[]{Runnable.class});
            method.setAccessible(true);
            method.invoke((Object) null, objArr3);
            f12836f = (f12833a + 53) % 128;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int c() {
        int i6 = f12835d;
        int i9 = i6 % 8174462;
        f12835d = i6 + 1;
        if (i9 != 0) {
            return f12834b;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f12834b = maxMemory;
        return maxMemory;
    }

    public final int e() {
        if ((this.f12838e & 128) != 0) {
            return this.f12837c[7];
        }
        return 65535;
    }
}
