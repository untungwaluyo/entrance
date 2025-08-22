package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.qc;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class pc extends qc.a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: r  reason: collision with root package name */
    private static int[] f12439r = {1838218881, -1876756632, -1783945526, 1417377377, 2009464059, -892838796, 1975607585, -666996991, -1043887951, 1645661754, 1497262788, 1405899437, 1891452359, 456173475, -1394173716, 332702125, 1671916244, -1144862822};

    /* renamed from: a  reason: collision with root package name */
    Socket f12440a;

    /* renamed from: b  reason: collision with root package name */
    final nr f12441b;

    /* renamed from: c  reason: collision with root package name */
    oe f12442c;

    /* renamed from: d  reason: collision with root package name */
    final ol f12443d;

    /* renamed from: e  reason: collision with root package name */
    Socket f12444e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f12445f;

    /* renamed from: g  reason: collision with root package name */
    qy f12446g;

    /* renamed from: h  reason: collision with root package name */
    ra f12447h;

    /* renamed from: i  reason: collision with root package name */
    oh f12448i;
    qc j;

    /* renamed from: k  reason: collision with root package name */
    public long f12449k = Long.MAX_VALUE;

    /* renamed from: l  reason: collision with root package name */
    public final List<Reference<pi>> f12450l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    public int f12451m = 1;

    /* renamed from: o  reason: collision with root package name */
    public int f12452o;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, byte r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 100
            byte[] r0 = $$a
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L_0x0017
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0025:
            int r3 = r3 + 1
            byte r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L_0x002e:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pc.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
    }

    public pc(nr nrVar, ol olVar) {
        this.f12441b = nrVar;
        this.f12443d = olVar;
    }

    public static void init$0() {
        $$a = new byte[]{37, 101, 105, 26};
        $$b = 1;
    }

    private static void p(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int i9;
        int[] iArr2;
        int[] iArr3 = iArr;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr3.length * 2)];
        int[] iArr4 = f12439r;
        int i10 = -1061859755;
        char c9 = 0;
        if (iArr4 != null) {
            int length = iArr4.length;
            int[] iArr5 = new int[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[c9] = Integer.valueOf(iArr4[i11]);
                    Object c10 = jf.c(i10);
                    if (c10 == null) {
                        int i12 = $$b;
                        byte b9 = (byte) (-i12);
                        c10 = jf.c(24 - TextUtils.indexOf("", ""), (char) (ViewConfiguration.getEdgeSlop() >> 16), KeyEvent.keyCodeFromString("") + 1178, 271452795, false, $$c((byte) (i12 - 1), b9, (byte) (b9 + 1)), new Class[]{Integer.TYPE});
                    }
                    iArr5[i11] = ((Integer) ((Method) c10).invoke((Object) null, objArr2)).intValue();
                    i11++;
                    i10 = -1061859755;
                    c9 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr4 = iArr5;
        }
        int length2 = iArr4.length;
        int[] iArr6 = new int[length2];
        int[] iArr7 = f12439r;
        if (iArr7 != null) {
            int length3 = iArr7.length;
            int[] iArr8 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr7[i13])};
                Object c11 = jf.c(-1061859755);
                if (c11 == null) {
                    int i14 = $$b;
                    iArr2 = iArr7;
                    byte b10 = (byte) (-i14);
                    i9 = length3;
                    c11 = jf.c(24 - Color.green(0), (char) (Process.myTid() >> 22), 1178 - ((Process.getThreadPriority(0) + 20) >> 6), 271452795, false, $$c((byte) (i14 - 1), b10, (byte) (b10 + 1)), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr7;
                    i9 = length3;
                }
                iArr8[i13] = ((Integer) ((Method) c11).invoke((Object) null, objArr3)).intValue();
                i13++;
                iArr7 = iArr2;
                length3 = i9;
            }
            iArr7 = iArr8;
        } else {
            int[] iArr9 = iArr7;
        }
        char c12 = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i15 = gzVar.f11767e;
            if (i15 < iArr3.length) {
                int i16 = iArr3[i15];
                int i17 = 16;
                char c13 = (char) (i16 >> 16);
                cArr[c12] = c13;
                char c14 = (char) i16;
                cArr[1] = c14;
                char c15 = (char) (iArr3[i15 + 1] >> 16);
                cArr[2] = c15;
                char c16 = (char) iArr3[i15 + 1];
                cArr[3] = c16;
                gzVar.f11765a = (c13 << 16) + c14;
                gzVar.f11766d = (c15 << 16) + c16;
                gz.c(iArr6);
                int i18 = 0;
                while (true) {
                    cls = Object.class;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = gzVar.f11765a ^ iArr6[i18];
                    gzVar.f11765a = i19;
                    int b11 = gz.b(i19);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = gzVar;
                    objArr4[2] = gzVar;
                    objArr4[1] = Integer.valueOf(b11);
                    objArr4[0] = gzVar;
                    Object c17 = jf.c(1049675146);
                    if (c17 == null) {
                        int i20 = $$b;
                        byte b12 = (byte) (-i20);
                        c17 = jf.c(View.MeasureSpec.makeMeasureSpec(0, 0) + 24, (char) (MotionEvent.axisFromString("") + 1), ((Process.getThreadPriority(0) + 20) >> 6) + 546, -301235804, false, $$c((byte) (i20 + 4), b12, (byte) (b12 + 1)), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c17).invoke((Object) null, objArr4)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i18++;
                    i17 = 16;
                }
                int i21 = gzVar.f11765a;
                int i22 = gzVar.f11766d;
                gzVar.f11765a = i22;
                gzVar.f11766d = i21;
                int i23 = i21 ^ iArr6[16];
                gzVar.f11766d = i23;
                int i24 = i22 ^ iArr6[17];
                gzVar.f11765a = i24;
                cArr[0] = (char) (i24 >>> 16);
                cArr[1] = (char) i24;
                cArr[2] = (char) (i23 >>> 16);
                cArr[3] = (char) i23;
                gz.c(iArr6);
                int i25 = gzVar.f11767e;
                cArr2[i25 * 2] = cArr[0];
                cArr2[(i25 * 2) + 1] = cArr[1];
                cArr2[(i25 * 2) + 2] = cArr[2];
                cArr2[(i25 * 2) + 3] = cArr[3];
                Object[] objArr5 = new Object[2];
                objArr5[1] = gzVar;
                objArr5[0] = gzVar;
                Object c18 = jf.c(727041434);
                if (c18 == null) {
                    byte b13 = (byte) (-$$b);
                    c18 = jf.c(Color.rgb(0, 0, 0) + 16777239, (char) (32492 - (ViewConfiguration.getScrollBarSize() >> 8)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 2042, -70352460, false, $$c((byte) $$a.length, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                }
                ((Method) c18).invoke((Object) null, objArr5);
                c12 = 0;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public final boolean a(nm nmVar, ol olVar) {
        Proxy.Type type;
        if (this.f12450l.size() >= this.f12451m || this.f12445f || !op.f12332d.a(this.f12443d.e(), nmVar)) {
            return false;
        }
        if (nmVar.d().i().equals(b().e().d().i())) {
            return true;
        }
        if (this.j == null || olVar == null || olVar.c().type() != (type = Proxy.Type.DIRECT) || this.f12443d.c().type() != type || !this.f12443d.d().equals(olVar.d()) || olVar.e().f() != qs.f12908b || !d(nmVar.d())) {
            return false;
        }
        try {
            nmVar.j().b(nmVar.d().i(), c().c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final ol b() {
        return this.f12443d;
    }

    public final boolean c(boolean z9) {
        int soTimeout;
        if (this.f12444e.isClosed() || this.f12444e.isInputShutdown() || this.f12444e.isOutputShutdown()) {
            return false;
        }
        qc qcVar = this.j;
        if (qcVar != null) {
            try {
                Object[] objArr = new Object[1];
                p(new int[]{-611559512, -1802342128, 1074679109, -1823419735, 574343940, 2123727430, 1890335157, -350483948}, 16 - View.MeasureSpec.getMode(0), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                p(new int[]{-2141549910, -487811340, 1255261660, -2117536916}, 7 - Process.getGidForName(""), objArr2);
                return qcVar.a(((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } else {
            if (z9) {
                try {
                    soTimeout = this.f12444e.getSoTimeout();
                    this.f12444e.setSoTimeout(1);
                    if (this.f12446g.a()) {
                        this.f12444e.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.f12444e.setSoTimeout(soTimeout);
                    return true;
                } catch (SocketTimeoutException unused) {
                } catch (IOException unused2) {
                    return false;
                } catch (Throwable th2) {
                    this.f12444e.setSoTimeout(soTimeout);
                    throw th2;
                }
            }
            return true;
        }
    }

    public final boolean d(oc ocVar) {
        if (ocVar.h() != this.f12443d.e().d().h()) {
            return false;
        }
        if (ocVar.i().equals(this.f12443d.e().d().i())) {
            return true;
        }
        if (this.f12442c != null) {
            qs qsVar = qs.f12908b;
            if (qs.e(ocVar.i(), (X509Certificate) this.f12442c.c().get(0))) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i6, int i9) {
        Socket socket;
        Proxy c9 = this.f12443d.c();
        nm e9 = this.f12443d.e();
        if (c9.type() == Proxy.Type.DIRECT || c9.type() == Proxy.Type.HTTP) {
            socket = e9.f11996d.createSocket();
        } else {
            socket = new Socket(c9);
        }
        this.f12440a = socket;
        this.f12443d.d();
        this.f12440a.setSoTimeout(i9);
        try {
            qp.f().b(this.f12440a, this.f12443d.d(), i6);
            try {
                this.f12446g = rl.c(rl.a(this.f12440a));
                this.f12447h = rl.a(rl.b(this.f12440a));
            } catch (NullPointerException e10) {
                if ("throw with null exception".equals(e10.getMessage())) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            StringBuilder sb = new StringBuilder("Failed to connect to ");
            sb.append(this.f12443d.d());
            ConnectException connectException = new ConnectException(sb.toString());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.f12443d.e().d().i());
        sb.append(":");
        sb.append(this.f12443d.e().d().h());
        sb.append(", proxy=");
        sb.append(this.f12443d.c());
        sb.append(" hostAddress=");
        sb.append(this.f12443d.d());
        sb.append(" cipherSuite=");
        oe oeVar = this.f12442c;
        if (oeVar != null) {
            obj = oeVar.f12158e;
        } else {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f12448i);
        sb.append('}');
        return sb.toString();
    }

    public final Socket d() {
        return this.f12444e;
    }

    public final void d(qa qaVar) {
        qaVar.e(pv.REFUSED_STREAM);
    }

    public final oe c() {
        return this.f12442c;
    }

    public final void a() {
        or.b(this.f12440a);
    }

    public final void e(int i6) {
        this.f12444e.setSoTimeout(0);
        qc.c cVar = new qc.c();
        Socket socket = this.f12444e;
        String i9 = this.f12443d.e().d().i();
        qy qyVar = this.f12446g;
        ra raVar = this.f12447h;
        cVar.f12820e = socket;
        cVar.f12818c = i9;
        cVar.f12816a = qyVar;
        cVar.f12819d = raVar;
        cVar.f12817b = this;
        cVar.f12823i = i6;
        qc qcVar = new qc(cVar);
        this.j = qcVar;
        qcVar.f12754l.c();
        qcVar.f12754l.d(qcVar.f12756n);
        int e9 = qcVar.f12756n.e();
        if (e9 != 65535) {
            qcVar.f12754l.a(0, (long) (e9 - 65535));
        }
        new Thread(qcVar.f12758p).start();
    }

    public final void e(qc qcVar) {
        synchronized (this.f12441b) {
            this.f12451m = qcVar.c();
        }
    }

    public final boolean e() {
        return this.j != null;
    }
}
