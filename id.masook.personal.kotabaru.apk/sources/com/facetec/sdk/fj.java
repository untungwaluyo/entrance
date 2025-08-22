package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.bu;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class fj {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    public static int f11336a;

    /* renamed from: b  reason: collision with root package name */
    private static int f11337b = 1;

    /* renamed from: d  reason: collision with root package name */
    public static int f11338d;

    /* renamed from: e  reason: collision with root package name */
    private static int f11339e = 0;

    static {
        init$0();
    }

    public static DateFormat a(int i6, int i9) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (i6 == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i6 == 1) {
            str = "MMMM d, yyyy";
        } else if (i6 == 2) {
            str = "MMM d, yyyy";
        } else if (i6 == 3) {
            str = "M/d/yy";
        } else {
            throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i6)));
        }
        sb.append(str);
        sb.append(" ");
        if (i9 == 0 || i9 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i9 == 2) {
            str2 = "h:mm:ss a";
        } else if (i9 == 3) {
            str2 = "h:mm a";
        } else {
            throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i9)));
        }
        sb.append(str2);
        return new SimpleDateFormat(sb.toString(), Locale.US);
    }

    public static void c(long j, long j5) {
        int i6 = f11337b;
        int i9 = (i6 & -28) | ((~i6) & 27);
        int i10 = (i6 & 27) << 1;
        f11339e = (((i9 | i10) << 1) - (i10 ^ i9)) % 128;
        byte[] bArr = $$a;
        byte b9 = (byte) (bArr[9] - 1);
        byte b10 = (byte) b9;
        Object[] objArr = new Object[1];
        f(b9, b10, (byte) b10, objArr);
        if (Class.forName((String) objArr[0]).getDeclaredField("b").getBoolean((Object) null)) {
            int i11 = f11339e;
            int i12 = (i11 & 87) + (i11 | 87);
            f11337b = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            return;
        }
        byte b11 = (byte) (bArr[9] - 1);
        byte b12 = (byte) b11;
        Object[] objArr2 = new Object[1];
        f(b11, b12, (byte) b12, objArr2);
        Class.forName((String) objArr2[0]).getDeclaredField("b").setBoolean((Object) null, true);
        int i13 = f11339e;
        f11337b = (((i13 | 75) << 1) - (i13 ^ 75)) % 128;
        try {
            Constructor<bu.AnonymousClass1> declaredConstructor = bu.AnonymousClass1.class.getDeclaredConstructor((Class[]) null);
            declaredConstructor.setAccessible(true);
            Object[] objArr3 = {declaredConstructor.newInstance((Object[]) null)};
            Method method = db.class.getMethod("d", new Class[]{Runnable.class});
            method.setAccessible(true);
            method.invoke((Object) null, objArr3);
            int i14 = f11337b;
            int i15 = (i14 & -112) | ((~i14) & 111);
            int i16 = (i14 & 111) << 1;
            int i17 = ((i15 | i16) << 1) - (i16 ^ i15);
            f11339e = i17 % 128;
            if (i17 % 2 != 0) {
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

    public static int d() {
        int i6 = f11338d;
        int i9 = i6 % 6174564;
        f11338d = i6 + 1;
        if (i9 != 0) {
            return f11336a;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f11336a = elapsedCpuTime;
        return elapsedCpuTime;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = $$a
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r8 = r8 * 4
            int r8 = 99 - r8
            int r7 = r7 * 4
            int r1 = 18 - r7
            byte[] r1 = new byte[r1]
            int r7 = 17 - r7
            r2 = 0
            if (r0 != 0) goto L_0x0019
            r4 = r8
            r3 = 0
            r8 = r6
            goto L_0x002e
        L_0x0019:
            r3 = 0
            r5 = r8
            r8 = r6
            r6 = r5
        L_0x001d:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L_0x002a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x002a:
            int r3 = r3 + 1
            byte r4 = r0[r8]
        L_0x002e:
            int r4 = -r4
            int r6 = r6 + r4
            int r8 = r8 + 1
            int r6 = r6 + 3
            goto L_0x001d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fj.f(byte, int, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{69, Framer.STDIN_FRAME_PREFIX, 121, 48, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 8;
    }
}
