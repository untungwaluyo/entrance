package com.facetec.sdk;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class af extends an {
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static long f9627a;

    /* renamed from: b  reason: collision with root package name */
    private static int f9628b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f9629c;

    /* renamed from: e  reason: collision with root package name */
    private static int f9630e = 1;

    /* renamed from: i  reason: collision with root package name */
    private static int f9631i;
    private static int j = 1;

    /* renamed from: d  reason: collision with root package name */
    private final SecretKeySpec f9632d;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(byte r6, short r7, short r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 1
            byte[] r0 = $$c
            int r8 = r8 + 69
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L_0x0014
            r4 = 0
            r3 = r6
            goto L_0x0024
        L_0x0014:
            r3 = 0
        L_0x0015:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L_0x0022
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0022:
            byte r3 = r0[r7]
        L_0x0024:
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L_0x0015
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.$$e(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        f9631i = 0;
        b();
        d();
        TextUtils.lastIndexOf("", '0', 0, 0);
        f9631i = (j + 15) % 128;
    }

    public af(byte[] bArr) {
        Object[] objArr = new Object[1];
        f("씌", View.MeasureSpec.getMode(0) + 4327, objArr);
        this.f9632d = new SecretKeySpec(bArr, ((String) objArr[0]).intern());
    }

    public static void b() {
        f9629c = -697709195;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00fd, code lost:
        r0[r1] = (char) ((int) r7[r1]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r0 = new java.lang.Object[2];
        r0[1] = r5;
        r0[0] = r5;
        r1 = com.facetec.sdk.jf.c(263167737);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0110, code lost:
        if (r1 != null) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0112, code lost:
        r1 = com.facetec.sdk.jf.c(android.graphics.Color.alpha(0) + 24, (char) ((android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 10664), (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 238, -550184233, false, "H", new java.lang.Class[]{r13, r13});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x013c, code lost:
        ((java.lang.reflect.Method) r1).invoke((java.lang.Object) null, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0142, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(java.lang.String r22, int r23, java.lang.Object[] r24) {
        /*
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            int r4 = $10
            int r4 = r4 + 17
            int r4 = r4 % 128
            $11 = r4
            if (r22 == 0) goto L_0x0013
            char[] r4 = r22.toCharArray()
            goto L_0x0015
        L_0x0013:
            r4 = r22
        L_0x0015:
            char[] r4 = (char[]) r4
            com.facetec.sdk.hf r5 = new com.facetec.sdk.hf
            r5.<init>()
            r6 = r23
            r5.f11803d = r6
            int r6 = r4.length
            long[] r7 = new long[r6]
            r5.f11802a = r2
            int r8 = $10
            int r8 = r8 + 93
            int r8 = r8 % 128
            $11 = r8
        L_0x002d:
            int r8 = r5.f11802a
            int r9 = r4.length
            r10 = 0
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            if (r8 >= r9) goto L_0x00e8
            char r9 = r4[r8]
            java.lang.Object[] r14 = new java.lang.Object[r0]     // Catch:{ all -> 0x008b }
            r14[r1] = r5     // Catch:{ all -> 0x008b }
            r14[r3] = r5     // Catch:{ all -> 0x008b }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x008b }
            r14[r2] = r9     // Catch:{ all -> 0x008b }
            r9 = -1044989401(0xffffffffc1b6ba27, float:-22.840895)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x008b }
            if (r9 != 0) goto L_0x008e
            float r9 = android.util.TypedValue.complexToFloat(r2)     // Catch:{ all -> 0x008b }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r15 = r9 + 24
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x008b }
            int r9 = r9 >> 16
            r10 = 62215(0xf307, float:8.7182E-41)
            int r9 = r9 + r10
            char r9 = (char) r9     // Catch:{ all -> 0x008b }
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x008b }
            int r10 = r10 >> 16
            int r10 = r10 + 1591
            byte r11 = (byte) r2     // Catch:{ all -> 0x008b }
            byte r12 = (byte) r11     // Catch:{ all -> 0x008b }
            int r1 = r12 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x008b }
            java.lang.String r20 = $$e(r11, r12, r1)     // Catch:{ all -> 0x008b }
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch:{ all -> 0x008b }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x008b }
            r1[r2] = r11     // Catch:{ all -> 0x008b }
            r1[r3] = r13     // Catch:{ all -> 0x008b }
            r11 = 2
            r1[r11] = r13     // Catch:{ all -> 0x008b }
            r18 = 288226825(0x112dfe09, float:1.3725574E-28)
            r19 = 0
            r16 = r9
            r17 = r10
            r21 = r1
            java.lang.Object r9 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x008b }
            goto L_0x008e
        L_0x008b:
            r0 = move-exception
            goto L_0x0192
        L_0x008e:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x008b }
            r1 = 0
            java.lang.Object r9 = r9.invoke(r1, r14)     // Catch:{ all -> 0x008b }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x008b }
            long r9 = r9.longValue()     // Catch:{ all -> 0x008b }
            long r11 = f9627a
            r14 = 4993223195589676842(0x454b7e0a895d0f2a, double:6.647241934392306E25)
            long r11 = r11 ^ r14
            long r9 = r9 ^ r11
            r7[r8] = r9
            r1 = 2
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x008b }
            r8[r3] = r5     // Catch:{ all -> 0x008b }
            r8[r2] = r5     // Catch:{ all -> 0x008b }
            r1 = 263167737(0xfaf9ef9, float:1.7317566E-29)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x008b }
            if (r1 != 0) goto L_0x00df
            int r1 = android.view.KeyEvent.normalizeMetaState(r2)     // Catch:{ all -> 0x008b }
            int r14 = r1 + 24
            int r1 = android.view.View.resolveSize(r2, r2)     // Catch:{ all -> 0x008b }
            int r1 = 10665 - r1
            char r15 = (char) r1     // Catch:{ all -> 0x008b }
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r2)     // Catch:{ all -> 0x008b }
            int r1 = 236 - r1
            java.lang.String r19 = "H"
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x008b }
            r10[r2] = r13     // Catch:{ all -> 0x008b }
            r10[r3] = r13     // Catch:{ all -> 0x008b }
            r17 = -550184233(0xffffffffdf34dad7, float:-1.3031965E19)
            r18 = 0
            r16 = r1
            r20 = r10
            java.lang.Object r1 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x008b }
        L_0x00df:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x008b }
            r9 = 0
            r1.invoke(r9, r8)     // Catch:{ all -> 0x008b }
            r1 = 2
            goto L_0x002d
        L_0x00e8:
            char[] r0 = new char[r6]
            r5.f11802a = r2
        L_0x00ec:
            int r1 = r5.f11802a
            int r6 = r4.length
            if (r1 >= r6) goto L_0x019a
            int r6 = $10
            int r6 = r6 + 65
            int r8 = r6 % 128
            $11 = r8
            r8 = 2
            int r6 = r6 % r8
            if (r6 != 0) goto L_0x0143
            r6 = r7[r1]
            int r4 = (int) r6
            char r4 = (char) r4
            r0[r1] = r4
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x008b }
            r0[r3] = r5     // Catch:{ all -> 0x008b }
            r0[r2] = r5     // Catch:{ all -> 0x008b }
            r1 = 263167737(0xfaf9ef9, float:1.7317566E-29)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x008b }
            if (r1 != 0) goto L_0x013c
            int r1 = android.graphics.Color.alpha(r2)     // Catch:{ all -> 0x008b }
            int r4 = r1 + 24
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x008b }
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r1 = r1 + 10664
            char r5 = (char) r1     // Catch:{ all -> 0x008b }
            long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)     // Catch:{ all -> 0x008b }
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            int r6 = r1 + 238
            java.lang.String r9 = "H"
            r1 = 2
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x008b }
            r10[r2] = r13     // Catch:{ all -> 0x008b }
            r10[r3] = r13     // Catch:{ all -> 0x008b }
            r7 = -550184233(0xffffffffdf34dad7, float:-1.3031965E19)
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x008b }
        L_0x013c:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x008b }
            r2 = 0
            r1.invoke(r2, r0)     // Catch:{ all -> 0x008b }
            throw r2
        L_0x0143:
            r8 = r7[r1]
            int r6 = (int) r8
            char r6 = (char) r6
            r0[r1] = r6
            r1 = 2
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ all -> 0x008b }
            r6[r3] = r5     // Catch:{ all -> 0x008b }
            r6[r2] = r5     // Catch:{ all -> 0x008b }
            r1 = 263167737(0xfaf9ef9, float:1.7317566E-29)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x008b }
            if (r8 != 0) goto L_0x0189
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x008b }
            int r8 = r8 >> 8
            int r14 = r8 + 24
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x008b }
            int r8 = r8 >> 8
            int r8 = r8 + 10665
            char r15 = (char) r8     // Catch:{ all -> 0x008b }
            float r8 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x008b }
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = r8 + 237
            java.lang.String r19 = "H"
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x008b }
            r11[r2] = r13     // Catch:{ all -> 0x008b }
            r11[r3] = r13     // Catch:{ all -> 0x008b }
            r17 = -550184233(0xffffffffdf34dad7, float:-1.3031965E19)
            r18 = 0
            r16 = r8
            r20 = r11
            java.lang.Object r8 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x008b }
            goto L_0x018a
        L_0x0189:
            r9 = 2
        L_0x018a:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x008b }
            r11 = 0
            r8.invoke(r11, r6)     // Catch:{ all -> 0x008b }
            goto L_0x00ec
        L_0x0192:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0199
            throw r1
        L_0x0199:
            throw r0
        L_0x019a:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r24[r2] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.f(java.lang.String, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$c = new byte[]{63, 102, -25, 77};
        $$d = 187;
    }

    private static void k(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11 = i6;
        int i12 = i9;
        int i13 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        ha haVar = new ha();
        char[] cArr2 = new char[i12];
        haVar.f11776d = 0;
        while (true) {
            int i14 = haVar.f11776d;
            cls = Object.class;
            if (i14 >= i12) {
                break;
            }
            char c9 = cArr[i14];
            haVar.f11774a = c9;
            char c10 = (char) (i10 + c9);
            cArr2[i14] = c10;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[i13] = Integer.valueOf(f9629c);
                objArr2[0] = Integer.valueOf(c10);
                Object c11 = jf.c(-46826885);
                if (c11 == null) {
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$e = $$e(b9, b10, (byte) (b10 + 2));
                    Class cls2 = Integer.TYPE;
                    c11 = jf.c(23 - TextUtils.indexOf("", '0', 0), (char) (MotionEvent.axisFromString("") + i13), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 593, 766393941, false, $$e, new Class[]{cls2, cls2});
                }
                cArr2[i14] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[0] = haVar;
                Object c12 = jf.c(857350968);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c12 = jf.c(ExpandableListView.getPackedPositionGroup(0) + 24, (char) View.combineMeasuredStates(0, 0), 641 - View.getDefaultSize(0, 0), -478058730, false, $$e(b11, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr3);
                i13 = 1;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (i11 > 0) {
            haVar.f11775c = i11;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, 0, cArr3, 0, i12);
            int i15 = haVar.f11775c;
            System.arraycopy(cArr3, 0, cArr2, i12 - i15, i15);
            int i16 = haVar.f11775c;
            System.arraycopy(cArr3, i16, cArr2, 0, i12 - i16);
        }
        if (z9) {
            char[] cArr4 = new char[i12];
            haVar.f11776d = 0;
            while (true) {
                int i17 = haVar.f11776d;
                if (i17 >= i12) {
                    break;
                }
                cArr4[i17] = cArr2[(i12 - i17) - 1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = haVar;
                objArr4[0] = haVar;
                Object c13 = jf.c(857350968);
                if (c13 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) b13;
                    c13 = jf.c(23 - TextUtils.indexOf("", '0', 0, 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), Color.green(0) + 641, -478058730, false, $$e(b13, b14, (byte) b14), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    public final byte[] a(byte[] bArr) {
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
        Object[] objArr = new Object[1];
        f("⑧斤ꚧ➬惠ꁛ⊑戬ꍳⷖ洺꺈⼛桩ꦿ", TextUtils.getTrimmedLength("") + 49331, objArr);
        Cipher instance = Cipher.getInstance(((String) objArr[0]).intern());
        instance.init(2, this.f9632d, ivParameterSpec);
        byte[] e9 = an.e(instance, copyOfRange2);
        int i6 = f9628b + 1;
        f9630e = i6 % 128;
        if (i6 % 2 != 0) {
            return e9;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] d(byte[] r24) {
        /*
            r23 = this;
            r0 = 2
            r1 = 3
            r2 = 4
            r3 = 5
            r4 = 1
            r5 = 0
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            java.lang.String r7 = ""
            byte[] r9 = com.facetec.sdk.an.c()     // Catch:{ Exception -> 0x016b }
            javax.crypto.spec.IvParameterSpec r10 = new javax.crypto.spec.IvParameterSpec     // Catch:{ Exception -> 0x016b }
            r10.<init>(r9)     // Catch:{ Exception -> 0x016b }
            java.lang.String r11 = "⑧斤ꚧ➬惠ꁛ⊑戬ꍳⷖ洺꺈⼛桩ꦿ"
            int r12 = android.view.View.MeasureSpec.getMode(r5)     // Catch:{ Exception -> 0x016b }
            r13 = 49331(0xc0b3, float:6.9127E-41)
            int r13 = r13 - r12
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x016b }
            f(r11, r13, r12)     // Catch:{ Exception -> 0x016b }
            r11 = r12[r5]     // Catch:{ Exception -> 0x016b }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x016b }
            java.lang.String r11 = r11.intern()     // Catch:{ Exception -> 0x016b }
            javax.crypto.Cipher r11 = javax.crypto.Cipher.getInstance(r11)     // Catch:{ Exception -> 0x016b }
            r12 = r23
            javax.crypto.spec.SecretKeySpec r13 = r12.f9632d     // Catch:{ Exception -> 0x015f }
            r11.init(r4, r13, r10)     // Catch:{ Exception -> 0x015f }
            r10 = r24
            byte[] r10 = com.facetec.sdk.an.a(r11, r10)     // Catch:{ Exception -> 0x015f }
            int r11 = r10.length     // Catch:{ Exception -> 0x015f }
            int r13 = r9.length     // Catch:{ Exception -> 0x015f }
            int r11 = r11 + r13
            byte[] r11 = new byte[r11]     // Catch:{ Exception -> 0x015f }
            int r13 = r9.length     // Catch:{ Exception -> 0x015f }
            int r14 = f9628b
            int r14 = r14 + 15
            int r14 = r14 % 128
            f9630e = r14
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0162 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0162 }
            r14[r2] = r13     // Catch:{ all -> 0x0162 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0162 }
            r14[r1] = r13     // Catch:{ all -> 0x0162 }
            r14[r0] = r11     // Catch:{ all -> 0x0162 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0162 }
            r14[r4] = r13     // Catch:{ all -> 0x0162 }
            r14[r5] = r9     // Catch:{ all -> 0x0162 }
            int r13 = android.text.TextUtils.getOffsetBefore(r7, r5)     // Catch:{ all -> 0x0162 }
            int r15 = 14 - r13
            int r13 = android.os.Process.myTid()     // Catch:{ all -> 0x0162 }
            int r13 = r13 >> 22
            int r17 = r13 + 16
            r21 = 0
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r21)     // Catch:{ all -> 0x0162 }
            int r13 = r13 + 227
            java.lang.String r19 = "\u0012\u0011\u0017￱ￌ\u0005\f￿\nￌ￿\u0014￿\b\u000b\u0003"
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0162 }
            r16 = 1
            r18 = r13
            r20 = r8
            k(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0162 }
            r8 = r8[r5]     // Catch:{ all -> 0x0162 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0162 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0162 }
            int r13 = android.text.TextUtils.getCapsMode(r7, r5, r5)     // Catch:{ all -> 0x0162 }
            int r15 = r13 + 4
            int r13 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x0162 }
            int r17 = 9 - r13
            long r18 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0162 }
            int r13 = (r18 > r21 ? 1 : (r18 == r21 ? 0 : -1))
            int r13 = r13 + 237
            java.lang.String r19 = "￶\u0002\u0003\f￴\u0005\u0005￴\f"
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x0162 }
            r16 = 0
            r18 = r13
            r20 = r2
            k(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0162 }
            r2 = r2[r5]     // Catch:{ all -> 0x0162 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0162 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0162 }
            java.lang.Class[] r15 = new java.lang.Class[r3]     // Catch:{ all -> 0x0162 }
            r15[r5] = r6     // Catch:{ all -> 0x0162 }
            r15[r4] = r13     // Catch:{ all -> 0x0162 }
            r15[r0] = r6     // Catch:{ all -> 0x0162 }
            r15[r1] = r13     // Catch:{ all -> 0x0162 }
            r16 = 4
            r15[r16] = r13     // Catch:{ all -> 0x0162 }
            java.lang.reflect.Method r2 = r8.getMethod(r2, r15)     // Catch:{ all -> 0x0162 }
            r8 = 0
            r2.invoke(r8, r14)     // Catch:{ all -> 0x0162 }
            int r2 = r9.length     // Catch:{ Exception -> 0x015f }
            int r8 = r10.length     // Catch:{ Exception -> 0x015f }
            int r9 = f9628b
            int r9 = r9 + 93
            int r9 = r9 % 128
            f9630e = r9
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x0157 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0157 }
            r14 = 4
            r9[r14] = r8     // Catch:{ all -> 0x0157 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0157 }
            r9[r1] = r2     // Catch:{ all -> 0x0157 }
            r9[r0] = r11     // Catch:{ all -> 0x0157 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0157 }
            r9[r4] = r2     // Catch:{ all -> 0x0157 }
            r9[r5] = r10     // Catch:{ all -> 0x0157 }
            r2 = 48
            int r8 = android.text.TextUtils.indexOf(r7, r2)     // Catch:{ all -> 0x0157 }
            int r14 = r8 + 15
            int r8 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0157 }
            int r16 = r8 + 16
            int r8 = android.text.TextUtils.lastIndexOf(r7, r2, r5, r5)     // Catch:{ all -> 0x0157 }
            int r8 = 226 - r8
            java.lang.String r18 = "\u0012\u0011\u0017￱ￌ\u0005\f￿\nￌ￿\u0014￿\b\u000b\u0003"
            java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch:{ all -> 0x0157 }
            r15 = 1
            r17 = r8
            r19 = r10
            k(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0157 }
            r8 = r10[r5]     // Catch:{ all -> 0x0157 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0157 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0157 }
            int r7 = android.text.TextUtils.getCapsMode(r7, r5, r5)     // Catch:{ all -> 0x0157 }
            r10 = 4
            int r14 = 4 - r7
            char r2 = android.text.AndroidCharacter.getMirror(r2)     // Catch:{ all -> 0x0157 }
            int r16 = 57 - r2
            long r17 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0157 }
            int r2 = (r17 > r21 ? 1 : (r17 == r21 ? 0 : -1))
            int r2 = 239 - r2
            java.lang.String r18 = "￶\u0002\u0003\f￴\u0005\u0005￴\f"
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0157 }
            r15 = 0
            r17 = r2
            r19 = r7
            k(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0157 }
            r2 = r7[r5]     // Catch:{ all -> 0x0157 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0157 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0157 }
            r3[r5] = r6     // Catch:{ all -> 0x0157 }
            r3[r4] = r13     // Catch:{ all -> 0x0157 }
            r3[r0] = r6     // Catch:{ all -> 0x0157 }
            r3[r1] = r13     // Catch:{ all -> 0x0157 }
            r0 = 4
            r3[r0] = r13     // Catch:{ all -> 0x0157 }
            java.lang.reflect.Method r0 = r8.getMethod(r2, r3)     // Catch:{ all -> 0x0157 }
            r1 = 0
            r0.invoke(r1, r9)     // Catch:{ all -> 0x0157 }
            int r0 = f9630e
            int r0 = r0 + 41
            int r0 = r0 % 128
            f9628b = r0
            return r11
        L_0x0157:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x015f }
            if (r1 == 0) goto L_0x0161
            throw r1     // Catch:{ Exception -> 0x015f }
        L_0x015f:
            r1 = 0
            goto L_0x016e
        L_0x0161:
            throw r0     // Catch:{ Exception -> 0x015f }
        L_0x0162:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x015f }
            if (r1 == 0) goto L_0x016a
            throw r1     // Catch:{ Exception -> 0x015f }
        L_0x016a:
            throw r0     // Catch:{ Exception -> 0x015f }
        L_0x016b:
            r12 = r23
            goto L_0x015f
        L_0x016e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.d(byte[]):byte[]");
    }

    public static void d() {
        f9627a = -3912482074682725445L;
    }
}
