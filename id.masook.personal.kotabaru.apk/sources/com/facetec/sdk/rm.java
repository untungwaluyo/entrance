package com.facetec.sdk;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Arrays;

final class rm extends qz {
    private static final byte[] $$d = null;
    private static final int $$e = 0;

    /* renamed from: i  reason: collision with root package name */
    private static int f13041i = -697709078;

    /* renamed from: a  reason: collision with root package name */
    private transient int[] f13042a;

    /* renamed from: c  reason: collision with root package name */
    private transient byte[][] f13043c;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$f(short r6, byte r7, int r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 69
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = $$d
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r4 = 0
            r3 = r0
            r0 = r6
            goto L_0x002c
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r0[r7]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002c:
            int r8 = -r8
            int r8 = r8 + r0
            int r7 = r7 + 1
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rm.$$f(short, byte, int):java.lang.String");
    }

    static {
        init$0();
    }

    public rm(qx qxVar, int i6) {
        super((byte[]) null);
        rp.d(qxVar.f12938b, 0, (long) i6);
        rj rjVar = qxVar.f12939d;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i6) {
            int i12 = rjVar.f13022d;
            int i13 = rjVar.f13021c;
            if (i12 != i13) {
                i10 += i12 - i13;
                i11++;
                rjVar = rjVar.j;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f13043c = new byte[i11][];
        this.f13042a = new int[(i11 << 1)];
        rj rjVar2 = qxVar.f12939d;
        int i14 = 0;
        while (i9 < i6) {
            byte[][] bArr = this.f13043c;
            bArr[i14] = rjVar2.f13023e;
            int i15 = rjVar2.f13022d;
            int i16 = rjVar2.f13021c;
            int i17 = (i15 - i16) + i9;
            if (i17 > i6) {
                i9 = i6;
            } else {
                i9 = i17;
            }
            int[] iArr = this.f13042a;
            iArr[i14] = i9;
            iArr[bArr.length + i14] = i16;
            rjVar2.f13019a = true;
            i14++;
            rjVar2 = rjVar2.j;
        }
    }

    private qz g() {
        return new qz(j());
    }

    public static void init$0() {
        $$d = new byte[]{57, -121, 35, 56};
        $$e = 254;
    }

    private static void l(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11;
        int i12 = i6;
        int i13 = i9;
        int i14 = 0;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        ha haVar = new ha();
        char[] cArr2 = new char[i13];
        haVar.f11776d = 0;
        while (true) {
            int i15 = haVar.f11776d;
            cls = Object.class;
            if (i15 >= i13) {
                break;
            }
            char c9 = cArr[i15];
            haVar.f11774a = c9;
            char c10 = (char) (i10 + c9);
            cArr2[i15] = c10;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f13041i);
                objArr2[i14] = Integer.valueOf(c10);
                Object c11 = jf.c(-46826885);
                if (c11 == null) {
                    byte b9 = (byte) i14;
                    byte b10 = (byte) b9;
                    String $$f = $$f(b9, b10, (byte) (b10 + 1));
                    Class cls2 = Integer.TYPE;
                    c11 = jf.c((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 24, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.green(i14) + 593, 766393941, false, $$f, new Class[]{cls2, cls2});
                }
                cArr2[i15] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[0] = haVar;
                Object c12 = jf.c(857350968);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c12 = jf.c((ViewConfiguration.getDoubleTapTimeout() >> 16) + 24, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.getCapsMode("", 0, 0) + 641, -478058730, false, $$f(b11, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr3);
                i14 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (i12 > 0) {
            haVar.f11775c = i12;
            char[] cArr3 = new char[i13];
            i11 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i13);
            int i16 = haVar.f11775c;
            System.arraycopy(cArr3, 0, cArr2, i13 - i16, i16);
            int i17 = haVar.f11775c;
            System.arraycopy(cArr3, i17, cArr2, 0, i13 - i17);
        } else {
            i11 = 0;
        }
        if (z9) {
            char[] cArr4 = new char[i13];
            haVar.f11776d = i11;
            while (true) {
                int i18 = haVar.f11776d;
                if (i18 >= i13) {
                    break;
                }
                cArr4[i18] = cArr2[(i13 - i18) - 1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = haVar;
                objArr4[0] = haVar;
                Object c13 = jf.c(857350968);
                if (c13 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) b13;
                    c13 = jf.c(25 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), 641 - TextUtils.indexOf("", "", 0), -478058730, false, $$f(b13, b14, (byte) b14), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private Object writeReplace() {
        return g();
    }

    public final qz a() {
        return g().a();
    }

    public final String b() {
        return g().b();
    }

    public final String c() {
        return g().c();
    }

    public final String d() {
        return g().d();
    }

    public final qz e() {
        return g().e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qz) {
            qz qzVar = (qz) obj;
            if (qzVar.i() != i() || !c(0, qzVar, 0, i())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final qz f() {
        return g().f();
    }

    public final int hashCode() {
        int i6 = this.f12944b;
        if (i6 != 0) {
            return i6;
        }
        int length = this.f13043c.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < length) {
            byte[] bArr = this.f13043c[i9];
            int[] iArr = this.f13042a;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            int i14 = (i13 - i10) + i12;
            while (i12 < i14) {
                i11 = (i11 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i10 = i13;
        }
        this.f12944b = i11;
        return i11;
    }

    public final int i() {
        return this.f13042a[this.f13043c.length - 1];
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] j() {
        /*
            r22 = this;
            r1 = r22
            r0 = 2
            r2 = 3
            r3 = 4
            r4 = 5
            int[] r5 = r1.f13042a
            byte[][] r6 = r1.f13043c
            int r7 = r6.length
            r8 = 1
            int r7 = r7 - r8
            r5 = r5[r7]
            byte[] r5 = new byte[r5]
            int r6 = r6.length
            r7 = 0
            r9 = 0
            r10 = 0
        L_0x0015:
            if (r9 >= r6) goto L_0x00b6
            int[] r11 = r1.f13042a
            int r12 = r6 + r9
            r12 = r11[r12]
            r11 = r11[r9]
            byte[][] r13 = r1.f13043c
            r13 = r13[r9]
            int r14 = r11 - r10
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x00ad }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x00ad }
            r15[r3] = r14     // Catch:{ all -> 0x00ad }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x00ad }
            r15[r2] = r10     // Catch:{ all -> 0x00ad }
            r15[r0] = r5     // Catch:{ all -> 0x00ad }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x00ad }
            r15[r8] = r10     // Catch:{ all -> 0x00ad }
            r15[r7] = r13     // Catch:{ all -> 0x00ad }
            r12 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r12)     // Catch:{ all -> 0x00ad }
            int r16 = 4 - r10
            float r10 = android.util.TypedValue.complexToFloat(r7)     // Catch:{ all -> 0x00ad }
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r18 = r10 + 16
            float r10 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00ad }
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r19 = r10 + 127
            java.lang.String r20 = "￿\u0014￿\b\u000b\u0003\u0012\u0011\u0017￱ￌ\u0005\f￿\nￌ"
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x00ad }
            r17 = 1
            r21 = r10
            l(r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x00ad }
            r10 = r10[r7]     // Catch:{ all -> 0x00ad }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x00ad }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x00ad }
            int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00ad }
            int r12 = r12 >> 16
            int r16 = r12 + 5
            int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00ad }
            int r12 = r12 >> 16
            int r18 = r12 + 9
            int r12 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x00ad }
            byte r12 = (byte) r12     // Catch:{ all -> 0x00ad }
            int r12 = 138 - r12
            java.lang.String r20 = "\f￶\u0002\u0003\f￴\u0005\u0005￴"
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x00ad }
            r17 = 0
            r19 = r12
            r21 = r13
            l(r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x00ad }
            r12 = r13[r7]     // Catch:{ all -> 0x00ad }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x00ad }
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x00ad }
            java.lang.Class<java.lang.Object> r14 = java.lang.Object.class
            r13[r7] = r14     // Catch:{ all -> 0x00ad }
            java.lang.Class r16 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ad }
            r13[r8] = r16     // Catch:{ all -> 0x00ad }
            r13[r0] = r14     // Catch:{ all -> 0x00ad }
            r13[r2] = r16     // Catch:{ all -> 0x00ad }
            r13[r3] = r16     // Catch:{ all -> 0x00ad }
            java.lang.reflect.Method r10 = r10.getMethod(r12, r13)     // Catch:{ all -> 0x00ad }
            r12 = 0
            r10.invoke(r12, r15)     // Catch:{ all -> 0x00ad }
            int r9 = r9 + r8
            r10 = r11
            goto L_0x0015
        L_0x00ad:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00b5
            throw r2
        L_0x00b5:
            throw r0
        L_0x00b6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rm.j():byte[]");
    }

    public final String toString() {
        return g().toString();
    }

    private int b(int i6) {
        int binarySearch = Arrays.binarySearch(this.f13042a, 0, this.f13043c.length, i6 + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    public final byte a(int i6) {
        int i9;
        rp.d((long) this.f13042a[this.f13043c.length - 1], (long) i6, 1);
        int b9 = b(i6);
        if (b9 == 0) {
            i9 = 0;
        } else {
            i9 = this.f13042a[b9 - 1];
        }
        int[] iArr = this.f13042a;
        byte[][] bArr = this.f13043c;
        return bArr[b9][(i6 - i9) + iArr[bArr.length + b9]];
    }

    public final boolean c(int i6, qz qzVar, int i9, int i10) {
        int i11;
        if (i() - i10 < 0) {
            return false;
        }
        int b9 = b(0);
        while (i10 > 0) {
            if (b9 == 0) {
                i11 = 0;
            } else {
                i11 = this.f13042a[b9 - 1];
            }
            int min = Math.min(i10, ((this.f13042a[b9] - i11) + i11) - i6);
            int[] iArr = this.f13042a;
            byte[][] bArr = this.f13043c;
            if (!qzVar.d(i9, bArr[b9], (i6 - i11) + iArr[bArr.length + b9], min)) {
                return false;
            }
            i6 += min;
            i9 += min;
            i10 -= min;
            b9++;
        }
        return true;
    }

    public final qz d(int i6, int i9) {
        return g().d(i6, i9);
    }

    public final void e(qx qxVar) {
        int length = this.f13043c.length;
        int i6 = 0;
        int i9 = 0;
        while (i6 < length) {
            int[] iArr = this.f13042a;
            int i10 = iArr[length + i6];
            int i11 = iArr[i6];
            rj rjVar = new rj(this.f13043c[i6], i10, (i10 + i11) - i9);
            rj rjVar2 = qxVar.f12939d;
            if (rjVar2 == null) {
                rjVar.f13024g = rjVar;
                rjVar.j = rjVar;
                qxVar.f12939d = rjVar;
            } else {
                rjVar2.f13024g.a(rjVar);
            }
            i6++;
            i9 = i11;
        }
        qxVar.f12938b += (long) i9;
    }

    public final boolean d(int i6, byte[] bArr, int i9, int i10) {
        int i11;
        if (i6 < 0 || i6 > i() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int b9 = b(i6);
        while (i10 > 0) {
            if (b9 == 0) {
                i11 = 0;
            } else {
                i11 = this.f13042a[b9 - 1];
            }
            int min = Math.min(i10, ((this.f13042a[b9] - i11) + i11) - i6);
            int[] iArr = this.f13042a;
            byte[][] bArr2 = this.f13043c;
            if (!rp.b(bArr2[b9], (i6 - i11) + iArr[bArr2.length + b9], bArr, i9, min)) {
                return false;
            }
            i6 += min;
            i9 += min;
            i10 -= min;
            b9++;
        }
        return true;
    }
}
