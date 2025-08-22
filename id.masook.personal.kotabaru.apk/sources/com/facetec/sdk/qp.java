package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class qp {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char f12889a;

    /* renamed from: b  reason: collision with root package name */
    private static char f12890b;

    /* renamed from: c  reason: collision with root package name */
    private static char f12891c;

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f12892d = Logger.getLogger(of.class.getName());

    /* renamed from: e  reason: collision with root package name */
    private static final qp f12893e;

    /* renamed from: g  reason: collision with root package name */
    private static char f12894g;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r5 = r5 * 4
            int r5 = r5 + 117
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L_0x0019
            r4 = r6
            r5 = r7
            r3 = 0
            goto L_0x0029
        L_0x0019:
            r3 = 0
        L_0x001a:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L_0x0025
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L_0x0025:
            byte r4 = r1[r6]
            int r3 = r3 + 1
        L_0x0029:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L_0x001a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qp.$$c(byte, int, int):java.lang.String");
    }

    static {
        qp qpVar;
        boolean z9 = true;
        init$0();
        g();
        if (h()) {
            qpVar = ql.c();
            if (qpVar == null && (qpVar = qj.b()) == null) {
                throw new NullPointerException("No platform found on Android");
            }
        } else {
            try {
                Object[] objArr = {"okhttp.platform"};
                Object[] objArr2 = new Object[1];
                j("≘䍕ꈢ୪壡緤?큕☂浮齋쵻庀⧦", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                j("㶏䘧쫩飼葃굞烙蜽긐耠", 10 - TextUtils.lastIndexOf("", '0', 0), objArr3);
                if (!"conscrypt".equals(cls.getMethod((String) objArr3[0], new Class[]{String.class}).invoke((Object) null, objArr))) {
                    z9 = "Conscrypt".equals(Security.getProviders()[0].getName());
                }
                if ((!z9 || (qpVar = qk.e()) == null) && (qpVar = qi.b()) == null && (qpVar = qm.a()) == null) {
                    qpVar = new qp();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        f12893e = qpVar;
    }

    public static qp f() {
        return f12893e;
    }

    public static void g() {
        f12890b = 24838;
        f12891c = 15811;
        f12889a = 11625;
        f12894g = 33551;
    }

    public static boolean h() {
        try {
            Object[] objArr = {"java.vm.name"};
            Object[] objArr2 = new Object[1];
            j("≘䍕ꈢ୪壡緤?큕☂浮齋쵻庀⧦", 16 - ((Process.getThreadPriority(0) + 20) >> 6), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            j("㶏䘧쫩飼葃굞烙蜽긐耠", View.getDefaultSize(0, 0) + 11, objArr3);
            return "Dalvik".equals(cls.getMethod((String) objArr3[0], new Class[]{String.class}).invoke((Object) null, objArr));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void init$0() {
        $$a = new byte[]{116, Framer.STDOUT_FRAME_PREFIX, -103, -123};
        $$b = 240;
    }

    private static void j(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = hiVar.f11810a;
            if (i10 < cArr.length) {
                cArr3[0] = cArr[i10];
                cArr3[i9] = cArr[i10 + i9];
                int i11 = 58224;
                int i12 = 0;
                while (i12 < 16) {
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    char[] cArr4 = cArr;
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) f12889a) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12894g);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[1] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int myPid = 96 - (Process.myPid() >> 22);
                            Class cls = Integer.TYPE;
                            c11 = jf.c(23 - Process.getGidForName(""), (char) (ExpandableListView.getPackedPositionType(0) + 636), myPid, -1963920977, false, "x", new Class[]{cls, cls, cls, cls});
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[1] = charValue;
                        char c12 = cArr3[0];
                        int i15 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f12890b) ^ -3091661611424409753L))));
                        int i16 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f12891c);
                        objArr3[2] = Integer.valueOf(i16);
                        objArr3[1] = Integer.valueOf(i15);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int blue = 96 - Color.blue(0);
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(View.MeasureSpec.getMode(0) + 24, (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 635), blue, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i11 -= 40503;
                        i9 = 1;
                        i12++;
                        cArr = cArr4;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                char[] cArr5 = cArr;
                int i17 = hiVar.f11810a;
                cArr2[i17] = cArr3[0];
                cArr2[i17 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    int lastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 25;
                    char c15 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 11926);
                    int touchSlop = 1971 - (ViewConfiguration.getTouchSlop() >> 8);
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(lastIndexOf, c15, touchSlop, 1924013808, false, $$c, new Class[]{cls3, cls3});
                }
                ((Method) c14).invoke((Object) null, objArr4);
                cArr = cArr5;
                i9 = 1;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public String a(SSLSocket sSLSocket) {
        return null;
    }

    public void b(SSLSocket sSLSocket) {
    }

    public boolean c(String str) {
        return true;
    }

    public void d(String str, Object obj) {
        if (obj == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
            str = sb.toString();
        }
        a(5, str, (Throwable) obj);
    }

    public Object e(String str) {
        if (f12892d.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public static List<String> c(List<oh> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            oh ohVar = list.get(i6);
            if (ohVar != oh.HTTP_1_0) {
                arrayList.add(ohVar.toString());
            }
        }
        return arrayList;
    }

    public void a(SSLSocketFactory sSLSocketFactory) {
    }

    public void b(SSLSocket sSLSocket, String str, List<oh> list) {
    }

    public void a(int i6, String str, Throwable th) {
        f12892d.log(i6 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void b(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        socket.connect(inetSocketAddress, i6);
    }

    public SSLContext d() {
        try {
            Object[] objArr = {"java.specification.version"};
            Object[] objArr2 = new Object[1];
            j("≘䍕ꈢ୪壡緤?큕☂浮齋쵻庀⧦", 16 - Gravity.getAbsoluteGravity(0, 0), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            j("㶏䘧쫩飼葃굞烙蜽긐耠", 11 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr3);
            if ("1.7".equals(cls.getMethod((String) objArr3[0], new Class[]{String.class}).invoke((Object) null, objArr))) {
                try {
                    return SSLContext.getInstance("TLSv1.2");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            try {
                return SSLContext.getInstance("TLS");
            } catch (NoSuchAlgorithmException e9) {
                throw new IllegalStateException("No TLS provider", e9);
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public qu b(X509TrustManager x509TrustManager) {
        return new qt(x509TrustManager.getAcceptedIssuers());
    }

    public qv c(X509TrustManager x509TrustManager) {
        return new qn(b(x509TrustManager));
    }
}
