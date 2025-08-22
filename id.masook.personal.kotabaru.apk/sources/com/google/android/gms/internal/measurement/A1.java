package com.google.android.gms.internal.measurement;

import A8.h;
import I7.i;
import I7.q;
import I8.C0109i;
import I8.l;
import I8.x;
import M4.C0143z;
import N6.s;
import R8.C0182s;
import U8.a;
import V2.n;
import android.content.Context;
import android.database.SQLException;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import b8.C0415c;
import c1.K;
import f3.C0939p;
import f8.C0952h;
import id.masook.personal.kotabaru.R;
import io.sentry.C1245q;
import io.sentry.F;
import java.io.EOFException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.c;
import kotlin.jvm.internal.k;
import n.C1424a;
import o8.C1511a;
import p.U0;
import p.h1;
import q8.C1618B;
import q8.C1627K;
import q8.C1628L;
import q8.C1632P;
import q8.C1634S;
import q8.C1649o;
import r8.C1679a;
import r8.C1683e;
import y.C1858j;
import y.C1860l;
import y1.C1868e;

public abstract class A1 {

    /* renamed from: a  reason: collision with root package name */
    public static h1 f13194a;

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0016, code lost:
        if (io.sentry.hints.b.class.isInstance(m(r2)) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean E(io.sentry.F r2) {
        /*
            java.lang.Object r0 = m(r2)
            java.lang.Class<io.sentry.hints.d> r1 = io.sentry.hints.d.class
            boolean r0 = r1.isInstance(r0)
            if (r0 != 0) goto L_0x0018
            java.lang.Object r0 = m(r2)
            java.lang.Class<io.sentry.hints.b> r1 = io.sentry.hints.b.class
            boolean r0 = r1.isInstance(r0)
            if (r0 == 0) goto L_0x0024
        L_0x0018:
            java.lang.Object r2 = m(r2)
            java.lang.Class<io.sentry.android.core.I> r0 = io.sentry.android.core.I.class
            boolean r2 = r0.isInstance(r2)
            if (r2 == 0) goto L_0x0026
        L_0x0024:
            r2 = 1
            goto L_0x0027
        L_0x0026:
            r2 = 0
        L_0x0027:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.A1.E(io.sentry.F):boolean");
    }

    public static final C1628L G(C1628L l5) {
        k.f(l5, "<this>");
        C1627K e9 = l5.e();
        C1632P p5 = l5.f22484g;
        e9.f22471g = new C1679a(p5.contentType(), p5.contentLength());
        return e9.a();
    }

    public static final void H(int i6, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i6);
        if (str != null) {
            sb.append(", message: ".concat(str));
        }
        throw new SQLException(sb.toString());
    }

    public static synchronized void I(h1 h1Var) {
        synchronized (A1.class) {
            if (f13194a == null) {
                f13194a = h1Var;
            } else {
                throw new IllegalStateException("init() already called");
            }
        }
    }

    public static final Object a(C0939p pVar, C0143z zVar) {
        if (pVar.i()) {
            Exception g5 = pVar.g();
            if (g5 != null) {
                throw g5;
            } else if (!pVar.f16173d) {
                return pVar.h();
            } else {
                throw new CancellationException("Task " + pVar + " was cancelled normally.");
            }
        } else {
            C0952h hVar = new C0952h(1, K.p(zVar));
            hVar.u();
            pVar.b(C1511a.f21360a, new C0182s(hVar));
            return hVar.t();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: I8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: I8.i} */
    /* JADX WARNING: type inference failed for: r9v1, types: [I8.i, java.lang.Object, I8.G] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(long r19, I8.C0109i r21, int r22, java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26) {
        /*
            r0 = r21
            r1 = r22
            r10 = r23
            r2 = r24
            r11 = r25
            r12 = r26
            java.lang.String r3 = "Failed requirement."
            if (r2 >= r11) goto L_0x01b2
            r4 = r2
        L_0x0011:
            if (r4 >= r11) goto L_0x0028
            java.lang.Object r5 = r10.get(r4)
            I8.l r5 = (I8.l) r5
            int r5 = r5.d()
            if (r5 < r1) goto L_0x0022
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0022:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r3)
            throw r0
        L_0x0028:
            java.lang.Object r3 = r23.get(r24)
            I8.l r3 = (I8.l) r3
            int r4 = r11 + -1
            java.lang.Object r4 = r10.get(r4)
            I8.l r4 = (I8.l) r4
            int r5 = r3.d()
            r13 = -1
            if (r1 != r5) goto L_0x0053
            java.lang.Object r3 = r12.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r2 = r2 + 1
            java.lang.Object r5 = r10.get(r2)
            I8.l r5 = (I8.l) r5
            r6 = r2
            r2 = r3
            r3 = r5
            goto L_0x0055
        L_0x0053:
            r6 = r2
            r2 = -1
        L_0x0055:
            byte r5 = r3.i(r1)
            byte r7 = r4.i(r1)
            r8 = 4
            r9 = 2
            if (r5 == r7) goto L_0x012a
            int r3 = r6 + 1
            r4 = 1
        L_0x0064:
            if (r3 >= r11) goto L_0x0083
            int r5 = r3 + -1
            java.lang.Object r5 = r10.get(r5)
            I8.l r5 = (I8.l) r5
            byte r5 = r5.i(r1)
            java.lang.Object r7 = r10.get(r3)
            I8.l r7 = (I8.l) r7
            byte r7 = r7.i(r1)
            if (r5 == r7) goto L_0x0080
            int r4 = r4 + 1
        L_0x0080:
            int r3 = r3 + 1
            goto L_0x0064
        L_0x0083:
            long r14 = r0.f2893b
            long r7 = (long) r8
            long r14 = r14 / r7
            long r14 = r14 + r19
            r16 = r7
            long r7 = (long) r9
            long r14 = r14 + r7
            int r3 = r4 * 2
            long r7 = (long) r3
            long r14 = r14 + r7
            r0.K0(r4)
            r0.K0(r2)
            r2 = r6
        L_0x0098:
            if (r2 >= r11) goto L_0x00bc
            java.lang.Object r3 = r10.get(r2)
            I8.l r3 = (I8.l) r3
            byte r3 = r3.i(r1)
            if (r2 == r6) goto L_0x00b4
            int r4 = r2 + -1
            java.lang.Object r4 = r10.get(r4)
            I8.l r4 = (I8.l) r4
            byte r4 = r4.i(r1)
            if (r3 == r4) goto L_0x00b9
        L_0x00b4:
            r3 = r3 & 255(0xff, float:3.57E-43)
            r0.K0(r3)
        L_0x00b9:
            int r2 = r2 + 1
            goto L_0x0098
        L_0x00bc:
            I8.i r9 = new I8.i
            r9.<init>()
            r7 = r6
        L_0x00c2:
            if (r7 >= r11) goto L_0x0124
            java.lang.Object r2 = r10.get(r7)
            I8.l r2 = (I8.l) r2
            byte r2 = r2.i(r1)
            int r3 = r7 + 1
            r4 = r3
        L_0x00d1:
            if (r4 >= r11) goto L_0x00e4
            java.lang.Object r5 = r10.get(r4)
            I8.l r5 = (I8.l) r5
            byte r5 = r5.i(r1)
            if (r2 == r5) goto L_0x00e1
            r8 = r4
            goto L_0x00e5
        L_0x00e1:
            int r4 = r4 + 1
            goto L_0x00d1
        L_0x00e4:
            r8 = r11
        L_0x00e5:
            if (r3 != r8) goto L_0x0106
            int r2 = r1 + 1
            java.lang.Object r3 = r10.get(r7)
            I8.l r3 = (I8.l) r3
            int r3 = r3.d()
            if (r2 != r3) goto L_0x0106
            java.lang.Object r2 = r12.get(r7)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.K0(r2)
            r18 = r8
            r13 = r9
            goto L_0x011f
        L_0x0106:
            long r2 = r9.f2893b
            long r2 = r2 / r16
            long r2 = r2 + r14
            int r3 = (int) r2
            int r3 = r3 * -1
            r0.K0(r3)
            int r5 = r1 + 1
            r2 = r14
            r4 = r9
            r6 = r23
            r18 = r8
            r13 = r9
            r9 = r26
            b(r2, r4, r5, r6, r7, r8, r9)
        L_0x011f:
            r9 = r13
            r7 = r18
            r13 = -1
            goto L_0x00c2
        L_0x0124:
            r13 = r9
            r0.O(r13)
            goto L_0x01b1
        L_0x012a:
            int r5 = r3.d()
            int r7 = r4.d()
            int r5 = java.lang.Math.min(r5, r7)
            r7 = 0
            r13 = r1
        L_0x0138:
            if (r13 >= r5) goto L_0x0149
            byte r14 = r3.i(r13)
            byte r15 = r4.i(r13)
            if (r14 != r15) goto L_0x0149
            int r7 = r7 + 1
            int r13 = r13 + 1
            goto L_0x0138
        L_0x0149:
            long r4 = r0.f2893b
            long r13 = (long) r8
            long r4 = r4 / r13
            long r4 = r4 + r19
            long r8 = (long) r9
            long r4 = r4 + r8
            long r8 = (long) r7
            long r4 = r4 + r8
            r8 = 1
            long r4 = r4 + r8
            int r8 = -r7
            r0.K0(r8)
            r0.K0(r2)
            int r7 = r7 + r1
        L_0x015e:
            if (r1 >= r7) goto L_0x016c
            byte r2 = r3.i(r1)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r0.K0(r2)
            int r1 = r1 + 1
            goto L_0x015e
        L_0x016c:
            int r1 = r6 + 1
            if (r1 != r11) goto L_0x0192
            java.lang.Object r1 = r10.get(r6)
            I8.l r1 = (I8.l) r1
            int r1 = r1.d()
            if (r7 != r1) goto L_0x018a
            java.lang.Object r1 = r12.get(r6)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.K0(r1)
            goto L_0x01b1
        L_0x018a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)
            throw r0
        L_0x0192:
            I8.i r9 = new I8.i
            r9.<init>()
            long r1 = r9.f2893b
            long r1 = r1 / r13
            long r1 = r1 + r4
            int r2 = (int) r1
            r1 = -1
            int r2 = r2 * -1
            r0.K0(r2)
            r1 = r4
            r3 = r9
            r4 = r7
            r5 = r23
            r7 = r25
            r8 = r26
            b(r1, r3, r4, r5, r6, r7, r8)
            r0.O(r9)
        L_0x01b1:
            return
        L_0x01b2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.A1.b(long, I8.i, int, java.util.ArrayList, int, int, java.util.ArrayList):void");
    }

    public static F e(Object obj) {
        F f9 = new F();
        f9.c(obj, "sentry:typeCheckHint");
        return f9;
    }

    public static final void g(Context context, C1618B b9) {
        InputStream openRawResource;
        k.f(context, "_context");
        if (Build.VERSION.SDK_INT <= 24) {
            try {
                openRawResource = context.getResources().openRawResource(R.raw.api_masook_id);
                k.e(openRawResource, "openRawResource(...)");
                KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
                instance.load((InputStream) null, (char[]) null);
                Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(openRawResource);
                openRawResource.close();
                instance.setCertificateEntry("ca", generateCertificate);
                TrustManagerFactory instance2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                instance2.init(instance);
                TrustManager[] trustManagers = instance2.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        k.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        SSLContext instance3 = SSLContext.getInstance("TLS");
                        instance3.init((KeyManager[]) null, trustManagers, (SecureRandom) null);
                        SSLSocketFactory socketFactory = instance3.getSocketFactory();
                        k.e(socketFactory, "getSocketFactory(...)");
                        if (socketFactory.equals(b9.f22404p)) {
                            boolean equals = x509TrustManager.equals(b9.f22405q);
                        }
                        b9.f22404p = socketFactory;
                        h hVar = h.f160a;
                        b9.f22410v = h.f160a.c(x509TrustManager);
                        b9.f22405q = x509TrustManager;
                        U0 u02 = new U0(C1649o.f22584g);
                        u02.e(C1634S.TLS_1_2);
                        C1649o a3 = u02.a();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a3);
                        arrayList.add(C1649o.f22585h);
                        arrayList.add(C1649o.f22586i);
                        arrayList.equals(b9.f22406r);
                        b9.f22406r = C1683e.k(arrayList);
                        return;
                    }
                }
                String arrays = Arrays.toString(trustManagers);
                throw new IllegalStateException("Unexpected default trust managers:" + arrays);
            } catch (Exception e9) {
                e9.printStackTrace();
                a.f5785a.getClass();
                C1868e.j(e9);
            } catch (Throwable th) {
                openRawResource.close();
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0018, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        android.support.v4.media.session.i.i(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(R0.a r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.k.f(r1, r0)
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.k.f(r2, r0)
            R0.c r1 = r1.C(r2)
            r1.e0()     // Catch:{ all -> 0x0016 }
            r2 = 0
            android.support.v4.media.session.i.i(r1, r2)
            return
        L_0x0016:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0018 }
        L_0x0018:
            r0 = move-exception
            android.support.v4.media.session.i.i(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.A1.h(R0.a, java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [y.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v0, types: [y.n, java.lang.Object] */
    public static C1860l j(C1858j jVar) {
        ? obj = new Object();
        obj.f24359c = new Object();
        C1860l lVar = new C1860l(obj);
        obj.f24358b = lVar;
        obj.f24357a = jVar.getClass();
        try {
            Object b9 = jVar.b(obj);
            if (b9 != null) {
                obj.f24357a = b9;
            }
        } catch (Exception e9) {
            lVar.f24363b.k(e9);
        }
        return lVar;
    }

    public static final Class k(C0415c cVar) {
        k.f(cVar, "<this>");
        Class a3 = ((c) cVar).a();
        k.d(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return a3;
    }

    public static final Class l(C0415c cVar) {
        k.f(cVar, "<this>");
        Class a3 = ((c) cVar).a();
        if (!a3.isPrimitive()) {
            return a3;
        }
        String name = a3.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                    return a3;
                }
                return Double.class;
            case 104431:
                if (!name.equals("int")) {
                    return a3;
                }
                return Integer.class;
            case 3039496:
                if (!name.equals("byte")) {
                    return a3;
                }
                return Byte.class;
            case 3052374:
                if (!name.equals("char")) {
                    return a3;
                }
                return Character.class;
            case 3327612:
                if (!name.equals("long")) {
                    return a3;
                }
                return Long.class;
            case 3625364:
                if (!name.equals("void")) {
                    return a3;
                }
                return Void.class;
            case 64711720:
                if (!name.equals("boolean")) {
                    return a3;
                }
                return Boolean.class;
            case 97526364:
                if (!name.equals("float")) {
                    return a3;
                }
                return Float.class;
            case 109413500:
                if (!name.equals("short")) {
                    return a3;
                }
                return Short.class;
            default:
                return a3;
        }
    }

    public static Object m(F f9) {
        C1245q a3 = f9.f18047c.a();
        try {
            Object obj = f9.f18045a.get("sentry:typeCheckHint");
            a3.close();
            return obj;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static boolean o(F f9, Class cls) {
        return cls.isInstance(m(f9));
    }

    public static boolean q(F f9) {
        return Boolean.TRUE.equals(f9.b(Boolean.class, "sentry:isFromHybridSdk"));
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [I8.i, java.lang.Object] */
    public static final boolean r(C0109i iVar) {
        long j;
        k.f(iVar, "<this>");
        try {
            ? obj = new Object();
            long j5 = iVar.f2893b;
            if (j5 > 64) {
                j = 64;
            } else {
                j = j5;
            }
            iVar.o(obj, 0, j);
            for (int i6 = 0; i6 < 16; i6++) {
                if (obj.p()) {
                    return true;
                }
                int B02 = obj.B0();
                if (Character.isISOControl(B02) && !Character.isWhitespace(B02)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static s s(String str, String str2, String str3, String str4, String str5) {
        s sVar = new s();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("lokasiId", str);
            bundle.putString("presensiId", str2);
            if (str3 != null) {
                bundle.putString("presensiManualId", str3);
            }
            bundle.putString("isManual", str4);
            bundle.putString("waktuScan", str5);
            sVar.V(bundle);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return sVar;
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [I8.i, java.lang.Object] */
    public static x t(l... lVarArr) {
        int i6;
        if (lVarArr.length == 0) {
            return new x(new l[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new i(lVarArr, false));
        q.N(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList2.add(-1);
        }
        int length = lVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            l lVar = lVarArr[i10];
            int i12 = i11 + 1;
            int size2 = arrayList.size();
            int size3 = arrayList.size();
            if (size2 < 0) {
                throw new IllegalArgumentException(A1.c.g(size2, "fromIndex (0) is greater than toIndex (", ")."));
            } else if (size2 <= size3) {
                int i13 = size2 - 1;
                int i14 = 0;
                while (true) {
                    if (i14 > i13) {
                        i6 = -(i14 + 1);
                        break;
                    }
                    i6 = (i14 + i13) >>> 1;
                    int b9 = O2.a.b((Comparable) arrayList.get(i6), lVar);
                    if (b9 >= 0) {
                        if (b9 <= 0) {
                            break;
                        }
                        i13 = i6 - 1;
                    } else {
                        i14 = i6 + 1;
                    }
                }
                arrayList2.set(i6, Integer.valueOf(i11));
                i10++;
                i11 = i12;
            } else {
                throw new IndexOutOfBoundsException("toIndex (" + size2 + ") is greater than size (" + size3 + ").");
            }
        }
        if (((l) arrayList.get(0)).d() > 0) {
            int i15 = 0;
            while (i15 < arrayList.size()) {
                l lVar2 = (l) arrayList.get(i15);
                int i16 = i15 + 1;
                int i17 = i16;
                while (i17 < arrayList.size()) {
                    l lVar3 = (l) arrayList.get(i17);
                    lVar3.getClass();
                    k.f(lVar2, "prefix");
                    if (!lVar3.l(0, lVar2, lVar2.d())) {
                        continue;
                        break;
                    } else if (lVar3.d() == lVar2.d()) {
                        throw new IllegalArgumentException(("duplicate option: " + lVar3).toString());
                    } else if (((Number) arrayList2.get(i17)).intValue() > ((Number) arrayList2.get(i15)).intValue()) {
                        arrayList.remove(i17);
                        ((Number) arrayList2.remove(i17)).intValue();
                    } else {
                        i17++;
                    }
                }
                i15 = i16;
            }
            ? obj = new Object();
            b(0, obj, 0, arrayList, 0, arrayList.size(), arrayList2);
            int i18 = (int) (obj.f2893b / ((long) 4));
            int[] iArr = new int[i18];
            for (int i19 = 0; i19 < i18; i19++) {
                iArr[i19] = obj.w0();
            }
            Object[] copyOf = Arrays.copyOf(lVarArr, lVarArr.length);
            k.e(copyOf, "copyOf(...)");
            return new x((l[]) copyOf, iArr);
        }
        throw new IllegalArgumentException("the empty byte string is not a supported option");
    }

    public boolean A() {
        return false;
    }

    public abstract void B(boolean z9);

    public abstract void C(boolean z9);

    public abstract void D(CharSequence charSequence);

    public C1424a F(n nVar) {
        return null;
    }

    public boolean c() {
        return false;
    }

    public abstract boolean d();

    public abstract void f(boolean z9);

    public abstract int i();

    public abstract Context n();

    public boolean p() {
        return false;
    }

    public abstract void u();

    public abstract void w(int i6);

    public abstract void x(Typeface typeface, boolean z9);

    public abstract boolean y(int i6, KeyEvent keyEvent);

    public boolean z(KeyEvent keyEvent) {
        return false;
    }

    public void v() {
    }
}
