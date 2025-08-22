package com.facetec.sdk;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class qz implements Serializable, Comparable<qz> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static char[] f12940c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: d  reason: collision with root package name */
    public static final qz f12941d = a(new byte[0]);

    /* renamed from: h  reason: collision with root package name */
    private static int f12942h;

    /* renamed from: a  reason: collision with root package name */
    private transient String f12943a;

    /* renamed from: b  reason: collision with root package name */
    transient int f12944b;

    /* renamed from: e  reason: collision with root package name */
    final byte[] f12945e;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(int r7, byte r8, short r9) {
        /*
            byte[] r0 = $$a
            int r9 = r9 * 2
            int r9 = r9 + 69
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r4 = 0
            r3 = r7
            r9 = r8
            goto L_0x002a
        L_0x0015:
            r3 = 0
        L_0x0016:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r7) goto L_0x0025
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L_0x0025:
            byte r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x002a:
            int r8 = r8 + r3
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qz.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        h();
    }

    public qz(byte[] bArr) {
        this.f12945e = bArr;
    }

    public static qz a(byte... bArr) {
        if (bArr != null) {
            return new qz((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public static qz b(String str) {
        if (str != null) {
            qz qzVar = new qz(str.getBytes(rp.f13049a));
            qzVar.f12943a = str;
            return qzVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static void h() {
        f12942h = -697709191;
    }

    public static void init$0() {
        $$a = new byte[]{18, -109, 83, -16};
        $$b = 21;
    }

    private static void k(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11;
        int i12 = i6;
        int i13 = i9;
        int i14 = 0;
        char c9 = 1;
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
            char c10 = cArr[i15];
            haVar.f11774a = c10;
            char c11 = (char) (i10 + c10);
            cArr2[i15] = c11;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[c9] = Integer.valueOf(f12942h);
                objArr2[i14] = Integer.valueOf(c11);
                Object c12 = jf.c(-46826885);
                if (c12 == null) {
                    byte b9 = (byte) i14;
                    byte b10 = (byte) (b9 - 1);
                    String $$c = $$c(b9, b10, (byte) (-b10));
                    Class[] clsArr = new Class[2];
                    Class cls2 = Integer.TYPE;
                    clsArr[i14] = cls2;
                    clsArr[1] = cls2;
                    c12 = jf.c(TextUtils.getCapsMode("", i14, i14) + 24, (char) (-1 - MotionEvent.axisFromString("")), 593 - TextUtils.getCapsMode("", i14, i14), 766393941, false, $$c, clsArr);
                }
                cArr2[i15] = ((Character) ((Method) c12).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[i14] = haVar;
                Object c13 = jf.c(857350968);
                if (c13 == null) {
                    byte b11 = (byte) i14;
                    byte b12 = (byte) (b11 - 1);
                    c13 = jf.c(Color.rgb(i14, i14, i14) + 16777240, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 641 - Gravity.getAbsoluteGravity(i14, i14), -478058730, false, $$c(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr3);
                i14 = 0;
                c9 = 1;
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
                Object c14 = jf.c(857350968);
                if (c14 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) (b13 - 1);
                    c14 = jf.c(View.resolveSizeAndState(0, 0, 0) + 24, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 641 - KeyEvent.getDeadChar(0, 0), -478058730, false, $$c(b13, b14, (byte) (b14 + 1)), new Class[]{cls, cls});
                }
                ((Method) c14).invoke((Object) null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            byte[] bArr = new byte[readInt];
            int i6 = 0;
            while (i6 < readInt) {
                int read = objectInputStream.read(bArr, i6, readInt - i6);
                if (read != -1) {
                    i6 += read;
                } else {
                    throw new EOFException();
                }
            }
            qz qzVar = new qz(bArr);
            try {
                Field declaredField = qz.class.getDeclaredField("e");
                declaredField.setAccessible(true);
                declaredField.set(this, qzVar.f12945e);
            } catch (NoSuchFieldException unused) {
                throw new AssertionError();
            } catch (IllegalAccessException unused2) {
                throw new AssertionError();
            }
        } else {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(readInt)));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.f12945e.length);
        objectOutputStream.write(this.f12945e);
    }

    public String c() {
        byte[] bArr = this.f12945e;
        char[] cArr = new char[(bArr.length << 1)];
        int i6 = 0;
        for (byte b9 : bArr) {
            int i9 = i6 + 1;
            char[] cArr2 = f12940c;
            cArr[i6] = cArr2[(b9 >> 4) & 15];
            i6 += 2;
            cArr[i9] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    public /* synthetic */ int compareTo(Object obj) {
        qz qzVar = (qz) obj;
        int i6 = i();
        int i9 = qzVar.i();
        int min = Math.min(i6, i9);
        int i10 = 0;
        while (i10 < min) {
            byte a3 = a(i10) & 255;
            byte a7 = qzVar.a(i10) & 255;
            if (a3 == a7) {
                i10++;
            } else if (a3 < a7) {
                return -1;
            } else {
                return 1;
            }
        }
        if (i6 == i9) {
            return 0;
        }
        if (i6 < i9) {
            return -1;
        }
        return 1;
    }

    public String d() {
        return rb.d(this.f12945e);
    }

    public qz e() {
        return a("SHA-256");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qz) {
            qz qzVar = (qz) obj;
            int i6 = qzVar.i();
            byte[] bArr = this.f12945e;
            if (i6 != bArr.length || !qzVar.d(0, bArr, 0, bArr.length)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public qz f() {
        int i6 = 0;
        while (true) {
            byte[] bArr = this.f12945e;
            if (i6 >= bArr.length) {
                return this;
            }
            byte b9 = bArr[i6];
            if (b9 < 65 || b9 > 90) {
                i6++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i6] = (byte) (b9 + 32);
                for (int i9 = i6 + 1; i9 < bArr2.length; i9++) {
                    byte b10 = bArr2[i9];
                    if (b10 >= 65 && b10 <= 90) {
                        bArr2[i9] = (byte) (b10 + 32);
                    }
                }
                return new qz(bArr2);
            }
        }
    }

    public int hashCode() {
        int i6 = this.f12944b;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = Arrays.hashCode(this.f12945e);
        this.f12944b = hashCode;
        return hashCode;
    }

    public int i() {
        return this.f12945e.length;
    }

    public byte[] j() {
        return (byte[]) this.f12945e.clone();
    }

    public String toString() {
        if (this.f12945e.length == 0) {
            return "[size=0]";
        }
        String b9 = b();
        int length = b9.length();
        int i6 = 0;
        int i9 = 0;
        while (true) {
            if (i6 >= length) {
                i6 = b9.length();
                break;
            } else if (i9 == 64) {
                break;
            } else {
                int codePointAt = b9.codePointAt(i6);
                if ((!Character.isISOControl(codePointAt) || codePointAt == 10 || codePointAt == 13) && codePointAt != 65533) {
                    i9++;
                    i6 += Character.charCount(codePointAt);
                }
            }
        }
        i6 = -1;
        if (i6 != -1) {
            String replace = b9.substring(0, i6).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (i6 < b9.length()) {
                StringBuilder sb = new StringBuilder("[size=");
                sb.append(this.f12945e.length);
                sb.append(" text=");
                sb.append(replace);
                sb.append("…]");
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder("[text=");
            sb2.append(replace);
            sb2.append("]");
            return sb2.toString();
        } else if (this.f12945e.length <= 64) {
            StringBuilder sb3 = new StringBuilder("[hex=");
            sb3.append(c());
            sb3.append("]");
            return sb3.toString();
        } else {
            StringBuilder sb4 = new StringBuilder("[size=");
            sb4.append(this.f12945e.length);
            sb4.append(" hex=");
            sb4.append(d(0, 64).c());
            sb4.append("…]");
            return sb4.toString();
        }
    }

    public static qz d(String str) {
        if (str != null) {
            byte[] a3 = rb.a(str);
            if (a3 != null) {
                return new qz(a3);
            }
            return null;
        }
        throw new IllegalArgumentException("base64 == null");
    }

    public static qz e(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i9 = i6 << 1;
                bArr[i6] = (byte) ((c(str.charAt(i9)) << 4) + c(str.charAt(i9 + 1)));
            }
            return a(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
    }

    public qz a() {
        return a("SHA-1");
    }

    private qz a(String str) {
        try {
            return a(MessageDigest.getInstance(str).digest(this.f12945e));
        } catch (NoSuchAlgorithmException e9) {
            throw new AssertionError(e9);
        }
    }

    public String b() {
        String str = this.f12943a;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f12945e, rp.f13049a);
        this.f12943a = str2;
        return str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.facetec.sdk.qz d(int r19, int r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            r2 = 1
            r3 = 2
            r4 = 3
            r5 = 0
            r6 = 4
            r7 = 5
            java.lang.String r8 = ""
            if (r19 < 0) goto L_0x00d1
            byte[] r9 = r1.f12945e
            int r10 = r9.length
            if (r0 > r10) goto L_0x00b5
            int r10 = r0 - r19
            if (r10 < 0) goto L_0x00ad
            if (r19 != 0) goto L_0x001d
            int r11 = r9.length
            if (r0 != r11) goto L_0x001d
            return r1
        L_0x001d:
            byte[] r0 = new byte[r10]
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x00a4 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x00a4 }
            r11[r6] = r10     // Catch:{ all -> 0x00a4 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x00a4 }
            r11[r4] = r10     // Catch:{ all -> 0x00a4 }
            r11[r3] = r0     // Catch:{ all -> 0x00a4 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r19)     // Catch:{ all -> 0x00a4 }
            r11[r2] = r10     // Catch:{ all -> 0x00a4 }
            r11[r5] = r9     // Catch:{ all -> 0x00a4 }
            int r9 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00a4 }
            int r9 = r9 >> 16
            int r12 = r9 + 15
            int r8 = android.text.TextUtils.indexOf(r8, r8, r5, r5)     // Catch:{ all -> 0x00a4 }
            int r14 = r8 + 16
            int r8 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x00a4 }
            int r15 = 239 - r8
            java.lang.String r16 = "\u0003\u0012\u0011\u0017￱ￌ\u0005\f￿\nￌ￿\u0014￿\b\u000b"
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a4 }
            r13 = 1
            r17 = r8
            k(r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x00a4 }
            r8 = r8[r5]     // Catch:{ all -> 0x00a4 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00a4 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x00a4 }
            float r9 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00a4 }
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r12 = 8 - r9
            int r9 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00a4 }
            int r9 = r9 >> 16
            int r14 = 9 - r9
            double r9 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ all -> 0x00a4 }
            r15 = 0
            int r13 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            int r15 = r13 + 250
            java.lang.String r16 = "\u0002￶\f￴\u0005\u0005￴\f\u0003"
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a4 }
            r13 = 1
            r17 = r9
            k(r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x00a4 }
            r9 = r9[r5]     // Catch:{ all -> 0x00a4 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x00a4 }
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x00a4 }
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            r7[r5] = r10     // Catch:{ all -> 0x00a4 }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00a4 }
            r7[r2] = r5     // Catch:{ all -> 0x00a4 }
            r7[r3] = r10     // Catch:{ all -> 0x00a4 }
            r7[r4] = r5     // Catch:{ all -> 0x00a4 }
            r7[r6] = r5     // Catch:{ all -> 0x00a4 }
            java.lang.reflect.Method r2 = r8.getMethod(r9, r7)     // Catch:{ all -> 0x00a4 }
            r3 = 0
            r2.invoke(r3, r11)     // Catch:{ all -> 0x00a4 }
            com.facetec.sdk.qz r2 = new com.facetec.sdk.qz
            r2.<init>(r0)
            return r2
        L_0x00a4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00ac
            throw r2
        L_0x00ac:
            throw r0
        L_0x00ad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "endIndex < beginIndex"
            r0.<init>(r2)
            throw r0
        L_0x00b5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "endIndex > length("
            r2.<init>(r3)
            byte[] r3 = r1.f12945e
            int r3 = r3.length
            r2.append(r3)
            java.lang.String r3 = ")"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x00d1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "beginIndex < 0"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qz.d(int, int):com.facetec.sdk.qz");
    }

    private static int c(char c9) {
        if (c9 >= '0' && c9 <= '9') {
            return c9 - '0';
        }
        if (c9 >= 'a' && c9 <= 'f') {
            return c9 - 'W';
        }
        if (c9 >= 'A' && c9 <= 'F') {
            return c9 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c9)));
    }

    public byte a(int i6) {
        return this.f12945e[i6];
    }

    public boolean c(int i6, qz qzVar, int i9, int i10) {
        return qzVar.d(0, this.f12945e, 0, i10);
    }

    public void e(qx qxVar) {
        byte[] bArr = this.f12945e;
        qxVar.a(bArr, 0, bArr.length);
    }

    public boolean d(int i6, byte[] bArr, int i9, int i10) {
        if (i6 < 0) {
            return false;
        }
        byte[] bArr2 = this.f12945e;
        return i6 <= bArr2.length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && rp.b(bArr2, i6, bArr, i9, i10);
    }
}
