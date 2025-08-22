package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.bu;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class qn extends qv {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static int f12882c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12883d;

    /* renamed from: f  reason: collision with root package name */
    private static int f12884f = 1;

    /* renamed from: h  reason: collision with root package name */
    private static int f12885h = 0;

    /* renamed from: e  reason: collision with root package name */
    private final qu f12886e;

    static {
        init$0();
    }

    public qn(qu quVar) {
        this.f12886e = quVar;
    }

    public static void a(Context context, long j, long j5) {
        int i6 = f12884f;
        int i9 = ((i6 | 31) << 1) - (i6 ^ 31);
        f12885h = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        } else if (context == null) {
            int i10 = ((i6 & -48) | ((~i6) & 47)) + ((i6 & 47) << 1);
            f12885h = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 18 / 0;
            }
        } else {
            Class<bu.a> cls = bu.a.class;
            Object obj = cls.getField("h").get((Object) null);
            int i12 = f12885h;
            int i13 = i12 & 25;
            int i14 = ((i12 ^ 25) | i13) << 1;
            int i15 = -((i12 | 25) & (~i13));
            int i16 = (((i14 | i15) << 1) - (i15 ^ i14)) % 128;
            f12884f = i16;
            f12885h = (((i16 & 42) + (i16 | 42)) - 1) % 128;
            try {
                Object[] objArr = new Object[2];
                objArr[1] = obj;
                objArr[0] = context;
                byte[] bArr = $$a;
                byte b9 = (byte) (-bArr[9]);
                byte b10 = (byte) (b9 + 1);
                Object[] objArr2 = new Object[1];
                g(b9, b10, (byte) b10, objArr2);
                Class<?> cls2 = Class.forName((String) objArr2[0]);
                byte b11 = (byte) bArr[9];
                Object[] objArr3 = new Object[1];
                g((byte) (-bArr[20]), b11, (byte) b11, objArr3);
                Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                method.setAccessible(true);
                method.invoke((Object) null, objArr);
                int i17 = f12884f;
                int i18 = (i17 ^ 68) + ((i17 & 68) << 1);
                int i19 = (i18 ^ -1) + (i18 << 1);
                f12885h = i19 % 128;
                if (i19 % 2 != 0) {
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
    }

    private static boolean c(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void g(byte r4, short r5, int r6, java.lang.Object[] r7) {
        /*
            int r4 = r4 + 4
            int r6 = r6 * 2
            int r6 = 99 - r6
            byte[] r0 = $$a
            int r5 = r5 * 17
            int r1 = 18 - r5
            byte[] r1 = new byte[r1]
            int r5 = 17 - r5
            r2 = -1
            if (r0 != 0) goto L_0x0015
            r3 = r5
            goto L_0x0029
        L_0x0015:
            int r2 = r2 + 1
            int r4 = r4 + 1
            byte r3 = (byte) r6
            r1[r2] = r3
            if (r2 != r5) goto L_0x0027
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r1, r5)
            r7[r5] = r4
            return
        L_0x0027:
            byte r3 = r0[r4]
        L_0x0029:
            int r3 = -r3
            int r6 = r6 + r3
            int r6 = r6 + 3
            goto L_0x0015
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qn.g(byte, short, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{Framer.STDIN_FRAME_PREFIX, -103, 37, 21, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
        $$b = 11;
    }

    public final List<Certificate> d(List<Certificate> list, String str) {
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(arrayDeque.removeFirst());
        boolean z9 = false;
        for (int i6 = 0; i6 < 9; i6++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate b9 = this.f12886e.b(x509Certificate);
            if (b9 != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(b9)) {
                    arrayList.add(b9);
                }
                if (c(b9, b9)) {
                    return arrayList;
                }
                z9 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (c(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z9) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed ".concat(String.valueOf(x509Certificate)));
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: ".concat(String.valueOf(arrayList)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qn) || !((qn) obj).f12886e.equals(this.f12886e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f12886e.hashCode();
    }

    public static int c() {
        int i6 = f12883d;
        int i9 = i6 % 5790322;
        f12883d = i6 + 1;
        if (i9 != 0) {
            return f12882c;
        }
        int id2 = (int) Thread.currentThread().getId();
        f12882c = id2;
        return id2;
    }
}
