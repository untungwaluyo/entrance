package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

public class rn {
    private static final byte[] $$g = null;
    private static final int $$h = 0;

    /* renamed from: a  reason: collision with root package name */
    public static final rn f13044a = new rn() {
        public final rn a(long j) {
            return this;
        }

        public final rn d(long j, TimeUnit timeUnit) {
            return this;
        }

        public final void g() {
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private static int[] f13045c;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13046b;

    /* renamed from: d  reason: collision with root package name */
    private long f13047d;

    /* renamed from: e  reason: collision with root package name */
    private long f13048e;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$i(short r6, int r7, byte r8) {
        /*
            byte[] r0 = $$g
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r8 = r8 * 2
            int r8 = r8 + 100
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0018
            r3 = r0
            r4 = 0
            r0 = r8
            r8 = r6
            goto L_0x002e
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0024:
            int r3 = r3 + 1
            byte r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L_0x002e:
            int r6 = -r6
            int r8 = r8 + 1
            int r6 = r6 + r0
            r0 = r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rn.$$i(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        h();
    }

    public static void h() {
        f13045c = new int[]{-32151664, -563687829, -465436146, -624227934, -2072315408, -1452512134, 1367231490, 1133921316, 100956710, -2079724824, -1082683710, 339662471, -2084117745, 1867837622, 312611735, -1520876530, -172718734, -621823510};
    }

    public static void init$0() {
        $$g = new byte[]{71, -103, 78, 36};
        $$h = 107;
    }

    private static void n(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int[] iArr2 = iArr;
        int i9 = 1;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr2.length * 2)];
        int[] iArr3 = f13045c;
        long j = 0;
        int i10 = -1061859755;
        int i11 = 16;
        int i12 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i12] = Integer.valueOf(iArr3[i13]);
                    Object c9 = jf.c(i10);
                    if (c9 == null) {
                        byte b9 = (byte) i12;
                        byte b10 = (byte) b9;
                        c9 = jf.c(23 - ExpandableListView.getPackedPositionChild(j), (char) TextUtils.indexOf("", ""), 1178 - (ViewConfiguration.getMinimumFlingVelocity() >> i11), 271452795, false, $$i(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                    }
                    iArr4[i13] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i13++;
                    j = 0;
                    i10 = -1061859755;
                    i11 = 16;
                    i12 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = f13045c;
        float f9 = 0.0f;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = new Object[i9];
                objArr3[0] = Integer.valueOf(iArr6[i14]);
                Object c10 = jf.c(-1061859755);
                if (c10 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c10 = jf.c(24 - (ViewConfiguration.getTouchSlop() >> 8), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + i9), 1178 - (AudioTrack.getMinVolume() > f9 ? 1 : (AudioTrack.getMinVolume() == f9 ? 0 : -1)), 271452795, false, $$i(b11, b12, (byte) b12), new Class[]{Integer.TYPE});
                }
                iArr7[i14] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                i9 = 1;
                i14++;
                f9 = 0.0f;
            }
            iArr6 = iArr7;
        }
        char c11 = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i15 = gzVar.f11767e;
            if (i15 < iArr2.length) {
                int i16 = iArr2[i15];
                int i17 = 16;
                char c12 = (char) (i16 >> 16);
                cArr[c11] = c12;
                char c13 = (char) i16;
                cArr[1] = c13;
                char c14 = (char) (iArr2[i15 + 1] >> 16);
                cArr[2] = c14;
                char c15 = (char) iArr2[i15 + 1];
                cArr[3] = c15;
                gzVar.f11765a = (c12 << 16) + c13;
                gzVar.f11766d = (c14 << 16) + c15;
                gz.c(iArr5);
                int i18 = 0;
                while (true) {
                    cls = Object.class;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = gzVar.f11765a ^ iArr5[i18];
                    gzVar.f11765a = i19;
                    int b13 = gz.b(i19);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = gzVar;
                    objArr4[2] = gzVar;
                    objArr4[1] = Integer.valueOf(b13);
                    objArr4[0] = gzVar;
                    Object c16 = jf.c(1049675146);
                    if (c16 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = (byte) b14;
                        c16 = jf.c((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 24, (char) View.resolveSizeAndState(0, 0, 0), 546 - ((Process.getThreadPriority(0) + 20) >> 6), -301235804, false, $$i(b14, b15, (byte) (b15 + 5)), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr4)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i18++;
                    i17 = 16;
                }
                int i20 = gzVar.f11765a;
                int i21 = gzVar.f11766d;
                gzVar.f11765a = i21;
                gzVar.f11766d = i20;
                int i22 = i20 ^ iArr5[16];
                gzVar.f11766d = i22;
                int i23 = i21 ^ iArr5[17];
                gzVar.f11765a = i23;
                cArr[0] = (char) (i23 >>> 16);
                cArr[1] = (char) i23;
                cArr[2] = (char) (i22 >>> 16);
                cArr[3] = (char) i22;
                gz.c(iArr5);
                int i24 = gzVar.f11767e;
                cArr2[i24 * 2] = cArr[0];
                cArr2[(i24 * 2) + 1] = cArr[1];
                cArr2[(i24 * 2) + 2] = cArr[2];
                cArr2[(i24 * 2) + 3] = cArr[3];
                Object[] objArr5 = new Object[2];
                objArr5[1] = gzVar;
                objArr5[0] = gzVar;
                Object c17 = jf.c(727041434);
                if (c17 == null) {
                    byte b16 = (byte) 0;
                    c17 = jf.c((ViewConfiguration.getKeyRepeatDelay() >> 16) + 23, (char) (Gravity.getAbsoluteGravity(0, 0) + 32492), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2042, -70352460, false, $$i(b16, (byte) b16, (byte) $$g.length), new Class[]{cls, cls});
                }
                ((Method) c17).invoke((Object) null, objArr5);
                c11 = 0;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public rn a(long j) {
        this.f13046b = true;
        this.f13047d = j;
        return this;
    }

    public long a_() {
        return this.f13048e;
    }

    public boolean b_() {
        return this.f13046b;
    }

    public long c_() {
        if (this.f13046b) {
            return this.f13047d;
        }
        throw new IllegalStateException("No deadline");
    }

    public rn d(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        } else if (timeUnit != null) {
            this.f13048e = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public rn d_() {
        this.f13046b = false;
        return this;
    }

    public rn e_() {
        this.f13048e = 0;
        return this;
    }

    public void g() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f13046b) {
            long j = this.f13047d;
            try {
                Object[] objArr = new Object[1];
                n(new int[]{-423162762, 905933288, -1580554803, 320885384, -1617160104, 1066181100, 1892363207, 1179645322}, 15 - TextUtils.indexOf("", '0', 0, 0), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                n(new int[]{-154124396, -975726941, -1428137172, -1332946796}, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 7, objArr2);
                if (j - ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() <= 0) {
                    throw new InterruptedIOException("deadline reached");
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
    }
}
