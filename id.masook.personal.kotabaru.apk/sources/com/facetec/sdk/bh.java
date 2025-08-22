package com.facetec.sdk;

import A1.c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.C0473e;
import com.facetec.sdk.C0515z;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.au;
import com.facetec.sdk.fa;
import com.facetec.sdk.ok;
import com.facetec.sdk.qj;
import com.facetec.sdk.qw;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

final class bh {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: C  reason: collision with root package name */
    private static final int f10058C = 0;

    /* renamed from: D  reason: collision with root package name */
    private static final byte[] f10059D = null;

    /* renamed from: a  reason: collision with root package name */
    static FaceTecAuditTrailImagesToReturn f10060a = FaceTecAuditTrailImagesToReturn.ONE;

    /* renamed from: b  reason: collision with root package name */
    static String f10061b = null;

    /* renamed from: c  reason: collision with root package name */
    static int f10062c;

    /* renamed from: d  reason: collision with root package name */
    static String f10063d;

    /* renamed from: e  reason: collision with root package name */
    static FaceTecAuditTrailType f10064e = FaceTecAuditTrailType.HEIGHT_640;

    /* renamed from: f  reason: collision with root package name */
    private static String f10065f;

    /* renamed from: g  reason: collision with root package name */
    private static e f10066g = e.NEVER_VALIDATED;

    /* renamed from: h  reason: collision with root package name */
    private static String f10067h;

    /* renamed from: i  reason: collision with root package name */
    private static String f10068i;
    static JSONObject j = null;

    /* renamed from: k  reason: collision with root package name */
    private static boolean f10069k = false;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f10070l = false;

    /* renamed from: m  reason: collision with root package name */
    private static String f10071m = null;

    /* renamed from: n  reason: collision with root package name */
    private static Boolean f10072n = null;

    /* renamed from: o  reason: collision with root package name */
    private static b f10073o = b.NONE;

    /* renamed from: p  reason: collision with root package name */
    private static SharedPreferences f10074p;

    /* renamed from: q  reason: collision with root package name */
    private static char[] f10075q;

    /* renamed from: r  reason: collision with root package name */
    private static long f10076r;

    /* renamed from: s  reason: collision with root package name */
    private static /* synthetic */ boolean f10077s;

    /* renamed from: t  reason: collision with root package name */
    private static char[] f10078t;

    /* renamed from: u  reason: collision with root package name */
    private static int f10079u = 0;

    /* renamed from: v  reason: collision with root package name */
    private static int f10080v = 0;

    /* renamed from: w  reason: collision with root package name */
    private static long f10081w;
    private static int x = 1;

    /* renamed from: y  reason: collision with root package name */
    private static int f10082y;

    /* renamed from: com.facetec.sdk.bh$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10083a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10084b;

        /* renamed from: c  reason: collision with root package name */
        private static /* synthetic */ int[] f10085c;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|(2:23|24)|25|27|28|29|30|31|32|(3:33|34|36)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|(2:23|24)|25|27|28|29|30|31|32|(3:33|34|36)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0074 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0088 */
        static {
            /*
                com.facetec.sdk.cp$d[] r0 = com.facetec.sdk.cp.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10085c = r0
                r1 = 1
                com.facetec.sdk.cp$d r2 = com.facetec.sdk.cp.d.ERROR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10085c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.cp$d r3 = com.facetec.sdk.cp.d.FAILED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10085c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.cp$d r4 = com.facetec.sdk.cp.d.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.facetec.sdk.bh$e[] r3 = com.facetec.sdk.bh.e.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f10084b = r3
                com.facetec.sdk.bh$e r4 = com.facetec.sdk.bh.e.VALIDATED     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r3 = f10084b     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.facetec.sdk.bh$e r4 = com.facetec.sdk.bh.e.REJECTED     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = f10084b     // Catch:{ NoSuchFieldError -> 0x004d }
                com.facetec.sdk.bh$e r4 = com.facetec.sdk.bh.e.NETWORK_ERROR     // Catch:{ NoSuchFieldError -> 0x004d }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                r3 = 4
                int[] r4 = f10084b     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.facetec.sdk.bh$e r5 = com.facetec.sdk.bh.e.VERSION_DEPRECATED     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r4 = f10084b     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.facetec.sdk.bh$e r5 = com.facetec.sdk.bh.e.NEVER_VALIDATED     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r6 = 5
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                com.facetec.sdk.bh$b[] r4 = com.facetec.sdk.bh.b.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f10083a = r4
                com.facetec.sdk.bh$b r5 = com.facetec.sdk.bh.b.NETWORK     // Catch:{ NoSuchFieldError -> 0x0074 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0074 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                int[] r1 = f10083a     // Catch:{ NoSuchFieldError -> 0x007e }
                com.facetec.sdk.bh$b r4 = com.facetec.sdk.bh.b.LICENSE     // Catch:{ NoSuchFieldError -> 0x007e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x007e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x007e }
            L_0x007e:
                int[] r0 = f10083a     // Catch:{ NoSuchFieldError -> 0x0088 }
                com.facetec.sdk.bh$b r1 = com.facetec.sdk.bh.b.SESSION_TOKEN     // Catch:{ NoSuchFieldError -> 0x0088 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0088 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0088 }
            L_0x0088:
                int[] r0 = f10083a     // Catch:{ NoSuchFieldError -> 0x0092 }
                com.facetec.sdk.bh$b r1 = com.facetec.sdk.bh.b.NONE     // Catch:{ NoSuchFieldError -> 0x0092 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0092 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0092 }
            L_0x0092:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.AnonymousClass3.<clinit>():void");
        }
    }

    public enum b {
        NONE,
        NETWORK,
        LICENSE,
        SESSION_TOKEN
    }

    public enum e {
        NEVER_VALIDATED,
        VALIDATED,
        REJECTED,
        VERSION_DEPRECATED,
        NETWORK_ERROR
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$g(int r5, short r6, int r7) {
        /*
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r5 = 116 - r5
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = $$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L_0x0015
            r3 = r5
            r5 = r6
            r4 = 0
            goto L_0x0025
        L_0x0015:
            r3 = 0
        L_0x0016:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L_0x0023
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L_0x0023:
            byte r3 = r1[r7]
        L_0x0025:
            int r7 = r7 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.$$g(int, short, int):java.lang.String");
    }

    static {
        init$2();
        boolean z9 = true;
        init$1();
        init$0();
        o();
        f10082y = 1;
        f();
        g();
        TextUtils.lastIndexOf("", '0', 0, 0);
        KeyEvent.getMaxKeyCode();
        ViewConfiguration.getPressedStateDuration();
        int i6 = f10079u + 91;
        f10082y = i6 % 128;
        if (i6 % 2 == 0) {
            z9 = false;
        }
        f10077s = z9;
    }

    private static void F(int i6, int i9, char c9, Object[] objArr) {
        Class<Object> cls;
        int i10 = i9;
        gx gxVar = new gx();
        long[] jArr = new long[i10];
        gxVar.f11764b = 0;
        $11 = ($10 + 91) % 128;
        while (true) {
            int i11 = gxVar.f11764b;
            cls = Object.class;
            if (i11 >= i10) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(f10075q[i6 + i11])};
                Object c10 = jf.c(-1537301439);
                if (c10 == null) {
                    byte b9 = (byte) 0;
                    c10 = jf.c(Drawable.resolveOpacity(0, 0) + 24, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 855 - (ViewConfiguration.getScrollBarSize() >> 8), 1959125103, false, $$g((byte) ($$f & 41), b9, (byte) b9), new Class[]{Integer.TYPE});
                }
                Long l5 = (Long) ((Method) c10).invoke((Object) null, objArr2);
                l5.longValue();
                long j5 = (long) i11;
                long j9 = f10076r;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c9);
                objArr3[2] = Long.valueOf(j9);
                objArr3[1] = Long.valueOf(j5);
                objArr3[0] = l5;
                Object c11 = jf.c(-1648189374);
                if (c11 == null) {
                    byte length = (byte) $$c.length;
                    byte b10 = (byte) (length - 4);
                    String $$g = $$g(length, b10, (byte) b10);
                    Class cls2 = Long.TYPE;
                    c11 = jf.c(24 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1900 - View.MeasureSpec.getSize(0), 1297736812, false, $$g, new Class[]{cls2, cls2, cls2, Integer.TYPE});
                }
                jArr[i11] = ((Long) ((Method) c11).invoke((Object) null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[1] = gxVar;
                objArr4[0] = gxVar;
                Object c12 = jf.c(-16574455);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c12 = jf.c(Gravity.getAbsoluteGravity(0, 0) + 24, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 44502), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1662, 798514215, false, $$g(b11, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr = new char[i10];
        gxVar.f11764b = 0;
        $10 = ($11 + 7) % 128;
        while (true) {
            int i12 = gxVar.f11764b;
            if (i12 < i10) {
                cArr[i12] = (char) ((int) jArr[i12]);
                Object[] objArr5 = new Object[2];
                objArr5[1] = gxVar;
                objArr5[0] = gxVar;
                Object c13 = jf.c(-16574455);
                if (c13 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) b13;
                    c13 = jf.c(24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 44502), Color.argb(0, 0, 0, 0) + 1662, 798514215, false, $$g(b13, b14, (byte) b14), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr5);
            } else {
                objArr[0] = new String(cArr);
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        com.facetec.sdk.C0497q.d(r3, com.facetec.sdk.C0469c.f10366W, (java.lang.String) null, (java.lang.Throwable) null);
        d(r3, r7, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0047, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0023, code lost:
        if ((!b(r1)) != true) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if (b(r1) != false) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object a(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            java.lang.String r1 = (java.lang.String) r1
            r2 = 1
            r3 = r7[r2]
            android.content.Context r3 = (android.content.Context) r3
            r4 = 2
            r7 = r7[r4]
            com.facetec.sdk.FaceTecSDK$InitializeCallback r7 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r7
            int r5 = x
            int r5 = r5 + 21
            int r6 = r5 % 128
            f10080v = r6
            int r5 = r5 % r4
            r6 = 0
            if (r5 == 0) goto L_0x0026
            boolean r1 = b((java.lang.String) r1)
            r5 = 99
            int r5 = r5 / r0
            r1 = r1 ^ r2
            if (r1 == r2) goto L_0x003f
            goto L_0x002c
        L_0x0026:
            boolean r1 = b((java.lang.String) r1)
            if (r1 == 0) goto L_0x003f
        L_0x002c:
            g((android.content.Context) r3)
            a(r3, r7)
            int r7 = x
            int r7 = r7 + 35
            int r0 = r7 % 128
            f10080v = r0
            int r7 = r7 % r4
            if (r7 != 0) goto L_0x003e
            return r6
        L_0x003e:
            throw r6
        L_0x003f:
            com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_PUBLIC_KEY
            com.facetec.sdk.C0497q.d((android.content.Context) r3, (com.facetec.sdk.C0469c) r1, (java.lang.String) r6, (java.lang.Throwable) r6)
            d(r3, r7, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.a(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object b(int i6, int i9, int i10, Object[] objArr, int i11, int i12, int i13) {
        int i14 = ~i6;
        int i15 = ~(i14 | i11);
        int i16 = (~(i14 | (~i11) | i10)) | (~(i10 | i6 | i11));
        int i17 = (-67104753 * i16) + (i15 * -67104753) + (-1116082190 * i6) + ((-1250291696 * i10) - 490274816);
        int i18 = ~i10;
        int i19 = ~(i18 | i6);
        int i20 = (~(i11 | i6)) | (~(i18 | i11)) | i19;
        int i21 = (1859780608 * i9) + (1553727488 * i13) + (-1183186944 * i12) + (67104753 * i20) + i17;
        int i22 = (1466394737 * i9) + (1698977638 * i13) + i10 + i6 + i12;
        int i23 = i22 * i22;
        int i24 = i15 * -441;
        int i25 = i16 * -441;
        int i26 = i20 * 441;
        int i27 = i12 * -1787955639;
        int i28 = i13 * 552005654;
        int i29 = i9 * -2013897159;
        int i30 = i23 * -429457408;
        int i31 = i30 + i29 + i28 + i27 + i26 + i25 + i24 + (i6 * -1787955198) + ((i10 * -1787956080) - 1478154965);
        switch ((i31 * i31 * -402587648) + (925827072 * i23) + i21) {
            case 1:
                return b(objArr);
            case 2:
                return d(objArr);
            case 3:
                return c(objArr);
            case 4:
                return a(objArr);
            case 5:
                return j(objArr);
            case 6:
                return g(objArr);
            case 7:
                return i(objArr);
            case 8:
                String str = objArr[0];
                f10080v = (x + 99) % 128;
                if (f10066g == e.VALIDATED) {
                    x = (f10080v + 79) % 128;
                } else {
                    aw.d("***********************************************************************************************************************************");
                    StringBuilder sb = new StringBuilder("* WARNING: ");
                    sb.append(str);
                    sb.append(" called in incorrect and unsupported fashion. Any usage outside the following conditions will cause unpredictable and undesirable results: *");
                    aw.d(sb.toString());
                    StringBuilder sb2 = new StringBuilder("* 1. ");
                    sb2.append(str);
                    sb2.append(" MUST BE called after the successful initialization. Calling this API at any other time is not supported and will not function properly. *");
                    aw.d(sb2.toString());
                    StringBuilder sb3 = new StringBuilder("* 2. ");
                    sb3.append(str);
                    sb3.append(" CANNOT called when a FaceTecSession is already in progress.                                                  *");
                    aw.d(sb3.toString());
                    aw.d("***********************************************************************************************************************************");
                }
                return null;
            default:
                return e(objArr);
        }
    }

    public static boolean c() {
        int i6 = x + 45;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            return f10069k;
        }
        int i9 = 88 / 0;
        return f10069k;
    }

    public static boolean d() {
        int i6 = (x + 1) % 128;
        f10080v = i6;
        int i9 = i6 + 113;
        x = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0329  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object e(java.lang.Object[] r30) {
        /*
            r3 = 0
            r6 = 0
            r7 = 1
            r8 = 2
            int r9 = x
            int r9 = r9 + 99
            int r9 = r9 % 128
            f10080v = r9
            r9 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r9)
            r11 = 0
            r12 = 48
            java.lang.String r13 = ""
            if (r10 != 0) goto L_0x0049
            int r10 = android.text.TextUtils.lastIndexOf(r13, r12)
            int r14 = r10 + 25
            float r10 = android.util.TypedValue.complexToFloat(r6)
            r17 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r18 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            char r15 = (char) r10
            int r10 = android.text.TextUtils.getTrimmedLength(r13)
            int r10 = 617 - r10
            byte r0 = (byte) r6
            byte r1 = (byte) r0
            byte r9 = (byte) r1
            java.lang.Object[] r11 = new java.lang.Object[r7]
            A(r0, r1, r9, r11)
            r0 = r11[r6]
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19
            r20 = 0
            r16 = r10
            java.lang.Object r10 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)
        L_0x0049:
            java.lang.reflect.Field r10 = (java.lang.reflect.Field) r10
            r0 = 0
            long r9 = r10.getLong(r0)
            r14 = -1
            r1 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r11 = 4
            int r16 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r16 == 0) goto L_0x0169
            r14 = 1913(0x779, double:9.45E-321)
            long r9 = r9 + r14
            int r14 = android.graphics.Color.green(r6)
            int r14 = r14 + 22
            int r15 = android.text.TextUtils.indexOf(r13, r13, r6)
            int r15 = r15 + 18094
            char r15 = (char) r15
            int r16 = android.text.TextUtils.lastIndexOf(r13, r12, r6, r6)
            int r12 = -1 - r16
            java.lang.Object[] r2 = new java.lang.Object[r7]
            B(r14, r15, r12, r2)
            r2 = r2[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class r2 = java.lang.Class.forName(r2)
            int r12 = android.graphics.Color.red(r6)
            int r12 = 15 - r12
            int r14 = android.view.View.getDefaultSize(r6, r6)
            char r14 = (char) r14
            int r15 = android.text.TextUtils.getOffsetBefore(r13, r6)
            int r15 = 22 - r15
            java.lang.Object[] r5 = new java.lang.Object[r7]
            B(r12, r14, r15, r5)
            r5 = r5[r6]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class[] r12 = new java.lang.Class[r6]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r5, r12)
            java.lang.Object[] r5 = new java.lang.Object[r6]
            java.lang.Object r2 = r2.invoke(r0, r5)
            java.lang.Long r2 = (java.lang.Long) r2
            long r14 = r2.longValue()
            int r2 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r2 < 0) goto L_0x0169
            int r2 = x
            r5 = 49
            int r2 = r2 + r5
            int r2 = r2 % 128
            f10080v = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x00f0
            int r1 = android.text.TextUtils.getTrimmedLength(r13)
            int r21 = 24 - r1
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + r7
            char r1 = (char) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r3)
            int r2 = 616 - r2
            byte r3 = (byte) r6
            int r4 = r3 + 2
            byte r4 = (byte) r4
            int r9 = r4 + -2
            byte r9 = (byte) r9
            java.lang.Object[] r10 = new java.lang.Object[r7]
            A(r3, r4, r9, r10)
            r3 = r10[r6]
            r26 = r3
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r24 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r25 = 0
            r22 = r1
            r23 = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x00f0:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r2 = new java.lang.Object[r11]
            int[] r3 = new int[r7]
            r2[r7] = r3
            int[] r4 = new int[r7]
            r2[r8] = r4
            int[] r4 = new int[r7]
            r9 = 3
            r2[r9] = r4
            r10 = r1[r7]
            int[] r10 = (int[]) r10
            r10 = r10[r6]
            r12 = r1[r9]
            int[] r12 = (int[]) r12
            r9 = r12[r6]
            r1 = r1[r6]
            java.lang.String[] r1 = (java.lang.String[]) r1
            int[] r3 = (int[]) r3
            r3[r6] = r10
            int[] r4 = (int[]) r4
            r4[r6] = r9
            r2[r6] = r1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r3 = r1.freeMemory()
            int r1 = (int) r3
            int r3 = ~r1
            r4 = -868985366(0xffffffffcc3455ea, float:-4.7273896E7)
            r9 = r4 | r3
            int r9 = ~r9
            r10 = 536977429(0x2001a015, float:1.0979692E-19)
            r9 = r9 | r10
            int r9 = r9 * 98
            r10 = -744852161(0xffffffffd39a753f, float:-1.32678405E12)
            int r9 = r9 + r10
            r10 = -468343723(0xffffffffe415a455, float:-1.1041625E22)
            r3 = r3 | r10
            int r3 = ~r3
            r3 = r3 | r4
            r10 = 468343722(0x1bea5baa, float:3.877129E-22)
            r10 = r10 | r1
            int r10 = ~r10
            r3 = r3 | r10
            int r3 = r3 * -49
            int r3 = r3 + r9
            r1 = r1 | r4
            int r1 = ~r1
            r4 = -1005321152(0xffffffffc4140440, float:-592.0664)
            r1 = r1 | r4
            r4 = 2084804557(0x7c4397cd, float:4.062307E36)
            int r1 = android.support.v4.media.session.h.k(r1, r5, r3, r4)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = r2[r8]
            int[] r3 = (int[]) r3
            r3[r6] = r1
        L_0x0166:
            r1 = 3
            goto L_0x02b0
        L_0x0169:
            r2 = 3
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x01cb }
            r2 = 2084804557(0x7c4397cd, float:4.062307E36)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x01cb }
            r5[r8] = r2     // Catch:{ all -> 0x01cb }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x01cb }
            r5[r7] = r2     // Catch:{ all -> 0x01cb }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x01cb }
            r5[r6] = r2     // Catch:{ all -> 0x01cb }
            r2 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x01cb }
            if (r2 != 0) goto L_0x01ce
            int r2 = android.view.View.resolveSizeAndState(r6, r6, r6)     // Catch:{ all -> 0x01cb }
            int r23 = r2 + 24
            int r2 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x01cb }
            r9 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r9 = r9 - r2
            char r2 = (char) r9     // Catch:{ all -> 0x01cb }
            int r9 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x01cb }
            int r9 = r9 + 617
            byte r10 = (byte) r6     // Catch:{ all -> 0x01cb }
            int r12 = r10 + 2
            byte r12 = (byte) r12     // Catch:{ all -> 0x01cb }
            int r14 = r12 + -2
            byte r14 = (byte) r14     // Catch:{ all -> 0x01cb }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x01cb }
            A(r10, r12, r14, r15)     // Catch:{ all -> 0x01cb }
            r10 = r15[r6]     // Catch:{ all -> 0x01cb }
            r28 = r10
            java.lang.String r28 = (java.lang.String) r28     // Catch:{ all -> 0x01cb }
            r10 = 3
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x01cb }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01cb }
            r12[r6] = r10     // Catch:{ all -> 0x01cb }
            r12[r7] = r10     // Catch:{ all -> 0x01cb }
            r12[r8] = r10     // Catch:{ all -> 0x01cb }
            r26 = 89278354(0x5524792, float:9.887298E-36)
            r27 = 0
            r24 = r2
            r25 = r9
            r29 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x01cb }
            goto L_0x01ce
        L_0x01cb:
            r0 = move-exception
            goto L_0x03db
        L_0x01ce:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x01cb }
            java.lang.Object r2 = r2.invoke(r0, r5)     // Catch:{ all -> 0x01cb }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x01cb }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x0211
            int r1 = android.text.TextUtils.getTrimmedLength(r13)
            int r23 = 24 - r1
            int r1 = android.view.View.combineMeasuredStates(r6, r6)
            char r1 = (char) r1
            float r5 = android.view.ViewConfiguration.getScrollFriction()
            r26 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r27 = 0
            r9 = 0
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            int r5 = 618 - r5
            byte r9 = (byte) r6
            int r10 = r9 + 2
            byte r10 = (byte) r10
            int r12 = r10 + -2
            byte r12 = (byte) r12
            java.lang.Object[] r14 = new java.lang.Object[r7]
            A(r9, r10, r12, r14)
            r9 = r14[r6]
            r28 = r9
            java.lang.String r28 = (java.lang.String) r28
            r29 = 0
            r24 = r1
            r25 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)
        L_0x0211:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r1.set(r0, r2)
            r1 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r13, r1, r6, r6)     // Catch:{ Exception -> 0x03d5 }
            int r5 = r5 + 23
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x03d5 }
            int r1 = r1 >> 16
            int r1 = 18094 - r1
            char r1 = (char) r1     // Catch:{ Exception -> 0x03d5 }
            int r9 = android.os.Process.myTid()     // Catch:{ Exception -> 0x03d5 }
            int r9 = r9 >> 22
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x03d5 }
            B(r5, r1, r9, r10)     // Catch:{ Exception -> 0x03d5 }
            r1 = r10[r6]     // Catch:{ Exception -> 0x03d5 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x03d5 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x03d5 }
            int r5 = android.text.TextUtils.getOffsetAfter(r13, r6)     // Catch:{ Exception -> 0x03d5 }
            int r5 = r5 + 15
            int r9 = android.os.Process.getThreadPriority(r6)     // Catch:{ Exception -> 0x03d5 }
            int r9 = r9 + 20
            int r9 = r9 >> 6
            char r9 = (char) r9     // Catch:{ Exception -> 0x03d5 }
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x03d5 }
            int r10 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            int r3 = 23 - r10
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x03d5 }
            B(r5, r9, r3, r4)     // Catch:{ Exception -> 0x03d5 }
            r3 = r4[r6]     // Catch:{ Exception -> 0x03d5 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x03d5 }
            java.lang.Class[] r4 = new java.lang.Class[r6]     // Catch:{ Exception -> 0x03d5 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r4)     // Catch:{ Exception -> 0x03d5 }
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x03d5 }
            java.lang.Object r1 = r1.invoke(r0, r3)     // Catch:{ Exception -> 0x03d5 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x03d5 }
            long r3 = r1.longValue()     // Catch:{ Exception -> 0x03d5 }
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r3 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x02a9
            r4 = 48
            int r3 = android.text.TextUtils.indexOf(r13, r4)
            int r21 = r3 + 25
            int r3 = android.view.View.MeasureSpec.getSize(r6)
            char r3 = (char) r3
            int r4 = android.graphics.Color.green(r6)
            int r4 = 617 - r4
            byte r5 = (byte) r6
            byte r9 = (byte) r5
            byte r10 = (byte) r9
            java.lang.Object[] r12 = new java.lang.Object[r7]
            A(r5, r9, r10, r12)
            r5 = r12[r6]
            r26 = r5
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r24 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r25 = 0
            r22 = r3
            r23 = r4
            java.lang.Object r3 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x02a9:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r3.set(r0, r1)
            goto L_0x0166
        L_0x02b0:
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r1 = r3[r6]
            r3 = r2[r7]
            int[] r3 = (int[]) r3
            r3 = r3[r6]
            if (r3 != r1) goto L_0x0329
            int r1 = x
            int r1 = r1 + 75
            int r1 = r1 % 128
            f10080v = r1
            java.lang.Object[] r1 = new java.lang.Object[r11]
            int[] r3 = new int[r7]
            r1[r7] = r3
            int[] r4 = new int[r7]
            r1[r8] = r4
            int[] r4 = new int[r7]
            r5 = 3
            r1[r5] = r4
            r9 = r2[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r6]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r6]
            r5 = r2[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r6]
            r2 = r2[r6]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r3 = (int[]) r3
            r3[r6] = r7
            int[] r4 = (int[]) r4
            r4[r6] = r5
            r1[r6] = r2
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = -856236025(0xffffffffccf6e007, float:-1.29433656E8)
            r5 = r4 | r2
            int r5 = ~r5
            r7 = 481093063(0x1cace5c7, float:1.1441401E-21)
            r10 = r3 | r7
            int r10 = ~r10
            r5 = r5 | r10
            r10 = 333(0x14d, float:4.67E-43)
            int r5 = r5 * 333
            r11 = 968774991(0x39be554f, float:3.6303184E-4)
            int r5 = r5 + r11
            r3 = r3 | r4
            int r3 = ~r3
            r2 = r2 | r7
            int r2 = ~r2
            r2 = r2 | r3
            int r2 = android.support.v4.media.session.h.k(r2, r10, r5, r9)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r1 = r1[r8]
            int[] r1 = (int[]) r1
            r1[r6] = r2
            return r0
        L_0x0329:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = r2[r6]
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 == 0) goto L_0x0352
            r5 = 0
        L_0x0335:
            int r9 = r4.length
            if (r5 >= r9) goto L_0x0352
            int r9 = x
            int r9 = r9 + 97
            int r10 = r9 % 128
            f10080v = r10
            int r9 = r9 % r8
            if (r9 == 0) goto L_0x034b
            r9 = r4[r5]
            r1.add(r9)
            int r5 = r5 + 107
            goto L_0x0335
        L_0x034b:
            r9 = r4[r5]
            r1.add(r9)
            int r5 = r5 + r7
            goto L_0x0335
        L_0x0352:
            int[] r1 = new int[r3]
            int r4 = r3 + -1
            r1[r4] = r7
            int r3 = r3 * r4
            int r3 = r3 % r8
            int r3 = r3 - r7
            r1 = r1[r3]
            android.widget.Toast r1 = android.widget.Toast.makeText(r0, r1, r7)
            r1.show()
            java.lang.Object[] r1 = new java.lang.Object[r11]
            int[] r3 = new int[r7]
            r1[r7] = r3
            int[] r4 = new int[r7]
            r1[r8] = r4
            int[] r4 = new int[r7]
            r5 = 3
            r1[r5] = r4
            r9 = r2[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r6]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r6]
            r5 = r2[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r6]
            r2 = r2[r6]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r3 = (int[]) r3
            r3[r6] = r7
            int[] r4 = (int[]) r4
            r4[r6] = r5
            r1[r6] = r2
            long r2 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r2
            r2 = 701011504(0x29c89630, float:8.9078376E-14)
            r2 = r2 | r3
            int r2 = ~r2
            r4 = 636317583(0x25ed6f8f, float:4.1188541E-16)
            r2 = r2 | r4
            r5 = 672(0x2a0, float:9.42E-43)
            int r2 = r2 * 672
            r5 = -541682433(0xffffffffdfb694ff, float:-2.6312842E19)
            int r2 = r2 + r5
            int r5 = ~r3
            r7 = -701011505(0xffffffffd63769cf, float:-5.0416268E13)
            r7 = r7 | r5
            int r7 = ~r7
            r3 = r3 | r4
            int r3 = ~r3
            r3 = r3 | r7
            int r3 = r3 * -672
            int r3 = r3 + r2
            r2 = -636317584(0xffffffffda129070, float:-1.03135393E16)
            r2 = r2 | r5
            int r2 = ~r2
            r4 = 69560719(0x425698f, float:1.9444127E-36)
            r2 = r2 | r4
            r4 = 672(0x2a0, float:9.42E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r9)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r1 = r1[r8]
            int[] r1 = (int[]) r1
            r1[r6] = r2
            return r0
        L_0x03d5:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x03db:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03e2
            throw r1
        L_0x03e2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.e(java.lang.Object[]):java.lang.Object");
    }

    private static boolean f(Context context) {
        f10080v = (x + 13) % 128;
        if (!context.getPackageManager().hasSystemFeature("org.chromium.arc") && !context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management")) {
            return false;
        }
        int i6 = x + 61;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        f10080v = (x + 33) % 128;
        byte[] c9 = C0473e.c(objArr[0]);
        Object[] objArr2 = new Object[1];
        F(View.MeasureSpec.getMode(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20, (char) KeyEvent.getDeadChar(0, 0), objArr2);
        String substring = bk.c(c9, ((String) objArr2[0]).intern()).substring(0, 16);
        int i6 = x + 55;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            return substring;
        }
        throw null;
    }

    public static int h(Context context) {
        int i6 = f10080v + 15;
        x = i6 % 128;
        int i9 = i6 % 2;
        return j(context).getInt(as.f9802U, 0);
    }

    private static synchronized boolean i(Context context) {
        boolean booleanValue;
        boolean z9;
        synchronized (bh.class) {
            try {
                if (f10072n == null) {
                    f10080v = (x + 5) % 128;
                    if (m()) {
                        f10080v = (x + 89) % 128;
                        if (m(context) && !f(context)) {
                            z9 = true;
                            f10072n = Boolean.valueOf(z9);
                        }
                    }
                    z9 = false;
                    f10072n = Boolean.valueOf(z9);
                }
                booleanValue = f10072n.booleanValue();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return booleanValue;
    }

    public static void init$0() {
        $$a = new byte[]{26, -31, -75, -9};
        $$b = 137;
    }

    public static void init$1() {
        $$d = new byte[]{30, 46, 82, 10, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -53, 8, 64, -10, 0};
        $$e = 117;
    }

    public static void init$2() {
        $$c = new byte[]{6, Framer.STDIN_FRAME_PREFIX, 105, -37};
        $$f = 95;
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        boolean z9 = false;
        Context context = objArr[0];
        FaceTecSDK.InitializeCallback initializeCallback = objArr[1];
        au.c cVar = objArr[2];
        String str = objArr[3];
        int i6 = f10080v;
        x = (i6 + 35) % 128;
        if (cVar != null) {
            int i9 = i6 + 13;
            x = i9 % 128;
            if (i9 % 2 == 0) {
                boolean z10 = cVar.f9863b;
                throw null;
            } else if (!cVar.f9863b) {
                C0497q.d(context, C0469c.INIT_FAIL_DEVICE_KEY_REJECTED, (String) null, (Throwable) null);
                f10066g = e.REJECTED;
                x = (f10080v + 41) % 128;
            } else if (!cVar.f9864d) {
                C0497q.d(context, C0469c.INIT_FINISH, (String) null, (Throwable) null);
                f10066g = e.VALIDATED;
                z9 = true;
            } else {
                C0497q.d(context, C0469c.INIT_FAIL_VERSION_DEPRECATED, (String) null, (Throwable) null);
                f10066g = e.VERSION_DEPRECATED;
            }
        } else {
            C0497q.d(context, C0469c.INIT_FAIL_NETWORK_ERROR, str, (Throwable) null);
            f10066g = e.NETWORK_ERROR;
        }
        d(context, initializeCallback, z9);
        return null;
    }

    private static String k(Context context) {
        return (String) b(-123404414, qw.AnonymousClass1.c(), 123404420, new Object[]{context}, bw.d(), C0503t.c(), C0503t.c());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l() {
        int i6 = x + 67;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            cp.c(new Object[0], -82657233, pd.e(), pp.a(), pd.e(), pd.e(), 82657233);
            int i9 = x + 25;
            f10080v = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
            return;
        }
        cp.c(new Object[0], -82657233, pd.e(), pp.a(), pd.e(), pd.e(), 82657233);
        throw null;
    }

    private static boolean m() {
        if (Build.CPU_ABI.toLowerCase().startsWith("arm")) {
            x = (f10080v + 45) % 128;
            return true;
        }
        x = (f10080v + 63) % 128;
        return false;
    }

    private static void n(Context context) {
        f10080v = (x + 25) % 128;
        SharedPreferences.Editor edit = j(context).edit();
        edit.putInt(as.f9802U, h(context) + 1);
        edit.apply();
        int i6 = f10080v + 29;
        x = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public static void o() {
        byte[] bArr = new byte[1868];
        System.arraycopy("qéÛ8\u0004û\u0007ù\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u000bô\fô\u0001\u0004\u0001ú\ró\u0001\u0004\u0002ù\u0005ÿü\u0001\u0004\u0003ø\ró\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0001\u0005\u0000ú\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0001\u0005\u0005õ\u0001\u0005\u0006ô\ró\u0001\u0005\u0007ó\u0005ÿü\u0001\u0004\u0003ø\u0005\u0001ú\u0001\u0006ýü\u0001\u0006þû\u0005\u0002ù\u0001\u0006ÿú\u0001\u0006\u0000ù\u0001\u0006\u0001ø\u0001\u0006\u0002÷\u0001\u0006\u0003ö\u0001\u0006\u0004õ\u0001\u0006\u0005ô\u0001\u0006\u0006ó\u0001\u0005\u0000ú\ró\u0005\u0004÷\u0005\u0005ö\u0001\u0006ýü\u0001\u0007üü\ró\u0001\u0007ýû\u0001\u0007þú\u0001\u0007ÿù\u0001\u0007\u0000ø\u0005\u0006õ\u0005\u0007ô\u0001\u0007\u0001÷\u0001\u0007\u0002ö\u0005\bó\u0001\u0007\u0003õ\ró\u0001\u0007\u0004ô\u0005ÿü\u0001\u0004\u0003ø\ró\u0006þü\u0001\u0006ýü\u0001\u0007\u0005ó\ró\u0001\bûü\u0001\u0007\u0002ö\u0005\bó\u0001\büû\u0006ÿû\u0006ÿû\u0006\u0000ú\u0005\bó\u0001\býú\u0006\u0001ù\u0001\u0006þû\u0006ÿû\u0006ÿû\u0006\u0002ø\u0001\bþù\u0006\u0003÷\u0005\bó\u0001\bþù\u0006\u0001ù\u0001\u0006þû\u0001\bÿø\u0006\u0004ö\u0006\u0005õ\u0006\u0000ú\u0001\b\u0000÷\u0006ÿû\u0006\u0000ú\u0001\b\u0001ö\u0001\b\u0002õ\u0001\b\u0003ô\u0001\b\u0004ó\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0006\u0007ó\u0001\túü\u0005\bó\u0001\u000bô\u0001\bÿø\u0007ýü\u0007þû\u0006\u0000ú\u0001\b\u0000÷\u0007ÿú\u0001\tûû\u0001\tüú\u0001\týù\u0001\u0006\u0006ó\u0001\u0005\u0000ú\ró\u0007\u0000ù\u0001\u0006ýü\u0001\u0007üü\u0001\bÿø\u0007\u0001ø\u0007\u0002÷\u0007þû\u0006\u0000ú\u0001\b\u0000÷\u0007ÿú\u0001\tþø\u0001\tÿ÷\u0001\t\u0000ö\u0001\t\u0000ö\u0001\t\u0001õ\u0007\u0004õ\u0001\t\u0002ô\u0007\u0005ô\u0001\t\u0002ô\u0001\t\u0003ó\u0007ù\u0001\nùü\u0005\u0005ö\u0001\nùü\u0001\núû\u0007ù\u0001\nûú\u0005\u0005ö\u0001\nû÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð÷\u0015ëÍGÿõ\u0003Â'\u0000ôûï\rö\u000bþè\u0000ôû\rö\u000eýúûÊ5\fÿ\u0006ñ\t\u0006º\u0015,ÿ\u0006ñ\u0013üþ\u000fÜ\u0011\u0002\bö\u0006þé\u0013\fø\fÿ\u0006í\b\u0005\u0005÷\u0015ëÍ>õ\rùÇ\u0015%ù\u0011á\u0012\f\u0004ð\tõ\u0002\u0004û\u0005\u0005ö\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\ró\u0005\u0004÷\u0007ù\u0001\u000bô\u0001\fó\büü\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\ró\u0006þü\u0001\u000bô\u0001\u0004\u0002ù\fô\u0001\u0004\u0003ø\u0005\u0006õ\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\ró\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\büü\ró\u0005\u0004÷\u0005\u0002ù\u0005\u0006õ\u0001\u0005\u0000ú\u0001\u0005\u0001ù\u0005\bó\u0001\u0005\u0002ø\ró\u0005\u0004÷\u0005\u0005ö\u0001\u000bô\u0001\u0005\u0002ø\ró\u0001\u0005\u0003÷\u0001\u0005\u0001ù\u0005\bó\u0001\u0004\u0002ù\u0006\u0003÷\u0005\bó\u0001\u0005\u0004ö\u0006\u0001ù\u0001\u0004\u0002ù\u0001\u0005\u0005õ\býû\bþú\u0001\u0005\u0006ô\u0006ÿû\u0006\u0000ú\u0001\u0005\u0007ó\u0001\u0006ýü\u0001\u0006þû\u0001\u0006þû\u0001\u0006ÿú\bÿù\u0006\u0005õ\u0006\u0000ú\u0001\u0006\u0000ù\u0006ÿû\u0006\u0000ú\u0001\u0006\u0001ø\u0001\u0006\u0002÷\u0001\u0006\u0003ö\u0001\u0006\u0004õ\b\u0001÷\b\u0002ö\u0005\u0006õ\u0001\u0006\u0005ô\u0001\u0005\u0001ù\u0005\bó\b\u0003õ\u0005\bó\u0001\u0005\u0002ø\u0001\u0006\u0006ó\u0007ù\u0001\u0007üü\u0005\u0005ö\u0001\u0007üü\u0001\u0007ýû\b\u0004ô\u0001\u0007þú\b\u0005ó\u0001\u0007þ\u0004û\tûü\u0005\u0002ù\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0006\u0003÷\u0005\bó\u0001\b÷\u0006\u0001ù\u0001\tö\u0001\nõ\tüû\týú\u0006\u0000ú\u0001\u000bô\u0007ÿú\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0006\u0001ù\u0006\u0007ó\u0001\u0004\u0002ù\u0005\bó\u0001\tö\u0001\u0004\u0003ø\tþù\týú\u0006\u0000ú\u0001\u0004\u0004÷\u0007ÿú\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0001\u0004\u0007ô\u0001\u0004\u0007ô\u0001\u0004\bó\u0007ù\u0001\u0005þü\u0005\u0005ö\u0001\u0005þ\u0004û\ró\u0005\u0002ù\u0005\u0006õ\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\u0001\u000bô\u0001\fó\tÿø\u0001\u0004ÿü\u0001\u0004\u0000û\t\u0000÷\u0001\u0004\u0001ú\t\u0001ö\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u000bô\t\u0002õ\u0001\u0004\u0002ù\u0001\u0004\u0005ö\t\u0003ô\u0006\u0000ú\u0005\bó\u0001\u0004\u0006õ\u0006\u0001ù\u0001\u0004\u0003ø\u0001\u0004\u0007ô\t\u0004ó\bþú\u0001\u0004\bó\u0007ÿú\u0001\u0005þü\u0001\u0005ÿû\u0001\u0005\u0000ú\u0001\u0005\u0000ú\u0001\u0005\u0001ù\núü\u0007\u0002÷\nûû\u0001\u0005\u0002ø\u0006ÿû\u0006\u0000ú\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0001\u0005\u0005õ\u0001\u0005\u0005÷\u0015ëÍ>õ\rùÇ\u0014-\u0000ýùü\rû\u000b\u0007ò\u0004û\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0002ù\ró\u0001\u0004\u0003ø\ró\u0001\u0004\u0004÷\ró\u0001\u0004\u0005ö\u0005\bó\nüú\u0001\u0004\u0006õ\nýù\u0001\u0004\u0007ô\u0005\bó\u0001\u0004\bó\u0001\u0005þü\u0005\bó\u0001\u0005ÿû\u0001\u0005þü\u0005\bó\u0001\u0005\u0000ú\t\u0003ô\u0006\u0002ø\u0001\u0005\u0001ù\u0006\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\nþø\u0007\u0002÷\nÿ÷\u0006\u0005õ\u0006\u0000ú\u0001\u0005\u0004ö\u0007ÿú\u0001\u0005\u0005õ\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0005\u0007ó\u0001\u0005\u0003÷\n\u0000ö\n\u0001õ\bþú\u0001\u0005\u0004ö\u0007ÿú\u0001\u0006ýü\u0001\u0006þû\u0001\u0006ÿú\u0001\u0004\u0002ù\u0001\tö\u0001\nõ\u0001\u000bô\n\u0002ô\u0005\bó\u0001\u0006\u0000ù\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0006\u0001ø\u0007ù\u0001\u0006\u0002÷\u0005\u0005ö\u0001\u0006\u0002÷\u0001\u0006\u0003ö\n\u0003ó\u0001\u0006\u0004õ\u000bùü\u0001\u0006\u0004\rö\u000eýúûÊA\u0004»\u001e#\u0000\u0001õ\rþ\u000fÙ\u0014\b\u0005Þ#\u0000\u0001õ\rþ\u000fà\u0014\nóü\u0003÷\u0015ëÍ>õ\rùÇ&\u0014\nóü\u0003\u0012ý\u0000ó\t\u0006à\u0014\nóü\u0003÷\u0015ëÍ>õ\rùÇ\u00132\u0000ò\r\u0002õ\u0006ÿ×-\u0000ý\u0003\u0004û\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\u0001\u000bô\u0006\u0007ó\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0002ù\u0005\bó\u0001\u0004\u0003ø\u0006ÿû\u000búû\u0001\u0004\u0004÷\u0006\u0001ù\u0001\u0004\u0003ø\u0001\u0004\u0005ö\u000bûú\bþú\u0001\u0004\u0006õ\u0007ÿú\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0001\u0005ú\u000büù\u0001\u0005\u0000ú\u0001\u0007ø\u0001\b÷\u0001\u0005\u0001ù\u000býø\bþú\u0001\u0005\u0002ø\u0007ÿú\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0001\u0005\u0005õ\u0001\u0005ÿû\u0006\u0001ù\u0006\u0007ó\u0001\u0005\u0006ô\u0005\bó\u0001\u0004\u0003ø\u0001\u0005\u0007ó\u000bþ÷\u0001\u0006ýü\u000bÿö\u0001\u0006ýü\u0001\u0006þû\u000b\u0000õ\u0001\u0006ÿú\u0007\u0005ô\u0001\u0006ÿ".getBytes("ISO-8859-1"), 0, bArr, 0, 1868);
        f10059D = bArr;
        f10058C = 70;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void p(Context context) {
        x = (f10080v + 17) % 128;
        n(context);
        f10080v = (x + 61) % 128;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r(Context context) {
        f10080v = (x + 17) % 128;
        if (i(context)) {
            int i6 = x + 7;
            f10080v = i6 % 128;
            if (i6 % 2 == 0) {
                try {
                    cp.a(context);
                } catch (Exception unused) {
                }
            } else {
                cp.a(context);
                throw null;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void s(Context context) {
        int i6 = x + 79;
        f10080v = i6 % 128;
        int i9 = i6 % 2;
        ah.a(context);
        if (i9 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t(Context context) {
        x = (f10080v + 77) % 128;
        n(context);
        int i6 = x + 109;
        f10080v = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void A(int r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 + 97
            byte[] r0 = $$a
            int r9 = r9 * 4
            int r9 = 3 - r9
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r8 = r7
            r3 = r0
            r5 = 0
            r0 = r9
            goto L_0x002e
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r9 = r9 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            byte r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L_0x002e:
            int r9 = -r9
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.A(int, int, int, java.lang.Object[]):void");
    }

    private static void B(int i6, char c9, int i9, Object[] objArr) {
        Class<Object> cls;
        int i10 = i6;
        gx gxVar = new gx();
        long[] jArr = new long[i10];
        gxVar.f11764b = 0;
        while (true) {
            int i11 = gxVar.f11764b;
            cls = Object.class;
            if (i11 >= i10) {
                break;
            }
            $11 = ($10 + 97) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(f10078t[i9 + i11])};
                Object c10 = jf.c(-1537301439);
                if (c10 == null) {
                    byte b9 = (byte) 0;
                    c10 = jf.c(24 - View.getDefaultSize(0, 0), (char) View.combineMeasuredStates(0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 854, 1959125103, false, $$g((byte) ($$f & 41), b9, (byte) b9), new Class[]{Integer.TYPE});
                }
                Long l5 = (Long) ((Method) c10).invoke((Object) null, objArr2);
                l5.longValue();
                long j5 = (long) i11;
                long j9 = f10081w;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c9);
                objArr3[2] = Long.valueOf(j9);
                objArr3[1] = Long.valueOf(j5);
                objArr3[0] = l5;
                Object c11 = jf.c(-1648189374);
                if (c11 == null) {
                    int rgb = -16775316 - Color.rgb(0, 0, 0);
                    byte length = (byte) $$c.length;
                    byte b10 = (byte) (length - 4);
                    String $$g = $$g(length, b10, (byte) b10);
                    Class cls2 = Long.TYPE;
                    c11 = jf.c(TextUtils.getOffsetAfter("", 0) + 23, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), rgb, 1297736812, false, $$g, new Class[]{cls2, cls2, cls2, Integer.TYPE});
                }
                jArr[i11] = ((Long) ((Method) c11).invoke((Object) null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[1] = gxVar;
                objArr4[0] = gxVar;
                Object c12 = jf.c(-16574455);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c12 = jf.c(25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (44502 - Color.red(0)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1662, 798514215, false, $$g(b11, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr = new char[i10];
        gxVar.f11764b = 0;
        while (true) {
            int i12 = gxVar.f11764b;
            if (i12 < i10) {
                $10 = ($11 + 7) % 128;
                cArr[i12] = (char) ((int) jArr[i12]);
                Object[] objArr5 = new Object[2];
                objArr5[1] = gxVar;
                objArr5[0] = gxVar;
                Object c13 = jf.c(-16574455);
                if (c13 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) b13;
                    c13 = jf.c((ViewConfiguration.getDoubleTapTimeout() >> 16) + 24, (char) (44502 - View.resolveSizeAndState(0, 0, 0)), 1662 - Drawable.resolveOpacity(0, 0), 798514215, false, $$g(b13, b14, (byte) b14), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr5);
            } else {
                objArr[0] = new String(cArr);
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void E(byte r7, int r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = 100 - r8
            int r9 = r9 * 20
            int r9 = 21 - r9
            int r7 = r7 * 20
            int r7 = r7 + 4
            byte[] r0 = $$d
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r4 = 0
            r3 = r0
            r0 = r8
            r8 = r7
            goto L_0x002d
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L_0x0026
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0026:
            byte r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L_0x002d:
            int r7 = -r7
            int r8 = r8 + 1
            int r0 = r0 + r7
            int r7 = r0 + 3
            r0 = r3
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.E(byte, int, short, java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0304  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r27) {
        /*
            r4 = 0
            r5 = 3
            r6 = 1
            r7 = 2
            r8 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r8)
            r10 = 46014(0xb3be, float:6.448E-41)
            r11 = 0
            r12 = 23
            if (r9 != 0) goto L_0x0047
            int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r9 = r9 >> 24
            int r13 = r9 + 23
            float r9 = android.media.AudioTrack.getMinVolume()
            r16 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r17 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = r10 - r9
            char r14 = (char) r9
            int r9 = android.view.View.combineMeasuredStates(r4, r4)
            int r15 = 901 - r9
            byte r9 = (byte) r4
            int r0 = r9 + 3
            byte r0 = (byte) r0
            int r1 = r0 + -3
            byte r1 = (byte) r1
            java.lang.Object[] r2 = new java.lang.Object[r6]
            A(r9, r0, r1, r2)
            r0 = r2[r4]
            r18 = r0
            java.lang.String r18 = (java.lang.String) r18
            r19 = 0
            java.lang.Object r9 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)
        L_0x0047:
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            r0 = 0
            long r1 = r9.getLong(r0)
            r13 = -1
            r9 = 1708790370(0x65da1262, float:1.28726875E23)
            r15 = 4
            java.lang.String r8 = ""
            r17 = 0
            int r19 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r19 == 0) goto L_0x0160
            int r13 = f10080v
            int r13 = r13 + 11
            int r13 = r13 % 128
            x = r13
            r13 = 1880(0x758, double:9.29E-321)
            long r1 = r1 + r13
            int r13 = android.os.Process.getThreadPriority(r4)
            int r13 = r13 + 20
            int r13 = r13 >> 6
            int r13 = 22 - r13
            int r14 = android.view.KeyEvent.keyCodeFromString(r8)
            int r14 = 18094 - r14
            char r14 = (char) r14
            int r19 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r11 = r19 >> 16
            java.lang.Object[] r3 = new java.lang.Object[r6]
            B(r13, r14, r11, r3)
            r3 = r3[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Class r3 = java.lang.Class.forName(r3)
            int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r11 = r11 + 15
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r13 = r13 >> 16
            char r13 = (char) r13
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r14 = r14 >> 16
            int r14 = 22 - r14
            java.lang.Object[] r5 = new java.lang.Object[r6]
            B(r11, r13, r14, r5)
            r5 = r5[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class[] r11 = new java.lang.Class[r4]
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r5, r11)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.Object r3 = r3.invoke(r0, r5)
            java.lang.Long r3 = (java.lang.Long) r3
            long r13 = r3.longValue()
            int r3 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r3 < 0) goto L_0x0160
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r9)
            if (r1 != 0) goto L_0x00fc
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r20 = r1 + 23
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r1 = r1 + r10
            char r1 = (char) r1
            int r2 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r2 = 901 - r2
            byte r3 = (byte) r4
            int r5 = r3 + 2
            byte r5 = (byte) r5
            int r8 = r5 + -2
            byte r8 = (byte) r8
            java.lang.Object[] r9 = new java.lang.Object[r6]
            A(r3, r5, r8, r9)
            r3 = r9[r4]
            r25 = r3
            java.lang.String r25 = (java.lang.String) r25
            r26 = 0
            r23 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r24 = 0
            r21 = r1
            r22 = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
        L_0x00fc:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r2 = new java.lang.Object[r15]
            int[] r3 = new int[r6]
            r2[r6] = r3
            int[] r3 = new int[r6]
            r2[r7] = r3
            int[] r5 = new int[r6]
            r8 = 3
            r2[r8] = r5
            r9 = r1[r8]
            int[] r9 = (int[]) r9
            r8 = r9[r4]
            r9 = r1[r7]
            int[] r9 = (int[]) r9
            r9 = r9[r4]
            r1 = r1[r4]
            java.lang.String[] r1 = (java.lang.String[]) r1
            int[] r5 = (int[]) r5
            r5[r4] = r8
            int[] r3 = (int[]) r3
            r3[r4] = r9
            r2[r4] = r1
            long r8 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r8
            int r1 = ~r1
            r3 = -101517138(0xfffffffff9f2f8ae, float:-1.5769746E35)
            r3 = r3 | r1
            r5 = 494(0x1ee, float:6.92E-43)
            int r3 = r3 * 494
            r8 = -2107415563(0xffffffff826363f5, float:-1.6706012E-37)
            int r3 = r3 + r8
            r8 = -120444762(0xfffffffff8d228a6, float:-3.4100212E34)
            r1 = r1 | r8
            int r1 = ~r1
            r8 = 291690632(0x1162d888, float:1.789498E-28)
            r1 = r1 | r8
            r8 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
            int r1 = android.support.v4.media.session.h.k(r1, r5, r3, r8)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = r2[r6]
            int[] r3 = (int[]) r3
            r3[r4] = r1
            goto L_0x0291
        L_0x0160:
            r1 = 1763832420(0x6921f264, float:1.2236357E25)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x01a2 }
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ all -> 0x01a2 }
            r2[r4] = r1     // Catch:{ all -> 0x01a2 }
            r1 = -1014050091(0xffffffffc38ed2d5, float:-285.64713)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x01a2 }
            if (r1 != 0) goto L_0x01a5
            float r1 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x01a2 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r20 = 23 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r17)     // Catch:{ all -> 0x01a2 }
            char r1 = (char) r1     // Catch:{ all -> 0x01a2 }
            float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x01a2 }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r3 = 879 - r5
            java.lang.Class[] r5 = new java.lang.Class[r6]     // Catch:{ all -> 0x01a2 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01a2 }
            r5[r4] = r11     // Catch:{ all -> 0x01a2 }
            r23 = 320182011(0x131596fb, float:1.8880883E-27)
            r24 = 0
            r25 = 0
            r21 = r1
            r22 = r3
            r26 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x01a2 }
            goto L_0x01a5
        L_0x01a2:
            r0 = move-exception
            goto L_0x03fd
        L_0x01a5:
            java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1     // Catch:{ all -> 0x01a2 }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ all -> 0x01a2 }
            java.lang.Object[] r2 = com.facetec.sdk.ea.AnonymousClass5.d$596e44df(r1)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r9)
            if (r1 != 0) goto L_0x01e8
            int r1 = android.text.TextUtils.getCapsMode(r8, r4, r4)
            int r20 = r1 + 23
            int r1 = android.view.View.combineMeasuredStates(r4, r4)
            int r1 = r1 + r10
            char r1 = (char) r1
            int r3 = android.view.KeyEvent.normalizeMetaState(r4)
            int r3 = 901 - r3
            byte r5 = (byte) r4
            int r9 = r5 + 2
            byte r9 = (byte) r9
            int r10 = r9 + -2
            byte r10 = (byte) r10
            java.lang.Object[] r11 = new java.lang.Object[r6]
            A(r5, r9, r10, r11)
            r5 = r11[r4]
            r25 = r5
            java.lang.String r25 = (java.lang.String) r25
            r26 = 0
            r23 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r24 = 0
            r21 = r1
            r22 = r3
            java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
        L_0x01e8:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r1.set(r0, r2)
            int r1 = android.graphics.Color.red(r4)     // Catch:{ Exception -> 0x03f7 }
            int r1 = 22 - r1
            float r3 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ Exception -> 0x03f7 }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + 18094
            char r3 = (char) r3     // Catch:{ Exception -> 0x03f7 }
            int r5 = android.graphics.Color.blue(r4)     // Catch:{ Exception -> 0x03f7 }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x03f7 }
            B(r1, r3, r5, r9)     // Catch:{ Exception -> 0x03f7 }
            r1 = r9[r4]     // Catch:{ Exception -> 0x03f7 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x03f7 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x03f7 }
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r17)     // Catch:{ Exception -> 0x03f7 }
            int r3 = r3 + 15
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x03f7 }
            int r5 = r5 >> 16
            char r5 = (char) r5     // Catch:{ Exception -> 0x03f7 }
            int r9 = android.view.View.MeasureSpec.getSize(r4)     // Catch:{ Exception -> 0x03f7 }
            int r9 = 22 - r9
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x03f7 }
            B(r3, r5, r9, r10)     // Catch:{ Exception -> 0x03f7 }
            r3 = r10[r4]     // Catch:{ Exception -> 0x03f7 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x03f7 }
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ Exception -> 0x03f7 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r5)     // Catch:{ Exception -> 0x03f7 }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x03f7 }
            java.lang.Object r1 = r1.invoke(r0, r3)     // Catch:{ Exception -> 0x03f7 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x03f7 }
            long r9 = r1.longValue()     // Catch:{ Exception -> 0x03f7 }
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            r3 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x0284
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            int r20 = 23 - r3
            long r9 = android.os.SystemClock.uptimeMillis()
            r3 = 46015(0xb3bf, float:6.4481E-41)
            r23 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r24 = 0
            int r5 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            int r3 = r3 - r5
            char r3 = (char) r3
            r5 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r8, r5)
            int r5 = r5 + 902
            byte r8 = (byte) r4
            r9 = 3
            int r10 = r8 + 3
            byte r10 = (byte) r10
            int r11 = r10 + -3
            byte r9 = (byte) r11
            java.lang.Object[] r11 = new java.lang.Object[r6]
            A(r8, r10, r9, r11)
            r8 = r11[r4]
            r25 = r8
            java.lang.String r25 = (java.lang.String) r25
            r26 = 0
            r21 = r3
            r22 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
        L_0x0284:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r3.set(r0, r1)
            int r1 = f10080v
            int r1 = r1 + 39
            int r1 = r1 % 128
            x = r1
        L_0x0291:
            r1 = r2[r7]
            int[] r1 = (int[]) r1
            r1 = r1[r4]
            r3 = 3
            r5 = r2[r3]
            int[] r5 = (int[]) r5
            r3 = r5[r4]
            if (r3 != r1) goto L_0x0304
            int r1 = x
            int r1 = r1 + 33
            int r1 = r1 % 128
            f10080v = r1
            java.lang.Object[] r1 = new java.lang.Object[r15]
            int[] r3 = new int[r6]
            r1[r6] = r3
            int[] r3 = new int[r6]
            r1[r7] = r3
            int[] r5 = new int[r6]
            r8 = 3
            r1[r8] = r5
            r9 = r2[r6]
            int[] r9 = (int[]) r9
            r9 = r9[r4]
            r8 = r2[r8]
            int[] r8 = (int[]) r8
            r8 = r8[r4]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r4]
            r2 = r2[r4]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r5 = (int[]) r5
            r5[r4] = r8
            int[] r3 = (int[]) r3
            r3[r4] = r7
            r1[r4] = r2
            int r2 = java.lang.Thread.activeCount()
            r3 = -723026983(0xffffffffd4e77bd9, float:-7.9537221E12)
            r5 = r3 | r2
            int r5 = ~r5
            r7 = -1006358447(0xffffffffc4043051, float:-528.75494)
            r5 = r5 | r7
            r7 = 501(0x1f5, float:7.02E-43)
            int r5 = r5 * 501
            r8 = 468978580(0x1bf40b94, float:4.0373896E-22)
            int r5 = r5 + r8
            int r2 = ~r2
            r2 = r2 | r3
            int r2 = ~r2
            int r2 = android.support.v4.media.session.h.k(r2, r7, r5, r9)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r1 = r1[r6]
            int[] r1 = (int[]) r1
            r1[r4] = r2
            return r0
        L_0x0304:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r8 = r2[r4]
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 == 0) goto L_0x032d
            r9 = 0
        L_0x0310:
            int r10 = r8.length
            if (r9 >= r10) goto L_0x032d
            int r10 = f10080v
            int r10 = r10 + 87
            int r11 = r10 % 128
            x = r11
            int r10 = r10 % r7
            if (r10 != 0) goto L_0x0326
            r10 = r8[r9]
            r5.add(r10)
            int r9 = r9 + 68
            goto L_0x0310
        L_0x0326:
            r10 = r8[r9]
            r5.add(r10)
            int r9 = r9 + r6
            goto L_0x0310
        L_0x032d:
            r1 = r1 ^ r3
            long r8 = (long) r1
            r10 = 8768696375014588416(0x79b0aae500000000, double:1.4772974687302798E278)
            long r8 = r8 ^ r10
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch:{ all -> 0x03ee }
            r10 = 2041621223(0x79b0aae7, double:1.008694908E-314)
            java.lang.Long r3 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x03ee }
            r1[r6] = r3     // Catch:{ all -> 0x03ee }
            java.lang.Long r3 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x03ee }
            r1[r4] = r3     // Catch:{ all -> 0x03ee }
            byte[] r3 = $$d     // Catch:{ all -> 0x03ee }
            byte r5 = r3[r12]     // Catch:{ all -> 0x03ee }
            byte r8 = (byte) r5     // Catch:{ all -> 0x03ee }
            r9 = 9
            byte r10 = r3[r9]     // Catch:{ all -> 0x03ee }
            byte r9 = (byte) r10     // Catch:{ all -> 0x03ee }
            byte r5 = (byte) r5     // Catch:{ all -> 0x03ee }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x03ee }
            E(r8, r9, r5, r10)     // Catch:{ all -> 0x03ee }
            r5 = r10[r4]     // Catch:{ all -> 0x03ee }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x03ee }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x03ee }
            r8 = 9
            byte r8 = r3[r8]     // Catch:{ all -> 0x03ee }
            byte r9 = (byte) r8     // Catch:{ all -> 0x03ee }
            byte r3 = r3[r12]     // Catch:{ all -> 0x03ee }
            byte r3 = (byte) r3     // Catch:{ all -> 0x03ee }
            byte r8 = (byte) r8     // Catch:{ all -> 0x03ee }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x03ee }
            E(r9, r3, r8, r10)     // Catch:{ all -> 0x03ee }
            r3 = r10[r4]     // Catch:{ all -> 0x03ee }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x03ee }
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x03ee }
            java.lang.Class r9 = java.lang.Long.TYPE     // Catch:{ all -> 0x03ee }
            r8[r4] = r9     // Catch:{ all -> 0x03ee }
            r8[r6] = r9     // Catch:{ all -> 0x03ee }
            java.lang.reflect.Method r3 = r5.getMethod(r3, r8)     // Catch:{ all -> 0x03ee }
            r3.invoke(r0, r1)     // Catch:{ all -> 0x03ee }
            java.lang.Object[] r1 = new java.lang.Object[r15]
            int[] r3 = new int[r6]
            r1[r6] = r3
            int[] r3 = new int[r6]
            r1[r7] = r3
            int[] r5 = new int[r6]
            r8 = 3
            r1[r8] = r5
            r9 = r2[r6]
            int[] r9 = (int[]) r9
            r9 = r9[r4]
            r8 = r2[r8]
            int[] r8 = (int[]) r8
            r8 = r8[r4]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r4]
            r2 = r2[r4]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r5 = (int[]) r5
            r5[r4] = r8
            int[] r3 = (int[]) r3
            r3[r4] = r7
            r1[r4] = r2
            int r2 = java.lang.Thread.activeCount()
            int r3 = ~r2
            r5 = -23070729(0xfffffffffe9ff7f7, float:-1.0631738E38)
            r5 = r5 | r3
            int r5 = r5 * -369
            r7 = -570188802(0xffffffffde039bfe, float:-2.37086318E18)
            int r5 = r5 + r7
            r7 = -444949937(0xffffffffe57a9a4f, float:-7.396488E22)
            r7 = r7 | r3
            int r7 = ~r7
            r8 = -191114553(0xfffffffff49bd2c7, float:-9.876478E31)
            r7 = r7 | r8
            int r7 = r7 * -369
            int r7 = r7 + r5
            r5 = 444949936(0x1a8565b0, float:5.5171796E-23)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = -468020665(0xffffffffe41a9247, float:-1.1405356E22)
            r2 = r2 | r5
            r5 = -168043825(0xfffffffff5fbdacf, float:-6.3852758E32)
            r3 = r3 | r5
            int r3 = ~r3
            r2 = r2 | r3
            r3 = 369(0x171, float:5.17E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r7, r9)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r1 = r1[r6]
            int[] r1 = (int[]) r1
            r1[r4] = r2
            return r0
        L_0x03ee:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03f6
            throw r1
        L_0x03f6:
            throw r0
        L_0x03f7:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x03fd:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0404
            throw r1
        L_0x0404:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.c(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x002c, code lost:
        if (b(r1) == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0033, code lost:
        if (b(r1) == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0041, code lost:
        g(r2);
        d(r2, r5, r8, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0047, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            java.lang.String r1 = (java.lang.String) r1
            r2 = 1
            r2 = r8[r2]
            android.content.Context r2 = (android.content.Context) r2
            r3 = 2
            r4 = r8[r3]
            com.facetec.sdk.FaceTecSDK$InitializeCallback r4 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r4
            r5 = 3
            r5 = r8[r5]
            java.lang.String r5 = (java.lang.String) r5
            r6 = 4
            r8 = r8[r6]
            java.lang.String r8 = (java.lang.String) r8
            int r6 = x
            int r6 = r6 + 51
            int r7 = r6 % 128
            f10080v = r7
            int r6 = r6 % r3
            r3 = 0
            if (r6 == 0) goto L_0x002f
            boolean r1 = b((java.lang.String) r1)
            r6 = 22
            int r6 = r6 / r0
            if (r1 != 0) goto L_0x0041
            goto L_0x0035
        L_0x002f:
            boolean r1 = b((java.lang.String) r1)
            if (r1 != 0) goto L_0x0041
        L_0x0035:
            int r8 = f10080v
            int r8 = r8 + 55
            int r8 = r8 % 128
            x = r8
            d(r2, r4, r0)
            return r3
        L_0x0041:
            g((android.content.Context) r2)
            d(r2, r5, r8, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.d(java.lang.Object[]):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static void k() {
        int a3 = fm.a();
        int g5 = ok.AnonymousClass2.g();
        int c9 = qw.AnonymousClass1.c();
        b(18409925, qj.e.b(), -18409922, new Object[0], a3, g5, c9);
    }

    private static void l(Context context) {
        x = (f10080v + 123) % 128;
        try {
            if (C0473e.a(context) == C0473e.C0002e.New) {
                String str = (String) b(1474343280, fm.a(), -1474343273, new Object[]{context}, fm.a(), oo.o(), bw.d());
                f10068i = str;
                f10065f = str;
                int i6 = x + 9;
                f10080v = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
                return;
            }
            String str2 = (String) b(-123404414, qw.AnonymousClass1.c(), 123404420, new Object[]{context}, bw.d(), C0503t.c(), C0503t.c());
            f10065f = str2;
            f10068i = UUID.nameUUIDFromBytes(str2.getBytes()).toString();
        } catch (Exception e9) {
            C0497q.d(context, C0469c.UNEXPECTED_NULL, e9.getMessage(), (Throwable) e9);
            String e10 = ba.e(15, 0);
            f10068i = e10;
            f10065f = e10;
        }
    }

    private static String o(Context context) {
        return (String) b(1474343280, fm.a(), -1474343273, new Object[]{context}, fm.a(), oo.o(), bw.d());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void p() {
        x = (f10080v + 75) % 128;
        au.b();
        ch.d();
        f10080v = (x + 49) % 128;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void z(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 + 1
            int r6 = 118 - r6
            int r7 = 1664 - r7
            byte[] r0 = f10059D
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0012
            r6 = r8
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002b
        L_0x0012:
            r3 = 0
        L_0x0013:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0024:
            byte r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L_0x002b:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L_0x0013
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.z(byte, short, int, java.lang.Object[]):void");
    }

    private static boolean m(Context context) {
        if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.front")) {
            x = (f10080v + 1) % 128;
            if (!Build.MODEL.equals("Lenovo YT3-850F")) {
                ag.k();
                x = (f10080v + 123) % 128;
                return false;
            }
        }
        return true;
    }

    public static void f() {
        f10078t = new char[]{61645, 10219, 24218, 30117, 44135, 49928, 64062, 4765, 18827, 24750, 38680, 52796, 58681, 7626, 13542, 27566, 33361, 47446, 53282, 2248, 16379, 22170, 46695, 24903, 6193, 13065, 60117, 34218, 48272, 21583, 3887, 9746, 53748, 34997, 41863, 23418, 29273};
        f10081w = -2931492655734824661L;
    }

    public static void h() {
        f10080v = (x + 109) % 128;
        aw.d("***********************************************************************************************************************************");
        aw.d("* WARNING: You are using DEVELOPMENT-ONLY Keys. *");
        aw.d("* Development Keys should only be used while you are familiarizing yourself with Device SDK functionality or if you do not yet have a commercial agreement with FaceTec. *");
        aw.d("* This Key IS NOT supported for Production Environments. *");
        aw.d("* If you have a commercial agreement with FaceTec, you should be using Production SDK Encryption Keys, even if you are still Developing your Application. *");
        aw.d("* Please use initializeInProductionMode if you are deploying this for use in a Real App with Real Users. *");
        aw.d("* Please review https://dev.facetec.com/keys#key-types *");
        aw.d("***********************************************************************************************************************************");
        int i6 = x + 89;
        f10080v = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public static void g() {
        int i6 = f10080v + 47;
        x = i6 % 128;
        char[] cArr = {46693, 41263, 39061, 61535, 60270, 49796, 14962, 5377, 3211, 25710, 24374, 46814, 44633, 39205, 61612, 59427, 49946, 15022, 4709, 3367};
        if (i6 % 2 != 0) {
            f10075q = cArr;
            f10076r = -9042378451271442091L;
            return;
        }
        f10075q = cArr;
        f10076r = -9042378451271442091L;
        throw null;
    }

    /* JADX WARNING: type inference failed for: r13v8 */
    /* JADX WARNING: type inference failed for: r13v19 */
    /* JADX WARNING: type inference failed for: r13v21 */
    /* JADX WARNING: type inference failed for: r13v29 */
    /* JADX WARNING: type inference failed for: r13v30 */
    /* JADX WARNING: type inference failed for: r13v32 */
    /* JADX WARNING: type inference failed for: r13v48 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x015a, code lost:
        r1.d(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x028e, code lost:
        r0 = 13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02ba, code lost:
        r1.d(r9);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02cf A[Catch:{ all -> 0x02c5, all -> 0x02c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02d0 A[Catch:{ all -> 0x02c5, all -> 0x02c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x047c A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0489 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x021a A[Catch:{ all -> 0x020f, all -> 0x020a }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x021b A[Catch:{ all -> 0x020f, all -> 0x020a }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0279 A[Catch:{ all -> 0x026e, all -> 0x0268 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x027a A[Catch:{ all -> 0x026e, all -> 0x0268 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void g(android.content.Context r18) {
        /*
            com.facetec.sdk.dn r1 = new com.facetec.sdk.dn
            r0 = r18
            r1.<init>(r0)
            int r0 = f10058C
            int r2 = r0 + 3
            byte r2 = (byte) r2
            r3 = 348(0x15c, float:4.88E-43)
            short r3 = (short) r3
            r4 = 262(0x106, float:3.67E-43)
            short r4 = (short) r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            z(r2, r3, r4, r6)
            r2 = 0
            r3 = r6[r2]
            java.lang.String r3 = (java.lang.String) r3
            r4 = 4
            int r6 = r0 + 4
            byte r6 = (byte) r6
            r7 = 1125(0x465, float:1.576E-42)
            short r7 = (short) r7
            byte[] r8 = f10059D
            r9 = 38
            byte r10 = r8[r9]
            short r10 = (short) r10
            java.lang.Object[] r11 = new java.lang.Object[r5]
            z(r6, r7, r10, r11)
            r6 = r11[r2]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            r10[r2] = r6     // Catch:{ all -> 0x0126 }
            r6 = 30
            byte r11 = r8[r6]     // Catch:{ all -> 0x0126 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0126 }
            r12 = 633(0x279, float:8.87E-43)
            byte r13 = r8[r12]     // Catch:{ all -> 0x0126 }
            short r13 = (short) r13     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r11, r7, r13, r14)     // Catch:{ all -> 0x0126 }
            r11 = r14[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0126 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0126 }
            r13 = 60
            byte r13 = r8[r13]     // Catch:{ all -> 0x0126 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0126 }
            r0 = r0 | 1040(0x410, float:1.457E-42)
            short r0 = (short) r0     // Catch:{ all -> 0x0126 }
            byte r14 = r8[r4]     // Catch:{ all -> 0x0126 }
            short r14 = (short) r14     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r13, r0, r14, r15)     // Catch:{ all -> 0x0126 }
            r0 = r15[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0126 }
            byte r13 = r8[r6]     // Catch:{ all -> 0x0126 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0126 }
            byte r8 = r8[r12]     // Catch:{ all -> 0x0126 }
            short r8 = (short) r8     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r13, r7, r8, r14)     // Catch:{ all -> 0x0126 }
            r8 = r14[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0126 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0126 }
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x0126 }
            r13[r2] = r8     // Catch:{ all -> 0x0126 }
            java.lang.reflect.Method r0 = r11.getMethod(r0, r13)     // Catch:{ all -> 0x0126 }
            java.lang.Object r0 = r0.invoke(r3, r10)     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0126 }
            int r3 = r0.length
            int[] r3 = new int[r3]
            r8 = 0
        L_0x0088:
            int r10 = r0.length
            r14 = 578(0x242, float:8.1E-43)
            if (r8 >= r10) goto L_0x0129
            r10 = r0[r8]
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            r4[r2] = r10     // Catch:{ all -> 0x0126 }
            byte[] r10 = f10059D     // Catch:{ all -> 0x0126 }
            byte r11 = r10[r6]     // Catch:{ all -> 0x0126 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0126 }
            r13 = 1106(0x452, float:1.55E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x0126 }
            byte r15 = r10[r14]     // Catch:{ all -> 0x0126 }
            int r15 = -r15
            short r15 = (short) r15     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r11, r13, r15, r14)     // Catch:{ all -> 0x0126 }
            r11 = r14[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0126 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0126 }
            byte r14 = r10[r9]     // Catch:{ all -> 0x0126 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0126 }
            r15 = r14 | 1090(0x442, float:1.527E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x0126 }
            r17 = 12
            byte r9 = r10[r17]     // Catch:{ all -> 0x0126 }
            short r9 = (short) r9     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r14, r15, r9, r12)     // Catch:{ all -> 0x0126 }
            r9 = r12[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0126 }
            byte r12 = r10[r6]     // Catch:{ all -> 0x0126 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0126 }
            r14 = 633(0x279, float:8.87E-43)
            byte r15 = r10[r14]     // Catch:{ all -> 0x0126 }
            short r14 = (short) r15     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r12, r7, r14, r15)     // Catch:{ all -> 0x0126 }
            r12 = r15[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0126 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0126 }
            java.lang.Class[] r14 = new java.lang.Class[r5]     // Catch:{ all -> 0x0126 }
            r14[r2] = r12     // Catch:{ all -> 0x0126 }
            java.lang.reflect.Method r9 = r11.getMethod(r9, r14)     // Catch:{ all -> 0x0126 }
            r11 = 0
            java.lang.Object r4 = r9.invoke(r11, r4)     // Catch:{ all -> 0x0126 }
            byte r9 = r10[r6]     // Catch:{ all -> 0x0126 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0126 }
            r11 = 578(0x242, float:8.1E-43)
            byte r11 = r10[r11]     // Catch:{ all -> 0x0126 }
            int r11 = -r11
            short r11 = (short) r11     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r9, r13, r11, r12)     // Catch:{ all -> 0x0126 }
            r9 = r12[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0126 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0126 }
            r11 = 49
            byte r11 = r10[r11]     // Catch:{ all -> 0x0126 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0126 }
            r12 = 1084(0x43c, float:1.519E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x0126 }
            r13 = 6
            byte r10 = r10[r13]     // Catch:{ all -> 0x0126 }
            short r10 = (short) r10     // Catch:{ all -> 0x0126 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0126 }
            z(r11, r12, r10, r13)     // Catch:{ all -> 0x0126 }
            r10 = r13[r2]     // Catch:{ all -> 0x0126 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0126 }
            r11 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r10, r11)     // Catch:{ all -> 0x0126 }
            java.lang.Object r4 = r9.invoke(r4, r11)     // Catch:{ all -> 0x0126 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0126 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0126 }
            r3[r8] = r4
            int r8 = r8 + r5
            r4 = 4
            r9 = 38
            r12 = 633(0x279, float:8.87E-43)
            goto L_0x0088
        L_0x0126:
            r0 = move-exception
            goto L_0x048a
        L_0x0129:
            r11 = 49
            r0 = 0
        L_0x012c:
            int r4 = r0 + 1
            r7 = 67
            r8 = 58
            r0 = r3[r0]     // Catch:{ all -> 0x015e }
            int r0 = r1.d(r0)     // Catch:{ all -> 0x015e }
            r9 = 36
            r12 = 541(0x21d, float:7.58E-43)
            r13 = 75
            r14 = 2
            r15 = 11
            r10 = 44
            r11 = 5
            switch(r0) {
                case -37: goto L_0x046d;
                case -36: goto L_0x0455;
                case -35: goto L_0x0451;
                case -34: goto L_0x0439;
                case -33: goto L_0x0427;
                case -32: goto L_0x041c;
                case -31: goto L_0x0411;
                case -30: goto L_0x03ff;
                case -29: goto L_0x03f4;
                case -28: goto L_0x03e9;
                case -27: goto L_0x03d7;
                case -26: goto L_0x03c1;
                case -25: goto L_0x03ae;
                case -24: goto L_0x03ad;
                case -23: goto L_0x03aa;
                case -22: goto L_0x03a0;
                case -21: goto L_0x038a;
                case -20: goto L_0x0370;
                case -19: goto L_0x0361;
                case -18: goto L_0x0347;
                case -17: goto L_0x0323;
                case -16: goto L_0x030a;
                case -15: goto L_0x02f5;
                case -14: goto L_0x02e0;
                case -13: goto L_0x02d1;
                case -12: goto L_0x0292;
                case -11: goto L_0x028e;
                case -10: goto L_0x028a;
                case -9: goto L_0x027b;
                case -8: goto L_0x0220;
                case -7: goto L_0x01bc;
                case -6: goto L_0x0177;
                case -5: goto L_0x0174;
                case -4: goto L_0x0171;
                case -3: goto L_0x0168;
                case -2: goto L_0x0155;
                case -1: goto L_0x0150;
                default: goto L_0x0147;
            }     // Catch:{ all -> 0x015e }
        L_0x0147:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
        L_0x014b:
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            goto L_0x03d4
        L_0x0150:
            r0 = 32
        L_0x0152:
            r11 = 49
            goto L_0x012c
        L_0x0155:
            boolean r0 = f10077s     // Catch:{ all -> 0x015e }
            r1.f10849c = r0     // Catch:{ all -> 0x015e }
            r9 = 6
        L_0x015a:
            r1.d(r9)     // Catch:{ all -> 0x015e }
            goto L_0x0147
        L_0x015e:
            r0 = move-exception
            r10 = 4
            r11 = 0
            r12 = 578(0x242, float:8.1E-43)
        L_0x0163:
            r14 = 6
            r16 = 633(0x279, float:8.87E-43)
            goto L_0x0478
        L_0x0168:
            r1.d(r10)     // Catch:{ all -> 0x015e }
            int r0 = r1.f10848b     // Catch:{ all -> 0x015e }
            if (r0 != 0) goto L_0x03d4
            r0 = 4
            goto L_0x0152
        L_0x0171:
            r0 = 75
            goto L_0x0152
        L_0x0174:
            r0 = 73
            goto L_0x0152
        L_0x0177:
            byte[] r0 = f10059D     // Catch:{ all -> 0x01b3 }
            byte r9 = r0[r12]     // Catch:{ all -> 0x01b3 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x01b3 }
            int r10 = f10058C     // Catch:{ all -> 0x01b3 }
            r11 = r10 | 16
            short r11 = (short) r11     // Catch:{ all -> 0x01b3 }
            r12 = 578(0x242, float:8.1E-43)
            byte r13 = r0[r12]     // Catch:{ all -> 0x01b3 }
            int r12 = -r13
            short r12 = (short) r12     // Catch:{ all -> 0x01b3 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x01b3 }
            z(r9, r11, r12, r13)     // Catch:{ all -> 0x01b3 }
            r9 = r13[r2]     // Catch:{ all -> 0x01b3 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x01b3 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x01b3 }
            r11 = 633(0x279, float:8.87E-43)
            byte r12 = r0[r11]     // Catch:{ all -> 0x01b3 }
            byte r11 = (byte) r12     // Catch:{ all -> 0x01b3 }
            short r10 = (short) r10     // Catch:{ all -> 0x01b3 }
            byte r0 = r0[r6]     // Catch:{ all -> 0x01b3 }
            short r0 = (short) r0     // Catch:{ all -> 0x01b3 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x01b3 }
            z(r11, r10, r0, r12)     // Catch:{ all -> 0x01b3 }
            r0 = r12[r2]     // Catch:{ all -> 0x01b3 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x01b3 }
            r10 = 0
            java.lang.reflect.Method r0 = r9.getMethod(r0, r10)     // Catch:{ all -> 0x01b3 }
            java.lang.Object r0 = r0.invoke(r10, r10)     // Catch:{ all -> 0x01b3 }
            r1.f10855i = r0     // Catch:{ all -> 0x015e }
            r9 = 4
            goto L_0x015a
        L_0x01b3:
            r0 = move-exception
            java.lang.Throwable r9 = r0.getCause()     // Catch:{ all -> 0x015e }
            if (r9 == 0) goto L_0x01bb
            throw r9     // Catch:{ all -> 0x015e }
        L_0x01bb:
            throw r0     // Catch:{ all -> 0x015e }
        L_0x01bc:
            r1.f10849c = r5     // Catch:{ all -> 0x021c }
            r1.d(r5)     // Catch:{ all -> 0x021c }
            r1.d(r11)     // Catch:{ all -> 0x021c }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x021c }
            byte[] r9 = f10059D     // Catch:{ all -> 0x0211 }
            byte r10 = r9[r12]     // Catch:{ all -> 0x0211 }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0211 }
            int r11 = f10058C     // Catch:{ all -> 0x0211 }
            r11 = r11 | 16
            short r11 = (short) r11
            r12 = 578(0x242, float:8.1E-43)
            byte r13 = r9[r12]     // Catch:{ all -> 0x020f }
            int r13 = -r13
            short r13 = (short) r13     // Catch:{ all -> 0x020f }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x020f }
            z(r10, r11, r13, r14)     // Catch:{ all -> 0x020f }
            r10 = r14[r2]     // Catch:{ all -> 0x020f }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x020f }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x020f }
            r11 = 633(0x279, float:8.87E-43)
            byte r13 = r9[r11]     // Catch:{ all -> 0x020f }
            byte r11 = (byte) r13     // Catch:{ all -> 0x020f }
            short r13 = (short) r8     // Catch:{ all -> 0x020f }
            r14 = 18
            byte r9 = r9[r14]     // Catch:{ all -> 0x020f }
            short r9 = (short) r9     // Catch:{ all -> 0x020f }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x020f }
            z(r11, r13, r9, r14)     // Catch:{ all -> 0x020f }
            r9 = r14[r2]     // Catch:{ all -> 0x020f }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x020f }
            r11 = 0
            java.lang.reflect.Method r9 = r10.getMethod(r9, r11)     // Catch:{ all -> 0x020f }
            java.lang.Object r0 = r9.invoke(r0, r11)     // Catch:{ all -> 0x020f }
            r1.f10855i = r0     // Catch:{ all -> 0x020a }
            r9 = 4
            r1.d(r9)     // Catch:{ all -> 0x020a }
            r9 = 4
            r11 = 6
            goto L_0x014b
        L_0x020a:
            r0 = move-exception
        L_0x020b:
            r10 = 4
            r11 = 0
            goto L_0x0163
        L_0x020f:
            r0 = move-exception
            goto L_0x0214
        L_0x0211:
            r0 = move-exception
            r12 = 578(0x242, float:8.1E-43)
        L_0x0214:
            java.lang.Throwable r9 = r0.getCause()     // Catch:{ all -> 0x020a }
            if (r9 == 0) goto L_0x021b
            throw r9     // Catch:{ all -> 0x020a }
        L_0x021b:
            throw r0     // Catch:{ all -> 0x020a }
        L_0x021c:
            r0 = move-exception
            r12 = 578(0x242, float:8.1E-43)
            goto L_0x020b
        L_0x0220:
            r12 = 578(0x242, float:8.1E-43)
            byte[] r0 = f10059D     // Catch:{ all -> 0x0270 }
            byte r9 = r0[r6]     // Catch:{ all -> 0x0270 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0270 }
            r10 = 1652(0x674, float:2.315E-42)
            byte r10 = r0[r10]     // Catch:{ all -> 0x0270 }
            short r10 = (short) r10
            r16 = 633(0x279, float:8.87E-43)
            byte r11 = r0[r16]     // Catch:{ all -> 0x026e }
            short r11 = (short) r11     // Catch:{ all -> 0x026e }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x026e }
            z(r9, r10, r11, r13)     // Catch:{ all -> 0x026e }
            r9 = r13[r2]     // Catch:{ all -> 0x026e }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x026e }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x026e }
            r10 = 630(0x276, float:8.83E-43)
            byte r10 = r0[r10]     // Catch:{ all -> 0x026e }
            byte r10 = (byte) r10     // Catch:{ all -> 0x026e }
            r11 = 1590(0x636, float:2.228E-42)
            byte r11 = r0[r11]     // Catch:{ all -> 0x026e }
            short r11 = (short) r11     // Catch:{ all -> 0x026e }
            byte r0 = r0[r6]     // Catch:{ all -> 0x026e }
            short r0 = (short) r0     // Catch:{ all -> 0x026e }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x026e }
            z(r10, r11, r0, r13)     // Catch:{ all -> 0x026e }
            r0 = r13[r2]     // Catch:{ all -> 0x026e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x026e }
            r10 = 0
            java.lang.reflect.Method r0 = r9.getMethod(r0, r10)     // Catch:{ all -> 0x026e }
            java.lang.Object r0 = r0.invoke(r10, r10)     // Catch:{ all -> 0x026e }
            r1.f10855i = r0     // Catch:{ all -> 0x0268 }
            r9 = 4
            r1.d(r9)     // Catch:{ all -> 0x0268 }
            r9 = 4
            r11 = 6
            r13 = 0
            goto L_0x03d4
        L_0x0268:
            r0 = move-exception
            r10 = 4
            r11 = 0
        L_0x026b:
            r14 = 6
            goto L_0x0478
        L_0x026e:
            r0 = move-exception
            goto L_0x0273
        L_0x0270:
            r0 = move-exception
            r16 = 633(0x279, float:8.87E-43)
        L_0x0273:
            java.lang.Throwable r9 = r0.getCause()     // Catch:{ all -> 0x0268 }
            if (r9 == 0) goto L_0x027a
            throw r9     // Catch:{ all -> 0x0268 }
        L_0x027a:
            throw r0     // Catch:{ all -> 0x0268 }
        L_0x027b:
            r12 = 578(0x242, float:8.1E-43)
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r15)     // Catch:{ all -> 0x0268 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x0268 }
            if (r0 != 0) goto L_0x03d4
            r0 = 10
            goto L_0x0152
        L_0x028a:
            r0 = 11
            goto L_0x0152
        L_0x028e:
            r0 = 13
            goto L_0x0152
        L_0x0292:
            r12 = 578(0x242, float:8.1E-43)
            r16 = 633(0x279, float:8.87E-43)
            byte[] r0 = f10059D     // Catch:{ all -> 0x02c7 }
            byte r9 = r0[r6]     // Catch:{ all -> 0x02c7 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x02c7 }
            r10 = 580(0x244, float:8.13E-43)
            byte r0 = r0[r10]     // Catch:{ all -> 0x02c7 }
            short r0 = (short) r0     // Catch:{ all -> 0x02c7 }
            short r10 = (short) r0     // Catch:{ all -> 0x02c7 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x02c7 }
            z(r9, r0, r10, r11)     // Catch:{ all -> 0x02c7 }
            r0 = r11[r2]     // Catch:{ all -> 0x02c7 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x02c7 }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x02c7 }
            r13 = 0
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r13)     // Catch:{ all -> 0x02c5 }
            java.lang.Object r0 = r0.newInstance(r13)     // Catch:{ all -> 0x02c5 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
        L_0x02ba:
            r1.d(r9)     // Catch:{ all -> 0x02c1 }
        L_0x02bd:
            r9 = 4
        L_0x02be:
            r11 = 6
            goto L_0x03d4
        L_0x02c1:
            r0 = move-exception
        L_0x02c2:
            r11 = r13
            r10 = 4
            goto L_0x026b
        L_0x02c5:
            r0 = move-exception
            goto L_0x02c9
        L_0x02c7:
            r0 = move-exception
            r13 = 0
        L_0x02c9:
            java.lang.Throwable r9 = r0.getCause()     // Catch:{ all -> 0x02c1 }
            if (r9 == 0) goto L_0x02d0
            throw r9     // Catch:{ all -> 0x02c1 }
        L_0x02d0:
            throw r0     // Catch:{ all -> 0x02c1 }
        L_0x02d1:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 28
            r1.d(r0)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x02c1 }
            throw r0     // Catch:{ all -> 0x02c1 }
        L_0x02e0:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02c1 }
            com.facetec.sdk.bz.a(r0)     // Catch:{ all -> 0x02c1 }
            goto L_0x02bd
        L_0x02f5:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02c1 }
            com.facetec.sdk.ap.d((android.content.Context) r0)     // Catch:{ all -> 0x02c1 }
            goto L_0x02bd
        L_0x030a:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02c1 }
            android.content.SharedPreferences r0 = j((android.content.Context) r0)     // Catch:{ all -> 0x02c1 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
            goto L_0x02ba
        L_0x0323:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r14     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02c1 }
            r1.d(r14)     // Catch:{ all -> 0x02c1 }
            int r9 = r1.f10848b     // Catch:{ all -> 0x02c1 }
            if (r9 == 0) goto L_0x033d
            r9 = 1
            goto L_0x033e
        L_0x033d:
            r9 = 0
        L_0x033e:
            java.lang.String r0 = e(r0, r9)     // Catch:{ all -> 0x02c1 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
            goto L_0x02ba
        L_0x0347:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02c1 }
            java.lang.String r0 = a((android.content.Context) r0)     // Catch:{ all -> 0x02c1 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
            goto L_0x02ba
        L_0x0361:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.y0 r0 = new com.facetec.sdk.y0     // Catch:{ all -> 0x02c1 }
            r0.<init>(r2)     // Catch:{ all -> 0x02c1 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
            goto L_0x02ba
        L_0x0370:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x02c1 }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ all -> 0x02c1 }
            com.facetec.sdk.db r0 = com.facetec.sdk.db.d(r0)     // Catch:{ all -> 0x02c1 }
            r1.f10855i = r0     // Catch:{ all -> 0x02c1 }
            r9 = 4
            goto L_0x02ba
        L_0x038a:
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.y0 r0 = new com.facetec.sdk.y0     // Catch:{ all -> 0x039c }
            r0.<init>(r5)     // Catch:{ all -> 0x039c }
            r1.f10855i = r0     // Catch:{ all -> 0x039c }
            r9 = 4
            r1.d(r9)     // Catch:{ all -> 0x02c1 }
            goto L_0x02be
        L_0x039c:
            r0 = move-exception
            r9 = 4
            goto L_0x02c2
        L_0x03a0:
            r9 = 4
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 37
            goto L_0x0152
        L_0x03aa:
            r0 = 1
            goto L_0x0152
        L_0x03ad:
            return
        L_0x03ae:
            r9 = 4
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            int r0 = f10080v     // Catch:{ all -> 0x03bd }
            r1.f10849c = r0     // Catch:{ all -> 0x03bd }
            r11 = 6
            r1.d(r11)     // Catch:{ all -> 0x02c1 }
            goto L_0x03d4
        L_0x03bd:
            r0 = move-exception
            r11 = 6
            goto L_0x02c2
        L_0x03c1:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.f10849c = r5     // Catch:{ all -> 0x02c1 }
            r1.d(r5)     // Catch:{ all -> 0x02c1 }
            r1.d(r14)     // Catch:{ all -> 0x02c1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x02c1 }
            x = r0     // Catch:{ all -> 0x02c1 }
        L_0x03d4:
            r0 = r4
            goto L_0x0152
        L_0x03d7:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r10)     // Catch:{ all -> 0x02c1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x02c1 }
            if (r0 != 0) goto L_0x03d4
            r0 = 47
            goto L_0x0152
        L_0x03e9:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 48
            goto L_0x0152
        L_0x03f4:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 35
            goto L_0x0152
        L_0x03ff:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r10)     // Catch:{ all -> 0x02c1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x02c1 }
            if (r0 != 0) goto L_0x03d4
            r0 = 57
            goto L_0x0152
        L_0x0411:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 70
            goto L_0x0152
        L_0x041c:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r0 = 68
            goto L_0x0152
        L_0x0427:
            r9 = 4
            r11 = 6
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r15)     // Catch:{ all -> 0x02c1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x02c1 }
            if (r0 != 0) goto L_0x03d4
            r0 = 66
            goto L_0x0152
        L_0x0439:
            r10 = 4
            r12 = 578(0x242, float:8.1E-43)
            r13 = 0
            r14 = 6
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r9)     // Catch:{ all -> 0x044e }
            int r0 = r1.f10848b     // Catch:{ all -> 0x044e }
            if (r0 == 0) goto L_0x044a
            r0 = 5
            goto L_0x0152
        L_0x044a:
            r0 = 59
            goto L_0x0152
        L_0x044e:
            r0 = move-exception
            r11 = r13
            goto L_0x0478
        L_0x0451:
            r0 = 67
            goto L_0x0152
        L_0x0455:
            r10 = 4
            r11 = 0
            r12 = 578(0x242, float:8.1E-43)
            r14 = 6
            r16 = 633(0x279, float:8.87E-43)
            r1.d(r9)     // Catch:{ all -> 0x046b }
            int r0 = r1.f10848b     // Catch:{ all -> 0x046b }
            if (r0 == r13) goto L_0x0467
            r4 = 93
            if (r0 == r4) goto L_0x028e
        L_0x0467:
            r0 = 49
            goto L_0x0152
        L_0x046b:
            r0 = move-exception
            goto L_0x0478
        L_0x046d:
            r10 = 4
            r11 = 0
            r12 = 578(0x242, float:8.1E-43)
            r14 = 6
            r16 = 633(0x279, float:8.87E-43)
            r0 = 72
            goto L_0x0152
        L_0x0478:
            r9 = 62
            if (r4 < r9) goto L_0x0489
            if (r4 > r7) goto L_0x0489
            r1.f10855i = r0
            r0 = 39
            r1.d(r0)
            r0 = 58
            goto L_0x0152
        L_0x0489:
            throw r0
        L_0x048a:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0491
            throw r1
        L_0x0491:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.g(android.content.Context):void");
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        UUID nameUUIDFromBytes;
        Context context = objArr[0];
        int i6 = x + 49;
        f10080v = i6 % 128;
        if (i6 % 2 != 0) {
            byte[] c9 = C0473e.c(context);
            Object[] objArr2 = new Object[1];
            F((ExpandableListView.getPackedPositionForChild(0, 0) > 1 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 1 ? 0 : -1)), 93 - (ExpandableListView.getPackedPositionForChild(1, 0) > 1 ? 1 : (ExpandableListView.getPackedPositionForChild(1, 0) == 1 ? 0 : -1)), (char) View.combineMeasuredStates(1, 1), objArr2);
            nameUUIDFromBytes = UUID.nameUUIDFromBytes(bk.d(c9, ((String) objArr2[0]).intern()));
        } else {
            byte[] c10 = C0473e.c(context);
            Object[] objArr3 = new Object[1];
            F((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1, 19 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) View.combineMeasuredStates(0, 0), objArr3);
            nameUUIDFromBytes = UUID.nameUUIDFromBytes(bk.d(c10, ((String) objArr3[0]).intern()));
        }
        String obj = nameUUIDFromBytes.toString();
        int i9 = x + 93;
        f10080v = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 95 / 0;
        }
        return obj;
    }

    public static String a(String str) {
        String str2;
        int i6 = x + 79;
        f10080v = i6 % 128;
        if (i6 % 2 == 0 ? (str2 = e((Context) null, true)) == null : (str2 = e((Context) null, true)) == null) {
            int i9 = f10080v + 111;
            x = i9 % 128;
            if (i9 % 2 != 0) {
                str2 = "_";
            } else {
                throw null;
            }
        }
        if (f10067h == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("facetec|sdk|android|");
        sb.append(f10067h);
        sb.append("|");
        c.p(sb, f10061b, "|", str2, "|");
        sb.append(Build.MODEL);
        sb.append("|");
        sb.append(FaceTecSDK.version());
        sb.append("|");
        sb.append(Locale.getDefault());
        sb.append("|");
        sb.append(Locale.getDefault().getLanguage());
        sb.append("|");
        sb.append(str);
        return sb.toString();
    }

    private static void d(Context context, FaceTecSDK.InitializeCallback initializeCallback, boolean z9) {
        if (initializeCallback == null) {
            int i6 = x + 123;
            f10080v = i6 % 128;
            if (i6 % 2 != 0) {
                int i9 = 39 / 0;
                return;
            }
            return;
        }
        db.d(new C0478g0(z9, context, initializeCallback));
        x = (f10080v + 63) % 128;
    }

    /* access modifiers changed from: private */
    public static void n() {
        int b9 = qj.e.b();
        int e9 = fa.AnonymousClass8.e();
        int a3 = fm.a();
        b(-1685312122, ok.AnonymousClass2.g(), 1685312122, new Object[0], b9, e9, a3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        if ((!r0.isEmpty()) != true) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        if (r0.isEmpty() != false) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.facetec.sdk.FaceTecSDKStatus b(android.content.Context r5) {
        /*
            boolean r0 = i((android.content.Context) r5)
            if (r0 != 0) goto L_0x0009
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_NOT_SUPPORTED
            return r5
        L_0x0009:
            java.lang.String r0 = f10061b
            r1 = 1
            r2 = 2
            if (r0 == 0) goto L_0x0033
            java.lang.String r0 = f10071m
            if (r0 == 0) goto L_0x0030
            int r3 = x
            int r3 = r3 + 101
            int r4 = r3 % 128
            f10080v = r4
            int r3 = r3 % r2
            if (r3 == 0) goto L_0x002a
            boolean r0 = r0.isEmpty()
            r3 = 60
            int r3 = r3 / 0
            r0 = r0 ^ r1
            if (r0 == r1) goto L_0x0033
            goto L_0x0030
        L_0x002a:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0033
        L_0x0030:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.ENCRYPTION_KEY_INVALID
            return r5
        L_0x0033:
            android.content.res.Resources r0 = com.facetec.sdk.dm.b(r5)
            android.content.res.Configuration r0 = r0.getConfiguration()
            boolean r0 = c((android.content.res.Configuration) r0)
            if (r0 == 0) goto L_0x0044
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_IN_LANDSCAPE_MODE
            return r5
        L_0x0044:
            int r0 = com.facetec.sdk.ba.e((android.content.Context) r5)
            r3 = 9
            r4 = 0
            if (r0 != r3) goto L_0x005e
            int r5 = f10080v
            int r5 = r5 + 81
            int r0 = r5 % 128
            x = r0
            int r5 = r5 % r2
            if (r5 == 0) goto L_0x005b
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_IN_REVERSE_PORTRAIT_MODE
            return r5
        L_0x005b:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.NEVER_INITIALIZED
            throw r4
        L_0x005e:
            int[] r0 = com.facetec.sdk.bh.AnonymousClass3.f10084b
            com.facetec.sdk.bh$e r3 = f10066g
            int r3 = r3.ordinal()
            r0 = r0[r3]
            if (r0 == r1) goto L_0x00b0
            r5 = 4
            r3 = 3
            if (r0 == r2) goto L_0x008a
            if (r0 == r3) goto L_0x009c
            if (r0 == r5) goto L_0x0087
            r5 = 5
            if (r0 == r5) goto L_0x0084
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.NEVER_INITIALIZED
            int r0 = x
            int r0 = r0 + 71
            int r1 = r0 % 128
            f10080v = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x0083
            return r5
        L_0x0083:
            throw r4
        L_0x0084:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.NEVER_INITIALIZED
            return r5
        L_0x0087:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.VERSION_DEPRECATED
            return r5
        L_0x008a:
            int[] r0 = com.facetec.sdk.bh.AnonymousClass3.f10083a
            com.facetec.sdk.bh$b r4 = f10073o
            int r4 = r4.ordinal()
            r0 = r0[r4]
            if (r0 == r1) goto L_0x00ad
            if (r0 == r2) goto L_0x00aa
            if (r0 == r3) goto L_0x00aa
            if (r0 == r5) goto L_0x009f
        L_0x009c:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.NETWORK_ISSUES
            return r5
        L_0x009f:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.NEVER_INITIALIZED
            int r0 = f10080v
            int r0 = r0 + 89
            int r0 = r0 % 128
            x = r0
            return r5
        L_0x00aa:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.KEY_EXPIRED_OR_INVALID
            return r5
        L_0x00ad:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.INVALID_DEVICE_KEY_IDENTIFIER
            return r5
        L_0x00b0:
            boolean r5 = com.facetec.sdk.bz.f(r5)
            if (r5 != 0) goto L_0x00b9
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.INITIALIZED
            return r5
        L_0x00b9:
            int r5 = x
            int r5 = r5 + 11
            int r0 = r5 % 128
            f10080v = r0
            int r5 = r5 % r2
            if (r5 == 0) goto L_0x00cb
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT
            r0 = 30
            int r0 = r0 / 0
            goto L_0x00cd
        L_0x00cb:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT
        L_0x00cd:
            int r0 = f10080v
            int r0 = r0 + 115
            int r0 = r0 % 128
            x = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.b(android.content.Context):com.facetec.sdk.FaceTecSDKStatus");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
        if (r3 != 0) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001d, code lost:
        if (r3 != 0) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        r5 = x + 63;
        f10080v = r5 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        if ((r5 % 2) != 0) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Long d(android.content.Context r5) {
        /*
            int r0 = x
            int r0 = r0 + 101
            int r1 = r0 % 128
            f10080v = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0017
            long r3 = com.facetec.sdk.bz.i(r5)
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0024
            goto L_0x001f
        L_0x0017:
            long r3 = com.facetec.sdk.bz.i(r5)
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0024
        L_0x001f:
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            return r5
        L_0x0024:
            int r5 = x
            int r5 = r5 + 63
            int r0 = r5 % 128
            f10080v = r0
            int r5 = r5 % 2
            r0 = 0
            if (r5 != 0) goto L_0x0032
            return r0
        L_0x0032:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.d(android.content.Context):java.lang.Long");
    }

    public static void i() {
        int i6 = f10080v + 45;
        x = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        } else if (f10070l) {
            aw.d("***********************************************************************************************************************************");
            aw.d("* FaceTec SDK Code Integration PROBLEM Detected.                                                                                  *");
            aw.d("* Your App Code is creating a new FaceTecSession in the Initialization Completion Callback.                                       *");
            aw.d("* This will cause User Experience Issues and is not recommended. Please see the FaceTec Developer Documentation for more details. *");
            aw.d("***********************************************************************************************************************************");
            int i9 = f10080v + 71;
            x = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 14 / 0;
            }
        }
    }

    public static void d(Context context, boolean z9) {
        if (z9) {
            f10080v = (x + 7) % 128;
            db.e(new L(context, 5));
            x = (f10080v + 79) % 128;
        }
        db.d(new L(context, 6));
    }

    public static SharedPreferences j(Context context) {
        int i6 = (x + 111) % 128;
        f10080v = i6;
        if (f10074p == null) {
            int i9 = i6 + 103;
            x = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            } else if (f10077s || Looper.myLooper() != Looper.getMainLooper()) {
                f10074p = context.getSharedPreferences("zoom.sdk.settings", 0);
            } else {
                throw new AssertionError();
            }
        }
        SharedPreferences sharedPreferences = f10074p;
        f10080v = (x + 55) % 128;
        return sharedPreferences;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x016a, code lost:
        r0.f10855i = r1;
        r1 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x016d, code lost:
        r0.d(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x028f, code lost:
        r1 = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void d(android.content.Context r17, java.lang.String r18, java.lang.String r19, com.facetec.sdk.FaceTecSDK.InitializeCallback r20) {
        /*
            com.facetec.sdk.dn r0 = new com.facetec.sdk.dn
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r0.<init>(r1, r2, r3, r4)
            int r1 = f10058C
            r2 = 3
            int r3 = r1 + 3
            byte r3 = (byte) r3
            r4 = 540(0x21c, float:7.57E-43)
            short r4 = (short) r4
            r5 = 172(0xac, float:2.41E-43)
            short r5 = (short) r5
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            z(r3, r4, r5, r7)
            r3 = 0
            r4 = r7[r3]
            java.lang.String r4 = (java.lang.String) r4
            r5 = 4
            int r7 = r1 + 4
            byte r7 = (byte) r7
            r8 = 1125(0x465, float:1.576E-42)
            short r8 = (short) r8
            byte[] r9 = f10059D
            r10 = 38
            byte r11 = r9[r10]
            short r11 = (short) r11
            java.lang.Object[] r12 = new java.lang.Object[r6]
            z(r7, r8, r11, r12)
            r7 = r12[r3]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object[] r11 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            r11[r3] = r7     // Catch:{ all -> 0x012d }
            r7 = 30
            byte r12 = r9[r7]     // Catch:{ all -> 0x012d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x012d }
            r13 = 633(0x279, float:8.87E-43)
            byte r14 = r9[r13]     // Catch:{ all -> 0x012d }
            short r14 = (short) r14     // Catch:{ all -> 0x012d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r12, r8, r14, r15)     // Catch:{ all -> 0x012d }
            r12 = r15[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x012d }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x012d }
            r14 = 60
            byte r14 = r9[r14]     // Catch:{ all -> 0x012d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x012d }
            r1 = r1 | 1040(0x410, float:1.457E-42)
            short r1 = (short) r1     // Catch:{ all -> 0x012d }
            byte r15 = r9[r5]     // Catch:{ all -> 0x012d }
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r14, r1, r15, r5)     // Catch:{ all -> 0x012d }
            r1 = r5[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x012d }
            byte r5 = r9[r7]     // Catch:{ all -> 0x012d }
            byte r5 = (byte) r5     // Catch:{ all -> 0x012d }
            byte r9 = r9[r13]     // Catch:{ all -> 0x012d }
            short r9 = (short) r9     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r5, r8, r9, r14)     // Catch:{ all -> 0x012d }
            r5 = r14[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x012d }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x012d }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x012d }
            r9[r3] = r5     // Catch:{ all -> 0x012d }
            java.lang.reflect.Method r1 = r12.getMethod(r1, r9)     // Catch:{ all -> 0x012d }
            java.lang.Object r1 = r1.invoke(r4, r11)     // Catch:{ all -> 0x012d }
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch:{ all -> 0x012d }
            int r4 = r1.length
            int[] r4 = new int[r4]
            r5 = 0
        L_0x008f:
            int r9 = r1.length
            r14 = 578(0x242, float:8.1E-43)
            if (r5 >= r9) goto L_0x0130
            r9 = r1[r5]
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            r2[r3] = r9     // Catch:{ all -> 0x012d }
            byte[] r9 = f10059D     // Catch:{ all -> 0x012d }
            byte r12 = r9[r7]     // Catch:{ all -> 0x012d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x012d }
            r11 = 1106(0x452, float:1.55E-42)
            short r11 = (short) r11     // Catch:{ all -> 0x012d }
            byte r15 = r9[r14]     // Catch:{ all -> 0x012d }
            int r15 = -r15
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r12, r11, r15, r14)     // Catch:{ all -> 0x012d }
            r12 = r14[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x012d }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x012d }
            byte r14 = r9[r10]     // Catch:{ all -> 0x012d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x012d }
            r15 = r14 | 1090(0x442, float:1.527E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            r16 = 12
            byte r10 = r9[r16]     // Catch:{ all -> 0x012d }
            short r10 = (short) r10     // Catch:{ all -> 0x012d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r14, r15, r10, r13)     // Catch:{ all -> 0x012d }
            r10 = r13[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x012d }
            byte r13 = r9[r7]     // Catch:{ all -> 0x012d }
            byte r13 = (byte) r13     // Catch:{ all -> 0x012d }
            r14 = 633(0x279, float:8.87E-43)
            byte r15 = r9[r14]     // Catch:{ all -> 0x012d }
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r13, r8, r15, r14)     // Catch:{ all -> 0x012d }
            r13 = r14[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x012d }
            java.lang.Class r13 = java.lang.Class.forName(r13)     // Catch:{ all -> 0x012d }
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x012d }
            r14[r3] = r13     // Catch:{ all -> 0x012d }
            java.lang.reflect.Method r10 = r12.getMethod(r10, r14)     // Catch:{ all -> 0x012d }
            r12 = 0
            java.lang.Object r2 = r10.invoke(r12, r2)     // Catch:{ all -> 0x012d }
            byte r10 = r9[r7]     // Catch:{ all -> 0x012d }
            byte r10 = (byte) r10     // Catch:{ all -> 0x012d }
            r12 = 578(0x242, float:8.1E-43)
            byte r12 = r9[r12]     // Catch:{ all -> 0x012d }
            int r12 = -r12
            short r12 = (short) r12     // Catch:{ all -> 0x012d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r10, r11, r12, r13)     // Catch:{ all -> 0x012d }
            r10 = r13[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x012d }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x012d }
            r11 = 49
            byte r11 = r9[r11]     // Catch:{ all -> 0x012d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x012d }
            r12 = 1084(0x43c, float:1.519E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x012d }
            r13 = 6
            byte r9 = r9[r13]     // Catch:{ all -> 0x012d }
            short r9 = (short) r9     // Catch:{ all -> 0x012d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x012d }
            z(r11, r12, r9, r13)     // Catch:{ all -> 0x012d }
            r9 = r13[r3]     // Catch:{ all -> 0x012d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x012d }
            r11 = 0
            java.lang.reflect.Method r9 = r10.getMethod(r9, r11)     // Catch:{ all -> 0x012d }
            java.lang.Object r2 = r9.invoke(r2, r11)     // Catch:{ all -> 0x012d }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x012d }
            int r2 = r2.intValue()     // Catch:{ all -> 0x012d }
            r4[r5] = r2
            int r5 = r5 + r6
            r2 = 3
            r10 = 38
            r13 = 633(0x279, float:8.87E-43)
            goto L_0x008f
        L_0x012d:
            r0 = move-exception
            goto L_0x02ea
        L_0x0130:
            r11 = 49
            r1 = 0
        L_0x0133:
            int r2 = r1 + 1
            r1 = r4[r1]
            int r1 = r0.d(r1)
            r5 = 2
            r8 = 5
            switch(r1) {
                case -27: goto L_0x02e7;
                case -26: goto L_0x02db;
                case -25: goto L_0x02c9;
                case -24: goto L_0x02b6;
                case -23: goto L_0x02a8;
                case -22: goto L_0x029d;
                case -21: goto L_0x0292;
                case -20: goto L_0x0280;
                case -19: goto L_0x026d;
                case -18: goto L_0x025e;
                case -17: goto L_0x0253;
                case -16: goto L_0x0248;
                case -15: goto L_0x023a;
                case -14: goto L_0x0239;
                case -13: goto L_0x0214;
                case -12: goto L_0x01fa;
                case -11: goto L_0x01e1;
                case -10: goto L_0x01a1;
                case -9: goto L_0x019b;
                case -8: goto L_0x018c;
                case -7: goto L_0x0189;
                case -6: goto L_0x0186;
                case -5: goto L_0x0183;
                case -4: goto L_0x0177;
                case -3: goto L_0x0171;
                case -2: goto L_0x014b;
                case -1: goto L_0x0148;
                default: goto L_0x0140;
            }
        L_0x0140:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
        L_0x0145:
            r12 = 6
            goto L_0x028f
        L_0x0148:
            r1 = 25
            goto L_0x0133
        L_0x014b:
            r1 = 3
            r0.f10849c = r1
            r0.d(r6)
            r0.d(r8)
            java.lang.Object r1 = r0.j
            android.content.Context r1 = (android.content.Context) r1
            r0.d(r8)
            java.lang.Object r5 = r0.j
            java.lang.String r5 = (java.lang.String) r5
            r0.d(r8)
            java.lang.Object r8 = r0.j
            java.lang.String r8 = (java.lang.String) r8
            com.facetec.sdk.ca$d r1 = com.facetec.sdk.ca.e(r1, r5, r8)
        L_0x016a:
            r0.f10855i = r1
            r1 = 4
        L_0x016d:
            r0.d(r1)
            goto L_0x0140
        L_0x0171:
            r1 = 4
            com.facetec.sdk.ca$d r5 = com.facetec.sdk.ca.d.VALIDATED
            r0.f10855i = r5
            goto L_0x016d
        L_0x0177:
            r1 = 11
            r0.d(r1)
            int r1 = r0.f10848b
            if (r1 != 0) goto L_0x028f
            r1 = 8
            goto L_0x0133
        L_0x0183:
            r1 = 9
            goto L_0x0133
        L_0x0186:
            r1 = 20
            goto L_0x0133
        L_0x0189:
            com.facetec.sdk.bh$e r1 = com.facetec.sdk.bh.e.VALIDATED
            goto L_0x016a
        L_0x018c:
            r0.f10849c = r6
            r0.d(r6)
            r0.d(r8)
            java.lang.Object r1 = r0.j
            com.facetec.sdk.bh$e r1 = (com.facetec.sdk.bh.e) r1
            f10066g = r1
            goto L_0x0140
        L_0x019b:
            com.facetec.sdk.e$c r1 = new com.facetec.sdk.e$c
            r1.<init>()
            goto L_0x016a
        L_0x01a1:
            byte[] r1 = f10059D
            byte r5 = r1[r7]
            byte r5 = (byte) r5
            r8 = 368(0x170, float:5.16E-43)
            short r8 = (short) r8
            r9 = 578(0x242, float:8.1E-43)
            byte r10 = r1[r9]
            int r10 = -r10
            short r10 = (short) r10
            java.lang.Object[] r12 = new java.lang.Object[r6]
            z(r5, r8, r10, r12)
            r5 = r12[r3]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class r5 = java.lang.Class.forName(r5)
            r8 = 48
            byte r8 = (byte) r8
            r10 = 352(0x160, float:4.93E-43)
            short r10 = (short) r10
            r12 = 4
            byte r1 = r1[r12]
            short r1 = (short) r1
            java.lang.Object[] r13 = new java.lang.Object[r6]
            z(r8, r10, r1, r13)
            r1 = r13[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.reflect.Field r1 = r5.getField(r1)
            r10 = 0
            java.lang.Object r1 = r1.get(r10)
            r0.f10855i = r1
            r0.d(r12)
        L_0x01dd:
            r1 = 3
        L_0x01de:
            r8 = 4
            goto L_0x0145
        L_0x01e1:
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r0.f10849c = r5
            r0.d(r6)
            r0.d(r8)
            java.lang.Object r1 = r0.j
            com.facetec.sdk.e$c r1 = (com.facetec.sdk.C0473e.c) r1
            r0.d(r8)
            java.lang.Object r5 = r0.j
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r1.f11029a = r5
            goto L_0x01dd
        L_0x01fa:
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r0.f10849c = r5
            r0.d(r6)
            r0.d(r8)
            java.lang.Object r1 = r0.j
            android.content.Context r1 = (android.content.Context) r1
            r0.d(r8)
            java.lang.Object r5 = r0.j
            com.facetec.sdk.e$c r5 = (com.facetec.sdk.C0473e.c) r5
            com.facetec.sdk.C0473e.d(r1, r5)
            goto L_0x01dd
        L_0x0214:
            r1 = 3
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r0.f10849c = r1
            r0.d(r6)
            r0.d(r8)
            java.lang.Object r12 = r0.j
            android.content.Context r12 = (android.content.Context) r12
            r0.d(r8)
            java.lang.Object r8 = r0.j
            com.facetec.sdk.FaceTecSDK$InitializeCallback r8 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r8
            r0.d(r5)
            int r5 = r0.f10848b
            if (r5 == 0) goto L_0x0234
            r5 = 1
            goto L_0x0235
        L_0x0234:
            r5 = 0
        L_0x0235:
            d(r12, r8, r5)
            goto L_0x01de
        L_0x0239:
            return
        L_0x023a:
            r1 = 3
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            com.facetec.sdk.bh$e r5 = com.facetec.sdk.bh.e.REJECTED
            r0.f10855i = r5
            r8 = 4
            r0.d(r8)
            goto L_0x0145
        L_0x0248:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r2 = 31
            r1 = 31
            goto L_0x0133
        L_0x0253:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r2 = 40
            r1 = 40
            goto L_0x0133
        L_0x025e:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            int r5 = x
            r0.f10849c = r5
            r5 = 6
            r0.d(r5)
            goto L_0x0145
        L_0x026d:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r0.f10849c = r6
            r0.d(r6)
            r0.d(r5)
            int r5 = r0.f10848b
            f10080v = r5
            goto L_0x0145
        L_0x0280:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r5 = 7
            r0.d(r5)
            int r5 = r0.f10848b
            if (r5 != 0) goto L_0x028f
            r2 = 38
        L_0x028f:
            r1 = r2
            goto L_0x0133
        L_0x0292:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r2 = 39
            r1 = 39
            goto L_0x0133
        L_0x029d:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r2 = 29
            r1 = 29
            goto L_0x0133
        L_0x02a8:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            int r5 = f10080v
            r0.f10849c = r5
            r12 = 6
            r0.d(r12)
            goto L_0x028f
        L_0x02b6:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r12 = 6
            r0.f10849c = r6
            r0.d(r6)
            r0.d(r5)
            int r5 = r0.f10848b
            x = r5
            goto L_0x028f
        L_0x02c9:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r12 = 6
            r5 = 44
            r0.d(r5)
            int r5 = r0.f10848b
            if (r5 != 0) goto L_0x028f
            r2 = 49
            goto L_0x028f
        L_0x02db:
            r1 = 3
            r8 = 4
            r9 = 578(0x242, float:8.1E-43)
            r10 = 0
            r12 = 6
            r2 = 50
            r1 = 50
            goto L_0x0133
        L_0x02e7:
            r1 = 1
            goto L_0x0133
        L_0x02ea:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02f1
            throw r1
        L_0x02f1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.d(android.content.Context, java.lang.String, java.lang.String, com.facetec.sdk.FaceTecSDK$InitializeCallback):void");
    }

    public static synchronized String a(Context context) {
        String str;
        synchronized (bh.class) {
            try {
                f10080v = (x + 51) % 128;
                if (f10067h == null && context != null) {
                    f10067h = context.getPackageName();
                }
                str = f10067h;
                int i6 = f10080v + 31;
                x = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static void j() {
        int i6 = f10080v + 23;
        x = i6 % 128;
        if (i6 % 2 != 0) {
            aw.d("***********************************************************************************************************************************");
            aw.d("* WARNING: You are using initializeInDevelopmentMode with a PRODUCTION Key. *");
            aw.d("* Please use initializeInProductionMode, even if you are still Developing your Application. *");
            aw.d("* Please review https://dev.facetec.com/keys#key-types *");
            aw.d("***********************************************************************************************************************************");
            f10080v = (x + 105) % 128;
            return;
        }
        aw.d("***********************************************************************************************************************************");
        aw.d("* WARNING: You are using initializeInDevelopmentMode with a PRODUCTION Key. *");
        aw.d("* Please use initializeInProductionMode, even if you are still Developing your Application. *");
        aw.d("* Please review https://dev.facetec.com/keys#key-types *");
        aw.d("***********************************************************************************************************************************");
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x014b, code lost:
        r2.d(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01d5, code lost:
        r2.d(r3);
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x029e A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a() {
        /*
            com.facetec.sdk.dn r2 = new com.facetec.sdk.dn
            r2.<init>()
            int r0 = f10058C
            int r3 = r0 + 3
            byte r3 = (byte) r3
            byte[] r4 = f10059D
            r5 = 38
            byte r6 = r4[r5]
            short r6 = (short) r6
            r7 = r6 | 203(0xcb, float:2.84E-43)
            short r7 = (short) r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            z(r3, r6, r7, r9)
            r3 = 0
            r6 = r9[r3]
            java.lang.String r6 = (java.lang.String) r6
            r7 = 4
            int r9 = r0 + 4
            byte r9 = (byte) r9
            r10 = 1125(0x465, float:1.576E-42)
            short r10 = (short) r10
            byte r11 = r4[r5]
            short r11 = (short) r11
            java.lang.Object[] r12 = new java.lang.Object[r8]
            z(r9, r10, r11, r12)
            r9 = r12[r3]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            r11[r3] = r9     // Catch:{ all -> 0x0121 }
            r9 = 30
            byte r12 = r4[r9]     // Catch:{ all -> 0x0121 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0121 }
            r13 = 633(0x279, float:8.87E-43)
            byte r14 = r4[r13]     // Catch:{ all -> 0x0121 }
            short r14 = (short) r14     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r15 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r12, r10, r14, r15)     // Catch:{ all -> 0x0121 }
            r12 = r15[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0121 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0121 }
            r14 = 60
            byte r14 = r4[r14]     // Catch:{ all -> 0x0121 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0121 }
            r0 = r0 | 1040(0x410, float:1.457E-42)
            short r0 = (short) r0     // Catch:{ all -> 0x0121 }
            byte r15 = r4[r7]     // Catch:{ all -> 0x0121 }
            short r15 = (short) r15     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r14, r0, r15, r1)     // Catch:{ all -> 0x0121 }
            r0 = r1[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0121 }
            byte r1 = r4[r9]     // Catch:{ all -> 0x0121 }
            byte r1 = (byte) r1     // Catch:{ all -> 0x0121 }
            byte r4 = r4[r13]     // Catch:{ all -> 0x0121 }
            short r4 = (short) r4     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r1, r10, r4, r14)     // Catch:{ all -> 0x0121 }
            r1 = r14[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0121 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x0121 }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x0121 }
            r4[r3] = r1     // Catch:{ all -> 0x0121 }
            java.lang.reflect.Method r0 = r12.getMethod(r0, r4)     // Catch:{ all -> 0x0121 }
            java.lang.Object r0 = r0.invoke(r6, r11)     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0121 }
            int r1 = r0.length
            int[] r1 = new int[r1]
            r4 = 0
        L_0x0086:
            int r6 = r0.length
            if (r4 >= r6) goto L_0x0124
            r6 = r0[r4]
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            r14[r3] = r6     // Catch:{ all -> 0x0121 }
            byte[] r6 = f10059D     // Catch:{ all -> 0x0121 }
            byte r15 = r6[r9]     // Catch:{ all -> 0x0121 }
            byte r15 = (byte) r15     // Catch:{ all -> 0x0121 }
            r7 = 1106(0x452, float:1.55E-42)
            short r7 = (short) r7     // Catch:{ all -> 0x0121 }
            r16 = 578(0x242, float:8.1E-43)
            byte r12 = r6[r16]     // Catch:{ all -> 0x0121 }
            int r12 = -r12
            short r12 = (short) r12     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r15, r7, r12, r11)     // Catch:{ all -> 0x0121 }
            r11 = r11[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0121 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0121 }
            byte r12 = r6[r5]     // Catch:{ all -> 0x0121 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0121 }
            r15 = r12 | 1090(0x442, float:1.527E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x0121 }
            r17 = 12
            byte r5 = r6[r17]     // Catch:{ all -> 0x0121 }
            short r5 = (short) r5     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r12, r15, r5, r13)     // Catch:{ all -> 0x0121 }
            r5 = r13[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0121 }
            byte r12 = r6[r9]     // Catch:{ all -> 0x0121 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0121 }
            r13 = 633(0x279, float:8.87E-43)
            byte r15 = r6[r13]     // Catch:{ all -> 0x0121 }
            short r15 = (short) r15     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r12, r10, r15, r13)     // Catch:{ all -> 0x0121 }
            r12 = r13[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0121 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0121 }
            java.lang.Class[] r13 = new java.lang.Class[r8]     // Catch:{ all -> 0x0121 }
            r13[r3] = r12     // Catch:{ all -> 0x0121 }
            java.lang.reflect.Method r5 = r11.getMethod(r5, r13)     // Catch:{ all -> 0x0121 }
            r11 = 0
            java.lang.Object r5 = r5.invoke(r11, r14)     // Catch:{ all -> 0x0121 }
            byte r12 = r6[r9]     // Catch:{ all -> 0x0121 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0121 }
            byte r13 = r6[r16]     // Catch:{ all -> 0x0121 }
            int r13 = -r13
            short r13 = (short) r13     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r12, r7, r13, r14)     // Catch:{ all -> 0x0121 }
            r7 = r14[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0121 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0121 }
            r12 = 49
            byte r12 = r6[r12]     // Catch:{ all -> 0x0121 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0121 }
            r13 = 1084(0x43c, float:1.519E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x0121 }
            r14 = 6
            byte r6 = r6[r14]     // Catch:{ all -> 0x0121 }
            short r6 = (short) r6     // Catch:{ all -> 0x0121 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0121 }
            z(r12, r13, r6, r14)     // Catch:{ all -> 0x0121 }
            r6 = r14[r3]     // Catch:{ all -> 0x0121 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0121 }
            java.lang.reflect.Method r6 = r7.getMethod(r6, r11)     // Catch:{ all -> 0x0121 }
            java.lang.Object r5 = r6.invoke(r5, r11)     // Catch:{ all -> 0x0121 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ all -> 0x0121 }
            int r5 = r5.intValue()     // Catch:{ all -> 0x0121 }
            r1[r4] = r5
            int r4 = r4 + r8
            r5 = 38
            r7 = 4
            r13 = 633(0x279, float:8.87E-43)
            goto L_0x0086
        L_0x0121:
            r0 = move-exception
            goto L_0x02ba
        L_0x0124:
            int r4 = r3 + 1
            r5 = 35
            r0 = r1[r3]     // Catch:{ all -> 0x014f }
            int r0 = r2.d(r0)     // Catch:{ all -> 0x014f }
            r3 = 36
            r6 = 28
            r7 = 21
            r10 = 19
            r11 = 44
            r12 = 5
            switch(r0) {
                case -32: goto L_0x0293;
                case -31: goto L_0x0280;
                case -30: goto L_0x027c;
                case -29: goto L_0x0264;
                case -28: goto L_0x0249;
                case -27: goto L_0x0243;
                case -26: goto L_0x023d;
                case -25: goto L_0x022e;
                case -24: goto L_0x021d;
                case -23: goto L_0x0216;
                case -22: goto L_0x0208;
                case -21: goto L_0x01ff;
                case -20: goto L_0x01fa;
                case -19: goto L_0x01f5;
                case -18: goto L_0x01e8;
                case -17: goto L_0x01d9;
                case -16: goto L_0x01cf;
                case -15: goto L_0x01cb;
                case -14: goto L_0x01ca;
                case -13: goto L_0x01a8;
                case -12: goto L_0x019e;
                case -11: goto L_0x018f;
                case -10: goto L_0x0189;
                case -9: goto L_0x017a;
                case -8: goto L_0x016b;
                case -7: goto L_0x0165;
                case -6: goto L_0x0162;
                case -5: goto L_0x0160;
                case -4: goto L_0x015e;
                case -3: goto L_0x0155;
                case -2: goto L_0x0144;
                case -1: goto L_0x0141;
                default: goto L_0x013c;
            }     // Catch:{ all -> 0x014f }
        L_0x013c:
            r6 = 2
            r12 = 6
            r13 = 4
            goto L_0x025f
        L_0x0141:
            r3 = 16
            goto L_0x0124
        L_0x0144:
            boolean r0 = com.facetec.sdk.cp.a()     // Catch:{ all -> 0x014f }
            r2.f10849c = r0     // Catch:{ all -> 0x014f }
            r3 = 6
        L_0x014b:
            r2.d(r3)     // Catch:{ all -> 0x014f }
            goto L_0x013c
        L_0x014f:
            r0 = move-exception
            r6 = 2
            r12 = 6
            r13 = 4
            goto L_0x029a
        L_0x0155:
            r2.d(r11)     // Catch:{ all -> 0x014f }
            int r0 = r2.f10848b     // Catch:{ all -> 0x014f }
            if (r0 != 0) goto L_0x025f
            r3 = 4
            goto L_0x0124
        L_0x015e:
            r3 = 5
            goto L_0x0124
        L_0x0160:
            r3 = 6
            goto L_0x0124
        L_0x0162:
            r3 = 35
            goto L_0x0124
        L_0x0165:
            com.facetec.sdk.bh$e r0 = com.facetec.sdk.bh.e.NEVER_VALIDATED     // Catch:{ all -> 0x014f }
            r2.f10855i = r0     // Catch:{ all -> 0x014f }
            r3 = 4
            goto L_0x014b
        L_0x016b:
            r2.f10849c = r8     // Catch:{ all -> 0x014f }
            r2.d(r8)     // Catch:{ all -> 0x014f }
            r2.d(r12)     // Catch:{ all -> 0x014f }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x014f }
            com.facetec.sdk.bh$e r0 = (com.facetec.sdk.bh.e) r0     // Catch:{ all -> 0x014f }
            f10066g = r0     // Catch:{ all -> 0x014f }
            goto L_0x013c
        L_0x017a:
            r2.f10849c = r8     // Catch:{ all -> 0x014f }
            r2.d(r8)     // Catch:{ all -> 0x014f }
            r2.d(r12)     // Catch:{ all -> 0x014f }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x014f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x014f }
            f10061b = r0     // Catch:{ all -> 0x014f }
            goto L_0x013c
        L_0x0189:
            com.facetec.sdk.bh$b r0 = com.facetec.sdk.bh.b.NONE     // Catch:{ all -> 0x014f }
            r2.f10855i = r0     // Catch:{ all -> 0x014f }
            r3 = 4
            goto L_0x014b
        L_0x018f:
            r2.f10849c = r8     // Catch:{ all -> 0x014f }
            r2.d(r8)     // Catch:{ all -> 0x014f }
            r2.d(r12)     // Catch:{ all -> 0x014f }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x014f }
            com.facetec.sdk.bh$b r0 = (com.facetec.sdk.bh.b) r0     // Catch:{ all -> 0x014f }
            f10073o = r0     // Catch:{ all -> 0x014f }
            goto L_0x013c
        L_0x019e:
            com.facetec.sdk.y0 r0 = new com.facetec.sdk.y0     // Catch:{ all -> 0x014f }
            r3 = 2
            r0.<init>(r3)     // Catch:{ all -> 0x014f }
            r2.f10855i = r0     // Catch:{ all -> 0x014f }
            r3 = 4
            goto L_0x014b
        L_0x01a8:
            r2.f10849c = r8     // Catch:{ all -> 0x01c7 }
            r2.d(r8)     // Catch:{ all -> 0x01c7 }
            r2.d(r12)     // Catch:{ all -> 0x01c7 }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x01c7 }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ all -> 0x01c7 }
            com.facetec.sdk.db r0 = com.facetec.sdk.db.e(r0)     // Catch:{ all -> 0x01c7 }
            r2.f10855i = r0     // Catch:{ all -> 0x01c7 }
            r13 = 4
            r2.d(r13)     // Catch:{ all -> 0x01c2 }
        L_0x01be:
            r6 = 2
        L_0x01bf:
            r12 = 6
            goto L_0x025f
        L_0x01c2:
            r0 = move-exception
        L_0x01c3:
            r6 = 2
        L_0x01c4:
            r12 = 6
            goto L_0x029a
        L_0x01c7:
            r0 = move-exception
            r13 = 4
            goto L_0x01c3
        L_0x01ca:
            return
        L_0x01cb:
            r3 = 21
            goto L_0x0124
        L_0x01cf:
            r13 = 4
            int r0 = x     // Catch:{ all -> 0x01c2 }
            r2.f10849c = r0     // Catch:{ all -> 0x01c2 }
            r3 = 6
        L_0x01d5:
            r2.d(r3)     // Catch:{ all -> 0x01c2 }
            goto L_0x01be
        L_0x01d9:
            r13 = 4
            r2.f10849c = r8     // Catch:{ all -> 0x01c2 }
            r2.d(r8)     // Catch:{ all -> 0x01c2 }
            r3 = 2
            r2.d(r3)     // Catch:{ all -> 0x01c2 }
            int r0 = r2.f10848b     // Catch:{ all -> 0x01c2 }
            f10080v = r0     // Catch:{ all -> 0x01c2 }
            goto L_0x01be
        L_0x01e8:
            r13 = 4
            r0 = 7
            r2.d(r0)     // Catch:{ all -> 0x01c2 }
            int r0 = r2.f10848b     // Catch:{ all -> 0x01c2 }
            if (r0 != 0) goto L_0x025f
            r3 = 28
            goto L_0x0124
        L_0x01f5:
            r13 = 4
            r3 = 57
            goto L_0x0124
        L_0x01fa:
            r13 = 4
            r3 = 55
            goto L_0x0124
        L_0x01ff:
            r13 = 4
            r2.d(r6)     // Catch:{ all -> 0x01c2 }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x01c2 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x01c2 }
            throw r0     // Catch:{ all -> 0x01c2 }
        L_0x0208:
            r13 = 4
            r2.d(r11)     // Catch:{ all -> 0x01c2 }
            int r0 = r2.f10848b     // Catch:{ all -> 0x01c2 }
            if (r0 != 0) goto L_0x025f
            r0 = 34
            r3 = 34
            goto L_0x0124
        L_0x0216:
            r13 = 4
            int r0 = f10080v     // Catch:{ all -> 0x01c2 }
            r2.f10849c = r0     // Catch:{ all -> 0x01c2 }
            r3 = 6
            goto L_0x01d5
        L_0x021d:
            r13 = 4
            r2.f10849c = r8     // Catch:{ all -> 0x01c2 }
            r2.d(r8)     // Catch:{ all -> 0x01c2 }
            r6 = 2
            r2.d(r6)     // Catch:{ all -> 0x022c }
            int r0 = r2.f10848b     // Catch:{ all -> 0x022c }
            x = r0     // Catch:{ all -> 0x022c }
            goto L_0x01bf
        L_0x022c:
            r0 = move-exception
            goto L_0x01c4
        L_0x022e:
            r6 = 2
            r13 = 4
            r2.d(r11)     // Catch:{ all -> 0x022c }
            int r0 = r2.f10848b     // Catch:{ all -> 0x022c }
            if (r0 != 0) goto L_0x025f
            r0 = 42
            r3 = 42
            goto L_0x0124
        L_0x023d:
            r6 = 2
            r13 = 4
            r3 = 52
            goto L_0x0124
        L_0x0243:
            r6 = 2
            r13 = 4
            r3 = 50
            goto L_0x0124
        L_0x0249:
            r6 = 2
            r13 = 4
            r2.f10849c = r8     // Catch:{ all -> 0x022c }
            r2.d(r8)     // Catch:{ all -> 0x022c }
            r2.d(r12)     // Catch:{ all -> 0x022c }
            java.lang.Object r0 = r2.j     // Catch:{ all -> 0x022c }
            int r0 = r0.hashCode()     // Catch:{ all -> 0x022c }
            r2.f10849c = r0     // Catch:{ all -> 0x022c }
            r12 = 6
            r2.d(r12)     // Catch:{ all -> 0x0262 }
        L_0x025f:
            r3 = r4
            goto L_0x0124
        L_0x0262:
            r0 = move-exception
            goto L_0x029a
        L_0x0264:
            r6 = 2
            r12 = 6
            r13 = 4
            r2.d(r3)     // Catch:{ all -> 0x0262 }
            int r0 = r2.f10848b     // Catch:{ all -> 0x0262 }
            r3 = 14
            if (r0 == r3) goto L_0x0274
            r3 = 22
            if (r0 == r3) goto L_0x0278
        L_0x0274:
            r3 = 19
            goto L_0x0124
        L_0x0278:
            r3 = 44
            goto L_0x0124
        L_0x027c:
            r3 = 49
            goto L_0x0124
        L_0x0280:
            r6 = 2
            r12 = 6
            r13 = 4
            r2.d(r3)     // Catch:{ all -> 0x0262 }
            int r0 = r2.f10848b     // Catch:{ all -> 0x0262 }
            if (r0 == r10) goto L_0x028c
            if (r0 == r7) goto L_0x028f
        L_0x028c:
            r3 = 1
            goto L_0x0124
        L_0x028f:
            r3 = 30
            goto L_0x0124
        L_0x0293:
            r6 = 2
            r12 = 6
            r13 = 4
            r3 = 54
            goto L_0x0124
        L_0x029a:
            r3 = 31
            if (r4 < r3) goto L_0x02a7
            if (r4 > r5) goto L_0x02a7
            r3 = 29
            r3 = 49
            r4 = 29
            goto L_0x02b1
        L_0x02a7:
            r3 = 45
            if (r4 < r3) goto L_0x02b9
            r3 = 49
            if (r4 > r3) goto L_0x02b9
            r4 = 43
        L_0x02b1:
            r2.f10855i = r0
            r0 = 39
            r2.d(r0)
            goto L_0x025f
        L_0x02b9:
            throw r0
        L_0x02ba:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02c1
            throw r1
        L_0x02c1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.a():void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x018f, code lost:
        r1.d(r2);
     */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x022a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0235 A[ADDED_TO_REGION, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(android.content.Context r18, com.facetec.sdk.FaceTecSDK.InitializeCallback r19) {
        /*
            com.facetec.sdk.dn r1 = new com.facetec.sdk.dn
            r0 = r18
            r2 = r19
            r1.<init>(r0, r2)
            int r0 = f10058C
            int r2 = r0 + 3
            byte r2 = (byte) r2
            r3 = 673(0x2a1, float:9.43E-43)
            short r3 = (short) r3
            r4 = 133(0x85, float:1.86E-43)
            short r4 = (short) r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            z(r2, r3, r4, r6)
            r2 = 0
            r3 = r6[r2]
            java.lang.String r3 = (java.lang.String) r3
            r4 = 4
            int r6 = r0 + 4
            byte r6 = (byte) r6
            r7 = 1125(0x465, float:1.576E-42)
            short r7 = (short) r7
            byte[] r8 = f10059D
            r9 = 38
            byte r10 = r8[r9]
            short r10 = (short) r10
            java.lang.Object[] r11 = new java.lang.Object[r5]
            z(r6, r7, r10, r11)
            r6 = r11[r2]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            r10[r2] = r6     // Catch:{ all -> 0x0125 }
            r6 = 30
            byte r11 = r8[r6]     // Catch:{ all -> 0x0125 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0125 }
            r12 = 633(0x279, float:8.87E-43)
            byte r13 = r8[r12]     // Catch:{ all -> 0x0125 }
            short r13 = (short) r13     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r11, r7, r13, r14)     // Catch:{ all -> 0x0125 }
            r11 = r14[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0125 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0125 }
            r13 = 60
            byte r13 = r8[r13]     // Catch:{ all -> 0x0125 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0125 }
            r0 = r0 | 1040(0x410, float:1.457E-42)
            short r0 = (short) r0     // Catch:{ all -> 0x0125 }
            byte r14 = r8[r4]     // Catch:{ all -> 0x0125 }
            short r14 = (short) r14     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r13, r0, r14, r15)     // Catch:{ all -> 0x0125 }
            r0 = r15[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0125 }
            byte r13 = r8[r6]     // Catch:{ all -> 0x0125 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0125 }
            byte r8 = r8[r12]     // Catch:{ all -> 0x0125 }
            short r8 = (short) r8     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r13, r7, r8, r14)     // Catch:{ all -> 0x0125 }
            r8 = r14[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0125 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0125 }
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x0125 }
            r13[r2] = r8     // Catch:{ all -> 0x0125 }
            java.lang.reflect.Method r0 = r11.getMethod(r0, r13)     // Catch:{ all -> 0x0125 }
            java.lang.Object r0 = r0.invoke(r3, r10)     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0125 }
            int r3 = r0.length
            int[] r3 = new int[r3]
            r8 = 0
        L_0x008a:
            int r10 = r0.length
            if (r8 >= r10) goto L_0x0128
            r10 = r0[r8]
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            r13[r2] = r10     // Catch:{ all -> 0x0125 }
            byte[] r10 = f10059D     // Catch:{ all -> 0x0125 }
            byte r14 = r10[r6]     // Catch:{ all -> 0x0125 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0125 }
            r15 = 1106(0x452, float:1.55E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x0125 }
            r16 = 578(0x242, float:8.1E-43)
            byte r4 = r10[r16]     // Catch:{ all -> 0x0125 }
            int r4 = -r4
            short r4 = (short) r4     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r14, r15, r4, r11)     // Catch:{ all -> 0x0125 }
            r4 = r11[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0125 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0125 }
            byte r11 = r10[r9]     // Catch:{ all -> 0x0125 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0125 }
            r14 = r11 | 1090(0x442, float:1.527E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0125 }
            r17 = 12
            byte r9 = r10[r17]     // Catch:{ all -> 0x0125 }
            short r9 = (short) r9     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r11, r14, r9, r12)     // Catch:{ all -> 0x0125 }
            r9 = r12[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0125 }
            byte r11 = r10[r6]     // Catch:{ all -> 0x0125 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0125 }
            r12 = 633(0x279, float:8.87E-43)
            byte r14 = r10[r12]     // Catch:{ all -> 0x0125 }
            short r14 = (short) r14     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r11, r7, r14, r12)     // Catch:{ all -> 0x0125 }
            r11 = r12[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0125 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0125 }
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0125 }
            r12[r2] = r11     // Catch:{ all -> 0x0125 }
            java.lang.reflect.Method r4 = r4.getMethod(r9, r12)     // Catch:{ all -> 0x0125 }
            r9 = 0
            java.lang.Object r4 = r4.invoke(r9, r13)     // Catch:{ all -> 0x0125 }
            byte r11 = r10[r6]     // Catch:{ all -> 0x0125 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0125 }
            byte r12 = r10[r16]     // Catch:{ all -> 0x0125 }
            int r12 = -r12
            short r12 = (short) r12     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r11, r15, r12, r13)     // Catch:{ all -> 0x0125 }
            r11 = r13[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0125 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0125 }
            r12 = 49
            byte r12 = r10[r12]     // Catch:{ all -> 0x0125 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0125 }
            r13 = 1084(0x43c, float:1.519E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x0125 }
            r14 = 6
            byte r10 = r10[r14]     // Catch:{ all -> 0x0125 }
            short r10 = (short) r10     // Catch:{ all -> 0x0125 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0125 }
            z(r12, r13, r10, r14)     // Catch:{ all -> 0x0125 }
            r10 = r14[r2]     // Catch:{ all -> 0x0125 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0125 }
            java.lang.reflect.Method r10 = r11.getMethod(r10, r9)     // Catch:{ all -> 0x0125 }
            java.lang.Object r4 = r10.invoke(r4, r9)     // Catch:{ all -> 0x0125 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0125 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0125 }
            r3[r8] = r4
            int r8 = r8 + r5
            r4 = 4
            r9 = 38
            r12 = 633(0x279, float:8.87E-43)
            goto L_0x008a
        L_0x0125:
            r0 = move-exception
            goto L_0x0236
        L_0x0128:
            int r4 = r2 + 1
            r6 = 39
            r7 = 26
            r0 = r3[r2]     // Catch:{ all -> 0x0223 }
            int r0 = r1.d(r0)     // Catch:{ all -> 0x0223 }
            r2 = 36
            r8 = 2
            r9 = 5
            switch(r0) {
                case -20: goto L_0x0128;
                case -19: goto L_0x020e;
                case -18: goto L_0x020b;
                case -17: goto L_0x0205;
                case -16: goto L_0x01f4;
                case -15: goto L_0x01e3;
                case -14: goto L_0x01d7;
                case -13: goto L_0x01c4;
                case -12: goto L_0x01b9;
                case -11: goto L_0x01b4;
                case -10: goto L_0x01b0;
                case -9: goto L_0x01a1;
                case -8: goto L_0x0193;
                case -7: goto L_0x0189;
                case -6: goto L_0x0188;
                case -5: goto L_0x0185;
                case -4: goto L_0x0181;
                case -3: goto L_0x0169;
                case -2: goto L_0x0141;
                case -1: goto L_0x013f;
                default: goto L_0x013b;
            }
        L_0x013b:
            r9 = 6
            r10 = 4
            goto L_0x01f1
        L_0x013f:
            r2 = 6
            goto L_0x0128
        L_0x0141:
            r1.f10849c = r8     // Catch:{ all -> 0x0166 }
            r1.d(r5)     // Catch:{ all -> 0x0166 }
            r1.d(r9)     // Catch:{ all -> 0x0166 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x0166 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0166 }
            r1.d(r9)     // Catch:{ all -> 0x0166 }
            java.lang.Object r2 = r1.j     // Catch:{ all -> 0x0166 }
            com.facetec.sdk.FaceTecSDK$InitializeCallback r2 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r2     // Catch:{ all -> 0x0166 }
            com.facetec.sdk.w0 r8 = new com.facetec.sdk.w0     // Catch:{ all -> 0x0166 }
            r8.<init>(r0, r2)     // Catch:{ all -> 0x0166 }
            r1.f10855i = r8     // Catch:{ all -> 0x0166 }
            r10 = 4
            r1.d(r10)     // Catch:{ all -> 0x0162 }
        L_0x015f:
            r9 = 6
            goto L_0x01f1
        L_0x0162:
            r0 = move-exception
        L_0x0163:
            r9 = 6
            goto L_0x0226
        L_0x0166:
            r0 = move-exception
            r10 = 4
            goto L_0x0163
        L_0x0169:
            r10 = 4
            r1.f10849c = r8     // Catch:{ all -> 0x0162 }
            r1.d(r5)     // Catch:{ all -> 0x0162 }
            r1.d(r9)     // Catch:{ all -> 0x0162 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x0162 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0162 }
            r1.d(r9)     // Catch:{ all -> 0x0162 }
            java.lang.Object r2 = r1.j     // Catch:{ all -> 0x0162 }
            com.facetec.sdk.au$b r2 = (com.facetec.sdk.au.b) r2     // Catch:{ all -> 0x0162 }
            com.facetec.sdk.au.d(r0, r2)     // Catch:{ all -> 0x0162 }
            goto L_0x015f
        L_0x0181:
            r10 = 4
            r2 = 11
            goto L_0x0128
        L_0x0185:
            r2 = 26
            goto L_0x0128
        L_0x0188:
            return
        L_0x0189:
            r10 = 4
            int r0 = x     // Catch:{ all -> 0x0162 }
            r1.f10849c = r0     // Catch:{ all -> 0x0162 }
            r2 = 6
        L_0x018f:
            r1.d(r2)     // Catch:{ all -> 0x0162 }
            goto L_0x015f
        L_0x0193:
            r10 = 4
            r1.f10849c = r5     // Catch:{ all -> 0x0162 }
            r1.d(r5)     // Catch:{ all -> 0x0162 }
            r1.d(r8)     // Catch:{ all -> 0x0162 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x0162 }
            f10080v = r0     // Catch:{ all -> 0x0162 }
            goto L_0x015f
        L_0x01a1:
            r10 = 4
            r0 = 7
            r1.d(r0)     // Catch:{ all -> 0x0162 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x0162 }
            if (r0 != 0) goto L_0x01f1
            r0 = 19
            r2 = 19
            goto L_0x0128
        L_0x01b0:
            r2 = 39
            goto L_0x0128
        L_0x01b4:
            r10 = 4
            r2 = 37
            goto L_0x0128
        L_0x01b9:
            r10 = 4
            r0 = 28
            r1.d(r0)     // Catch:{ all -> 0x0162 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x0162 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0162 }
            throw r0     // Catch:{ all -> 0x0162 }
        L_0x01c4:
            r10 = 4
            r1.f10849c = r5     // Catch:{ all -> 0x0162 }
            r1.d(r5)     // Catch:{ all -> 0x0162 }
            r1.d(r9)     // Catch:{ all -> 0x0162 }
            java.lang.Object r0 = r1.j     // Catch:{ all -> 0x0162 }
            int r0 = r0.hashCode()     // Catch:{ all -> 0x0162 }
            r1.f10849c = r0     // Catch:{ all -> 0x0162 }
            r2 = 6
            goto L_0x018f
        L_0x01d7:
            r10 = 4
            int r0 = f10080v     // Catch:{ all -> 0x0162 }
            r1.f10849c = r0     // Catch:{ all -> 0x0162 }
            r9 = 6
            r1.d(r9)     // Catch:{ all -> 0x01e1 }
            goto L_0x01f1
        L_0x01e1:
            r0 = move-exception
            goto L_0x0226
        L_0x01e3:
            r9 = 6
            r10 = 4
            r1.f10849c = r5     // Catch:{ all -> 0x01e1 }
            r1.d(r5)     // Catch:{ all -> 0x01e1 }
            r1.d(r8)     // Catch:{ all -> 0x01e1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x01e1 }
            x = r0     // Catch:{ all -> 0x01e1 }
        L_0x01f1:
            r2 = r4
            goto L_0x0128
        L_0x01f4:
            r9 = 6
            r10 = 4
            r0 = 44
            r1.d(r0)     // Catch:{ all -> 0x01e1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x01e1 }
            if (r0 != 0) goto L_0x01f1
            r0 = 34
            r2 = 34
            goto L_0x0128
        L_0x0205:
            r9 = 6
            r10 = 4
            r2 = 35
            goto L_0x0128
        L_0x020b:
            r2 = 1
            goto L_0x0128
        L_0x020e:
            r9 = 6
            r10 = 4
            r1.d(r2)     // Catch:{ all -> 0x01e1 }
            int r0 = r1.f10848b     // Catch:{ all -> 0x01e1 }
            r2 = 21
            if (r0 == 0) goto L_0x0128
            if (r0 == r5) goto L_0x021d
            goto L_0x0128
        L_0x021d:
            r0 = 9
            r2 = 9
            goto L_0x0128
        L_0x0223:
            r0 = move-exception
            r9 = 6
            r10 = 4
        L_0x0226:
            r2 = 22
            if (r4 < r2) goto L_0x0235
            if (r4 > r7) goto L_0x0235
            r1.f10855i = r0
            r1.d(r6)
            r2 = 20
            goto L_0x0128
        L_0x0235:
            throw r0
        L_0x0236:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x023d
            throw r1
        L_0x023d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.a(android.content.Context, com.facetec.sdk.FaceTecSDK$InitializeCallback):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x016a, code lost:
        r1.d(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01fe, code lost:
        r1.d(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0362, code lost:
        r0 = r3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x039f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x03ac A[ADDED_TO_REGION, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.facetec.sdk.FaceTecSDK.InitializeCallback r24) {
        /*
            com.facetec.sdk.dn r7 = new com.facetec.sdk.dn
            r1 = r7
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r1.<init>(r2, r3, r4, r5, r6)
            int r0 = f10058C
            r1 = 3
            int r2 = r0 + 3
            byte r2 = (byte) r2
            r3 = 992(0x3e0, float:1.39E-42)
            short r3 = (short) r3
            r4 = 319(0x13f, float:4.47E-43)
            short r4 = (short) r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            z(r2, r3, r4, r6)
            r2 = 0
            r3 = r6[r2]
            java.lang.String r3 = (java.lang.String) r3
            r4 = 4
            int r6 = r0 + 4
            byte r6 = (byte) r6
            r8 = 1125(0x465, float:1.576E-42)
            short r8 = (short) r8
            byte[] r9 = f10059D
            r10 = 38
            byte r11 = r9[r10]
            short r11 = (short) r11
            java.lang.Object[] r12 = new java.lang.Object[r5]
            z(r6, r8, r11, r12)
            r6 = r12[r2]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            r11[r2] = r6     // Catch:{ all -> 0x012d }
            r6 = 30
            byte r12 = r9[r6]     // Catch:{ all -> 0x012d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x012d }
            r13 = 633(0x279, float:8.87E-43)
            byte r14 = r9[r13]     // Catch:{ all -> 0x012d }
            short r14 = (short) r14     // Catch:{ all -> 0x012d }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r12, r8, r14, r15)     // Catch:{ all -> 0x012d }
            r12 = r15[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x012d }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x012d }
            r14 = 60
            byte r14 = r9[r14]     // Catch:{ all -> 0x012d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x012d }
            r0 = r0 | 1040(0x410, float:1.457E-42)
            short r0 = (short) r0     // Catch:{ all -> 0x012d }
            byte r15 = r9[r4]     // Catch:{ all -> 0x012d }
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r14, r0, r15, r1)     // Catch:{ all -> 0x012d }
            r0 = r1[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x012d }
            byte r1 = r9[r6]     // Catch:{ all -> 0x012d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x012d }
            byte r9 = r9[r13]     // Catch:{ all -> 0x012d }
            short r9 = (short) r9     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r1, r8, r9, r14)     // Catch:{ all -> 0x012d }
            r1 = r14[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x012d }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x012d }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x012d }
            r9[r2] = r1     // Catch:{ all -> 0x012d }
            java.lang.reflect.Method r0 = r12.getMethod(r0, r9)     // Catch:{ all -> 0x012d }
            java.lang.Object r0 = r0.invoke(r3, r11)     // Catch:{ all -> 0x012d }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x012d }
            int r1 = r0.length
            int[] r1 = new int[r1]
            r3 = 0
        L_0x0092:
            int r9 = r0.length
            r11 = 12
            if (r3 >= r9) goto L_0x0130
            r9 = r0[r3]
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            r14[r2] = r9     // Catch:{ all -> 0x012d }
            byte[] r9 = f10059D     // Catch:{ all -> 0x012d }
            byte r15 = r9[r6]     // Catch:{ all -> 0x012d }
            byte r15 = (byte) r15     // Catch:{ all -> 0x012d }
            r4 = 1106(0x452, float:1.55E-42)
            short r4 = (short) r4     // Catch:{ all -> 0x012d }
            r16 = 578(0x242, float:8.1E-43)
            byte r12 = r9[r16]     // Catch:{ all -> 0x012d }
            int r12 = -r12
            short r12 = (short) r12     // Catch:{ all -> 0x012d }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r15, r4, r12, r13)     // Catch:{ all -> 0x012d }
            r12 = r13[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x012d }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x012d }
            byte r13 = r9[r10]     // Catch:{ all -> 0x012d }
            byte r13 = (byte) r13     // Catch:{ all -> 0x012d }
            r15 = r13 | 1090(0x442, float:1.527E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            byte r11 = r9[r11]     // Catch:{ all -> 0x012d }
            short r11 = (short) r11     // Catch:{ all -> 0x012d }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r13, r15, r11, r10)     // Catch:{ all -> 0x012d }
            r10 = r10[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x012d }
            byte r11 = r9[r6]     // Catch:{ all -> 0x012d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x012d }
            r13 = 633(0x279, float:8.87E-43)
            byte r15 = r9[r13]     // Catch:{ all -> 0x012d }
            short r15 = (short) r15     // Catch:{ all -> 0x012d }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r11, r8, r15, r13)     // Catch:{ all -> 0x012d }
            r11 = r13[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x012d }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x012d }
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x012d }
            r13[r2] = r11     // Catch:{ all -> 0x012d }
            java.lang.reflect.Method r10 = r12.getMethod(r10, r13)     // Catch:{ all -> 0x012d }
            r11 = 0
            java.lang.Object r10 = r10.invoke(r11, r14)     // Catch:{ all -> 0x012d }
            byte r12 = r9[r6]     // Catch:{ all -> 0x012d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x012d }
            byte r13 = r9[r16]     // Catch:{ all -> 0x012d }
            int r13 = -r13
            short r13 = (short) r13     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r12, r4, r13, r14)     // Catch:{ all -> 0x012d }
            r4 = r14[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x012d }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x012d }
            r12 = 49
            byte r12 = r9[r12]     // Catch:{ all -> 0x012d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x012d }
            r13 = 1084(0x43c, float:1.519E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x012d }
            r14 = 6
            byte r9 = r9[r14]     // Catch:{ all -> 0x012d }
            short r9 = (short) r9     // Catch:{ all -> 0x012d }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x012d }
            z(r12, r13, r9, r14)     // Catch:{ all -> 0x012d }
            r9 = r14[r2]     // Catch:{ all -> 0x012d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x012d }
            java.lang.reflect.Method r4 = r4.getMethod(r9, r11)     // Catch:{ all -> 0x012d }
            java.lang.Object r4 = r4.invoke(r10, r11)     // Catch:{ all -> 0x012d }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x012d }
            int r4 = r4.intValue()     // Catch:{ all -> 0x012d }
            r1[r3] = r4
            int r3 = r3 + r5
            r4 = 4
            r10 = 38
            r13 = 633(0x279, float:8.87E-43)
            goto L_0x0092
        L_0x012d:
            r0 = move-exception
            goto L_0x03ad
        L_0x0130:
            r0 = 0
        L_0x0131:
            int r3 = r0 + 1
            r4 = 86
            r0 = r1[r0]     // Catch:{ all -> 0x015f }
            int r0 = r7.d(r0)     // Catch:{ all -> 0x015f }
            r6 = 91
            r8 = 36
            r9 = 7
            r10 = 2
            r12 = 5
            switch(r0) {
                case -42: goto L_0x0397;
                case -41: goto L_0x0381;
                case -40: goto L_0x037d;
                case -39: goto L_0x0367;
                case -38: goto L_0x0323;
                case -37: goto L_0x0317;
                case -36: goto L_0x0311;
                case -35: goto L_0x030b;
                case -34: goto L_0x02fc;
                case -33: goto L_0x02ec;
                case -32: goto L_0x02de;
                case -31: goto L_0x02d9;
                case -30: goto L_0x02d4;
                case -29: goto L_0x02c8;
                case -28: goto L_0x02b9;
                case -27: goto L_0x02b1;
                case -26: goto L_0x02ae;
                case -25: goto L_0x0294;
                case -24: goto L_0x028f;
                case -23: goto L_0x0279;
                case -22: goto L_0x023d;
                case -21: goto L_0x0238;
                case -20: goto L_0x0233;
                case -19: goto L_0x0227;
                case -18: goto L_0x0212;
                case -17: goto L_0x0202;
                case -16: goto L_0x01f8;
                case -15: goto L_0x01e8;
                case -14: goto L_0x01cd;
                case -13: goto L_0x01cc;
                case -12: goto L_0x01c7;
                case -11: goto L_0x01c2;
                case -10: goto L_0x01b4;
                case -9: goto L_0x01af;
                case -8: goto L_0x0185;
                case -7: goto L_0x0182;
                case -6: goto L_0x017f;
                case -5: goto L_0x0174;
                case -4: goto L_0x016e;
                case -3: goto L_0x0165;
                case -2: goto L_0x014d;
                case -1: goto L_0x014a;
                default: goto L_0x0145;
            }     // Catch:{ all -> 0x015f }
        L_0x0145:
            r9 = 6
            r10 = 4
            r13 = 3
            goto L_0x0362
        L_0x014a:
            r0 = 51
            goto L_0x0131
        L_0x014d:
            r7.f10849c = r5     // Catch:{ all -> 0x015f }
            r7.d(r5)     // Catch:{ all -> 0x015f }
            r7.d(r10)     // Catch:{ all -> 0x015f }
            int r0 = r7.f10848b     // Catch:{ all -> 0x015f }
            if (r0 == 0) goto L_0x015b
            r0 = 1
            goto L_0x015c
        L_0x015b:
            r0 = 0
        L_0x015c:
            f10069k = r0     // Catch:{ all -> 0x015f }
            goto L_0x0145
        L_0x015f:
            r0 = move-exception
            r9 = 6
            r10 = 4
            r13 = 3
            goto L_0x039b
        L_0x0165:
            com.facetec.sdk.bh$e r0 = f10066g     // Catch:{ all -> 0x015f }
            r7.f10855i = r0     // Catch:{ all -> 0x015f }
            r6 = 4
        L_0x016a:
            r7.d(r6)     // Catch:{ all -> 0x015f }
            goto L_0x0145
        L_0x016e:
            com.facetec.sdk.bh$e r0 = com.facetec.sdk.bh.e.VALIDATED     // Catch:{ all -> 0x015f }
            r7.f10855i = r0     // Catch:{ all -> 0x015f }
            r6 = 4
            goto L_0x016a
        L_0x0174:
            r0 = 11
            r7.d(r0)     // Catch:{ all -> 0x015f }
            int r0 = r7.f10848b     // Catch:{ all -> 0x015f }
            if (r0 != 0) goto L_0x0362
            r0 = 7
            goto L_0x0131
        L_0x017f:
            r0 = 94
            goto L_0x0131
        L_0x0182:
            r0 = 92
            goto L_0x0131
        L_0x0185:
            r13 = 3
            r7.f10849c = r13     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r6 = r7.j     // Catch:{ all -> 0x01aa }
            com.facetec.sdk.FaceTecSDK$InitializeCallback r6 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r6     // Catch:{ all -> 0x01aa }
            r7.d(r10)     // Catch:{ all -> 0x01aa }
            int r8 = r7.f10848b     // Catch:{ all -> 0x01aa }
            if (r8 == 0) goto L_0x01a2
            r8 = 1
            goto L_0x01a3
        L_0x01a2:
            r8 = 0
        L_0x01a3:
            d(r0, r6, r8)     // Catch:{ all -> 0x01aa }
        L_0x01a6:
            r9 = 6
        L_0x01a7:
            r10 = 4
            goto L_0x0362
        L_0x01aa:
            r0 = move-exception
            r9 = 6
        L_0x01ac:
            r10 = 4
            goto L_0x039b
        L_0x01af:
            r13 = 3
            r0 = 54
            goto L_0x0131
        L_0x01b4:
            r13 = 3
            r0 = 14
            r7.d(r0)     // Catch:{ all -> 0x01aa }
            int r0 = r7.f10848b     // Catch:{ all -> 0x01aa }
            if (r0 != 0) goto L_0x0362
            r0 = 16
            goto L_0x0131
        L_0x01c2:
            r13 = 3
            r0 = 17
            goto L_0x0131
        L_0x01c7:
            r13 = 3
            r0 = 21
            goto L_0x0131
        L_0x01cc:
            return
        L_0x01cd:
            r13 = 3
            r7.f10849c = r10     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x01aa }
            r7.d(r10)     // Catch:{ all -> 0x01aa }
            int r6 = r7.f10848b     // Catch:{ all -> 0x01aa }
            if (r6 == 0) goto L_0x01e3
            r6 = 1
            goto L_0x01e4
        L_0x01e3:
            r6 = 0
        L_0x01e4:
            d(r0, r6)     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x01e8:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x01aa }
            f10061b = r0     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x01f8:
            r13 = 3
            com.facetec.sdk.bh$b r0 = com.facetec.sdk.bh.b.LICENSE     // Catch:{ all -> 0x01aa }
            r7.f10855i = r0     // Catch:{ all -> 0x01aa }
            r6 = 4
        L_0x01fe:
            r7.d(r6)     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x0202:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            com.facetec.sdk.bh$b r0 = (com.facetec.sdk.bh.b) r0     // Catch:{ all -> 0x01aa }
            f10073o = r0     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x0212:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x01aa }
            boolean r0 = i((android.content.Context) r0)     // Catch:{ all -> 0x01aa }
            r7.f10849c = r0     // Catch:{ all -> 0x01aa }
            r6 = 6
            goto L_0x01fe
        L_0x0227:
            r13 = 3
            r7.d(r9)     // Catch:{ all -> 0x01aa }
            int r0 = r7.f10848b     // Catch:{ all -> 0x01aa }
            if (r0 != 0) goto L_0x0362
            r0 = 31
            goto L_0x0131
        L_0x0233:
            r13 = 3
            r0 = 66
            goto L_0x0131
        L_0x0238:
            r13 = 3
            r0 = 41
            goto L_0x0131
        L_0x023d:
            r13 = 3
            r7.f10849c = r12     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            r15 = r0
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            r16 = r0
            android.content.Context r16 = (android.content.Context) r16     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            r17 = r0
            com.facetec.sdk.FaceTecSDK$InitializeCallback r17 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r17     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            r18 = r0
            java.lang.String r18 = (java.lang.String) r18     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19     // Catch:{ all -> 0x01aa }
            com.facetec.sdk.x0 r0 = new com.facetec.sdk.x0     // Catch:{ all -> 0x01aa }
            r14 = r0
            r14.<init>(r15, r16, r17, r18, r19)     // Catch:{ all -> 0x01aa }
            r7.f10855i = r0     // Catch:{ all -> 0x01aa }
            r6 = 4
            goto L_0x01fe
        L_0x0279:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ all -> 0x01aa }
            com.facetec.sdk.db r0 = com.facetec.sdk.db.d(r0)     // Catch:{ all -> 0x01aa }
            r7.f10855i = r0     // Catch:{ all -> 0x01aa }
            r6 = 4
            goto L_0x01fe
        L_0x028f:
            r13 = 3
            r0 = 46
            goto L_0x0131
        L_0x0294:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r12)     // Catch:{ all -> 0x01aa }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x01aa }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x01aa }
            com.facetec.sdk.L r6 = new com.facetec.sdk.L     // Catch:{ all -> 0x01aa }
            r8 = 4
            r6.<init>(r0, r8)     // Catch:{ all -> 0x01aa }
            r7.f10855i = r6     // Catch:{ all -> 0x01aa }
            r7.d(r8)     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x02ae:
            r0 = 1
            goto L_0x0131
        L_0x02b1:
            r13 = 3
            int r0 = x     // Catch:{ all -> 0x01aa }
            r7.f10849c = r0     // Catch:{ all -> 0x01aa }
            r6 = 6
            goto L_0x01fe
        L_0x02b9:
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x01aa }
            r7.d(r5)     // Catch:{ all -> 0x01aa }
            r7.d(r10)     // Catch:{ all -> 0x01aa }
            int r0 = r7.f10848b     // Catch:{ all -> 0x01aa }
            f10080v = r0     // Catch:{ all -> 0x01aa }
            goto L_0x01a6
        L_0x02c8:
            r13 = 3
            r7.d(r9)     // Catch:{ all -> 0x01aa }
            int r0 = r7.f10848b     // Catch:{ all -> 0x01aa }
            if (r0 != 0) goto L_0x0362
            r0 = 64
            goto L_0x0131
        L_0x02d4:
            r13 = 3
            r0 = 65
            goto L_0x0131
        L_0x02d9:
            r13 = 3
            r0 = 8
            goto L_0x0131
        L_0x02de:
            r13 = 3
            int r0 = f10080v     // Catch:{ all -> 0x01aa }
            r7.f10849c = r0     // Catch:{ all -> 0x01aa }
            r9 = 6
            r7.d(r9)     // Catch:{ all -> 0x02e9 }
            goto L_0x01a7
        L_0x02e9:
            r0 = move-exception
            goto L_0x01ac
        L_0x02ec:
            r9 = 6
            r13 = 3
            r7.f10849c = r5     // Catch:{ all -> 0x02e9 }
            r7.d(r5)     // Catch:{ all -> 0x02e9 }
            r7.d(r10)     // Catch:{ all -> 0x02e9 }
            int r0 = r7.f10848b     // Catch:{ all -> 0x02e9 }
            x = r0     // Catch:{ all -> 0x02e9 }
            goto L_0x01a7
        L_0x02fc:
            r9 = 6
            r13 = 3
            r0 = 44
            r7.d(r0)     // Catch:{ all -> 0x02e9 }
            int r0 = r7.f10848b     // Catch:{ all -> 0x02e9 }
            if (r0 != 0) goto L_0x0362
            r0 = 75
            goto L_0x0131
        L_0x030b:
            r9 = 6
            r13 = 3
            r0 = 89
            goto L_0x0131
        L_0x0311:
            r9 = 6
            r13 = 3
            r0 = 87
            goto L_0x0131
        L_0x0317:
            r9 = 6
            r13 = 3
            r0 = 28
            r7.d(r0)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x02e9 }
            throw r0     // Catch:{ all -> 0x02e9 }
        L_0x0323:
            r9 = 6
            r13 = 3
            r7.f10849c = r12     // Catch:{ all -> 0x02e9 }
            r7.d(r5)     // Catch:{ all -> 0x02e9 }
            r7.d(r12)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            r15 = r0
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ all -> 0x02e9 }
            r7.d(r12)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            r16 = r0
            android.content.Context r16 = (android.content.Context) r16     // Catch:{ all -> 0x02e9 }
            r7.d(r12)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            r17 = r0
            com.facetec.sdk.FaceTecSDK$InitializeCallback r17 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r17     // Catch:{ all -> 0x02e9 }
            r7.d(r12)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            r18 = r0
            java.lang.String r18 = (java.lang.String) r18     // Catch:{ all -> 0x02e9 }
            r7.d(r12)     // Catch:{ all -> 0x02e9 }
            java.lang.Object r0 = r7.j     // Catch:{ all -> 0x02e9 }
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19     // Catch:{ all -> 0x02e9 }
            com.facetec.sdk.x0 r0 = new com.facetec.sdk.x0     // Catch:{ all -> 0x02e9 }
            r14 = r0
            r14.<init>(r15, r16, r17, r18, r19)     // Catch:{ all -> 0x02e9 }
            r7.f10855i = r0     // Catch:{ all -> 0x02e9 }
            r10 = 4
            r7.d(r10)     // Catch:{ all -> 0x0365 }
        L_0x0362:
            r0 = r3
            goto L_0x0131
        L_0x0365:
            r0 = move-exception
            goto L_0x039b
        L_0x0367:
            r9 = 6
            r10 = 4
            r13 = 3
            r7.d(r8)     // Catch:{ all -> 0x0365 }
            int r0 = r7.f10848b     // Catch:{ all -> 0x0365 }
            r3 = 77
            if (r0 == 0) goto L_0x0375
            if (r0 == r5) goto L_0x0379
        L_0x0375:
            r0 = 77
            goto L_0x0131
        L_0x0379:
            r0 = 32
            goto L_0x0131
        L_0x037d:
            r0 = 86
            goto L_0x0131
        L_0x0381:
            r9 = 6
            r10 = 4
            r13 = 3
            r7.d(r8)     // Catch:{ all -> 0x0365 }
            int r0 = r7.f10848b     // Catch:{ all -> 0x0365 }
            r3 = 56
            if (r0 == r11) goto L_0x038f
            if (r0 == r6) goto L_0x0393
        L_0x038f:
            r0 = 56
            goto L_0x0131
        L_0x0393:
            r0 = 13
            goto L_0x0131
        L_0x0397:
            r0 = 91
            goto L_0x0131
        L_0x039b:
            r6 = 83
            if (r3 < r6) goto L_0x03ac
            if (r3 > r4) goto L_0x03ac
            r7.f10855i = r0
            r0 = 39
            r7.d(r0)
            r0 = 76
            goto L_0x0131
        L_0x03ac:
            throw r0
        L_0x03ad:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03b4
            throw r1
        L_0x03b4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.facetec.sdk.FaceTecSDK$InitializeCallback):void");
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0038, code lost:
        r5.onCompletion(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if ((!r3) != true) goto L_0x0017;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        if (r3 != false) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void c(boolean r3, android.content.Context r4, com.facetec.sdk.FaceTecSDK.InitializeCallback r5) {
        /*
            int r0 = x
            int r0 = r0 + 31
            int r1 = r0 % 128
            f10080v = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            r0 = 71
            int r0 = r0 / r2
            r3 = r3 ^ r1
            if (r3 == r1) goto L_0x0038
            goto L_0x0017
        L_0x0015:
            if (r3 == 0) goto L_0x0038
        L_0x0017:
            boolean r3 = com.facetec.sdk.cp.a((android.content.Context) r4)     // Catch:{ Exception -> 0x001c }
            goto L_0x001e
        L_0x001c:
            r3 = 0
        L_0x001e:
            if (r3 != 0) goto L_0x002c
            com.facetec.sdk.bh$e r4 = com.facetec.sdk.bh.e.REJECTED
            f10066g = r4
            int r4 = x
            int r4 = r4 + 11
            int r4 = r4 % 128
            f10080v = r4
        L_0x002c:
            f10070l = r1     // Catch:{ all -> 0x0034 }
            r5.onCompletion(r3)     // Catch:{ all -> 0x0034 }
            f10070l = r2
            return
        L_0x0034:
            r3 = move-exception
            f10070l = r2
            throw r3
        L_0x0038:
            r5.onCompletion(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.c(boolean, android.content.Context, com.facetec.sdk.FaceTecSDK$InitializeCallback):void");
    }

    public static FaceTecSDK.CameraPermissionStatus e(Context context) {
        x = (f10080v + 99) % 128;
        if (Build.VERSION.SDK_INT < 23) {
            return FaceTecSDK.CameraPermissionStatus.GRANTED;
        }
        f10080v = (x + 47) % 128;
        if (K.e.a(context, "android.permission.CAMERA") != 0) {
            return FaceTecSDK.CameraPermissionStatus.NOT_YET_REQUESTED;
        }
        FaceTecSDK.CameraPermissionStatus cameraPermissionStatus = FaceTecSDK.CameraPermissionStatus.GRANTED;
        f10080v = (x + 43) % 128;
        return cameraPermissionStatus;
    }

    public static String b() {
        int i6 = x + 11;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            return f10071m;
        }
        throw null;
    }

    private static boolean b(String str) {
        x = (f10080v + 69) % 128;
        if (str != null) {
            try {
                RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----\n", "").replace("-----END PUBLIC KEY-----", ""), 0)));
                f10071m = str.trim();
                x = (f10080v + 69) % 128;
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean e() {
        if (f10064e != FaceTecAuditTrailType.DISABLED) {
            int i6 = x + 69;
            f10080v = i6 % 128;
            return i6 % 2 == 0;
        }
        x = (f10080v + 37) % 128;
        return false;
    }

    public static boolean c(Context context) {
        x = (f10080v + 55) % 128;
        boolean f9 = bz.f(context);
        f10080v = (x + 47) % 128;
        return f9;
    }

    public static void e(FaceTecAuditTrailType faceTecAuditTrailType) {
        int i6 = x + 37;
        f10080v = i6 % 128;
        if (i6 % 2 == 0) {
            b(1508900509, oo.o(), -1508900501, new Object[]{"setAuditTrailType"}, bw.d(), C0515z.c.c(), fm.a());
            if (faceTecAuditTrailType != f10064e) {
                f10064e = faceTecAuditTrailType;
                db.d(new C0514y0(3));
            }
            f10080v = (x + 11) % 128;
            return;
        }
        b(1508900509, oo.o(), -1508900501, new Object[]{"setAuditTrailType"}, bw.d(), C0515z.c.c(), fm.a());
        throw null;
    }

    public static boolean c(Configuration configuration) {
        int i6 = f10080v;
        int i9 = i6 + 33;
        x = i9 % 128;
        int i10 = i9 % 2;
        int i11 = configuration.orientation;
        if (i10 == 0) {
            if (i11 == 4) {
                return true;
            }
        } else if (i11 == 2) {
            return true;
        }
        int i12 = i6 + 117;
        x = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 90 / 0;
        }
        return false;
    }

    public static void c(JSONObject jSONObject) {
        x = (f10080v + 119) % 128;
        if (jSONObject.has("dGVULgo:UY%BjRq4N@@~4(9Bp1)GZ1+{")) {
            x = (f10080v + 123) % 128;
            try {
                bu.a(jSONObject.getString("dGVULgo:UY%BjRq4N@@~4(9Bp1)GZ1+{"));
            } catch (JSONException unused) {
            }
        } else {
            j = jSONObject;
            int i6 = x + 23;
            f10080v = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0398, code lost:
        r0 = 29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0416, code lost:
        r3.d(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0184, code lost:
        r3.d(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0343, code lost:
        r3.d(r6);
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0360 A[Catch:{ all -> 0x0355, all -> 0x034d }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0361 A[Catch:{ all -> 0x0355, all -> 0x034d }] */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0661  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x066c  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x02c5 A[Catch:{ all -> 0x01f0, all -> 0x0175 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x02c6 A[Catch:{ all -> 0x01f0, all -> 0x0175 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object b(java.lang.Object[] r19) {
        /*
            r2 = 0
            r0 = r19[r2]
            r4 = r0
            android.content.Context r4 = (android.content.Context) r4
            r9 = 1
            r0 = r19[r9]
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            r10 = 2
            r0 = r19[r10]
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            r11 = 3
            r0 = r19[r11]
            r7 = r0
            com.facetec.sdk.bj r7 = (com.facetec.sdk.bj) r7
            r12 = 4
            r0 = r19[r12]
            r8 = r0
            com.facetec.sdk.FaceTecSDK$InitializeCallback r8 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r8
            com.facetec.sdk.dn r13 = new com.facetec.sdk.dn
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            int r0 = f10058C
            int r3 = r0 + 3
            byte r3 = (byte) r3
            r4 = r3 | 1588(0x634, float:2.225E-42)
            short r4 = (short) r4
            r5 = r4 & 2970(0xb9a, float:4.162E-42)
            short r5 = (short) r5
            java.lang.Object[] r6 = new java.lang.Object[r9]
            z(r3, r4, r5, r6)
            r3 = r6[r2]
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r0 + 4
            byte r4 = (byte) r4
            r5 = 1125(0x465, float:1.576E-42)
            short r5 = (short) r5
            byte[] r6 = f10059D
            r7 = 38
            byte r8 = r6[r7]
            short r8 = (short) r8
            java.lang.Object[] r14 = new java.lang.Object[r9]
            z(r4, r5, r8, r14)
            r4 = r14[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            r8[r2] = r4     // Catch:{ all -> 0x013d }
            r4 = 30
            byte r14 = r6[r4]     // Catch:{ all -> 0x013d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x013d }
            r15 = 633(0x279, float:8.87E-43)
            byte r11 = r6[r15]     // Catch:{ all -> 0x013d }
            short r11 = (short) r11     // Catch:{ all -> 0x013d }
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r14, r5, r11, r10)     // Catch:{ all -> 0x013d }
            r10 = r10[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x013d }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x013d }
            r11 = 60
            byte r14 = r6[r11]     // Catch:{ all -> 0x013d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x013d }
            r0 = r0 | 1040(0x410, float:1.457E-42)
            short r0 = (short) r0     // Catch:{ all -> 0x013d }
            byte r11 = r6[r12]     // Catch:{ all -> 0x013d }
            short r11 = (short) r11     // Catch:{ all -> 0x013d }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r14, r0, r11, r12)     // Catch:{ all -> 0x013d }
            r0 = r12[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x013d }
            byte r11 = r6[r4]     // Catch:{ all -> 0x013d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x013d }
            byte r6 = r6[r15]     // Catch:{ all -> 0x013d }
            short r6 = (short) r6     // Catch:{ all -> 0x013d }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r11, r5, r6, r12)     // Catch:{ all -> 0x013d }
            r6 = r12[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x013d }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x013d }
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x013d }
            r11[r2] = r6     // Catch:{ all -> 0x013d }
            java.lang.reflect.Method r0 = r10.getMethod(r0, r11)     // Catch:{ all -> 0x013d }
            java.lang.Object r0 = r0.invoke(r3, r8)     // Catch:{ all -> 0x013d }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x013d }
            int r3 = r0.length
            int[] r3 = new int[r3]
            r6 = 0
        L_0x00a2:
            int r8 = r0.length
            if (r6 >= r8) goto L_0x0140
            r8 = r0[r6]
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            r12[r2] = r8     // Catch:{ all -> 0x013d }
            byte[] r8 = f10059D     // Catch:{ all -> 0x013d }
            byte r14 = r8[r4]     // Catch:{ all -> 0x013d }
            byte r14 = (byte) r14     // Catch:{ all -> 0x013d }
            r1 = 1106(0x452, float:1.55E-42)
            short r1 = (short) r1     // Catch:{ all -> 0x013d }
            r17 = 578(0x242, float:8.1E-43)
            byte r10 = r8[r17]     // Catch:{ all -> 0x013d }
            int r10 = -r10
            short r10 = (short) r10     // Catch:{ all -> 0x013d }
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r14, r1, r10, r11)     // Catch:{ all -> 0x013d }
            r10 = r11[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x013d }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x013d }
            byte r11 = r8[r7]     // Catch:{ all -> 0x013d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x013d }
            r14 = r11 | 1090(0x442, float:1.527E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x013d }
            r18 = 12
            byte r7 = r8[r18]     // Catch:{ all -> 0x013d }
            short r7 = (short) r7     // Catch:{ all -> 0x013d }
            java.lang.Object[] r15 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r11, r14, r7, r15)     // Catch:{ all -> 0x013d }
            r7 = r15[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x013d }
            byte r11 = r8[r4]     // Catch:{ all -> 0x013d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x013d }
            r14 = 633(0x279, float:8.87E-43)
            byte r15 = r8[r14]     // Catch:{ all -> 0x013d }
            short r14 = (short) r15     // Catch:{ all -> 0x013d }
            java.lang.Object[] r15 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r11, r5, r14, r15)     // Catch:{ all -> 0x013d }
            r11 = r15[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x013d }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x013d }
            java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x013d }
            r14[r2] = r11     // Catch:{ all -> 0x013d }
            java.lang.reflect.Method r7 = r10.getMethod(r7, r14)     // Catch:{ all -> 0x013d }
            r10 = 0
            java.lang.Object r7 = r7.invoke(r10, r12)     // Catch:{ all -> 0x013d }
            byte r10 = r8[r4]     // Catch:{ all -> 0x013d }
            byte r10 = (byte) r10     // Catch:{ all -> 0x013d }
            byte r11 = r8[r17]     // Catch:{ all -> 0x013d }
            int r11 = -r11
            short r11 = (short) r11     // Catch:{ all -> 0x013d }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r10, r1, r11, r12)     // Catch:{ all -> 0x013d }
            r1 = r12[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x013d }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x013d }
            r10 = 49
            byte r10 = r8[r10]     // Catch:{ all -> 0x013d }
            byte r10 = (byte) r10     // Catch:{ all -> 0x013d }
            r11 = 1084(0x43c, float:1.519E-42)
            short r11 = (short) r11     // Catch:{ all -> 0x013d }
            r12 = 6
            byte r8 = r8[r12]     // Catch:{ all -> 0x013d }
            short r8 = (short) r8     // Catch:{ all -> 0x013d }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x013d }
            z(r10, r11, r8, r12)     // Catch:{ all -> 0x013d }
            r8 = r12[r2]     // Catch:{ all -> 0x013d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x013d }
            r10 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r8, r10)     // Catch:{ all -> 0x013d }
            java.lang.Object r1 = r1.invoke(r7, r10)     // Catch:{ all -> 0x013d }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x013d }
            int r1 = r1.intValue()     // Catch:{ all -> 0x013d }
            r3[r6] = r1
            int r6 = r6 + r9
            r7 = 38
            r15 = 633(0x279, float:8.87E-43)
            goto L_0x00a2
        L_0x013d:
            r0 = move-exception
            goto L_0x066d
        L_0x0140:
            r0 = 0
        L_0x0141:
            int r1 = r0 + 1
            r0 = r3[r0]     // Catch:{ all -> 0x0175 }
            int r0 = r13.d(r0)     // Catch:{ all -> 0x0175 }
            r7 = 541(0x21d, float:7.58E-43)
            r8 = 21
            r10 = 36
            r11 = 29
            r12 = 7
            r14 = 5
            switch(r0) {
                case -72: goto L_0x064e;
                case -71: goto L_0x0638;
                case -70: goto L_0x062d;
                case -69: goto L_0x0617;
                case -68: goto L_0x060c;
                case -67: goto L_0x05f6;
                case -66: goto L_0x05eb;
                case -65: goto L_0x05e0;
                case -64: goto L_0x05ce;
                case -63: goto L_0x05ca;
                case -62: goto L_0x05bf;
                case -61: goto L_0x05ad;
                case -60: goto L_0x0589;
                case -59: goto L_0x0579;
                case -58: goto L_0x056f;
                case -57: goto L_0x0565;
                case -56: goto L_0x0554;
                case -55: goto L_0x053e;
                case -54: goto L_0x0530;
                case -53: goto L_0x0527;
                case -52: goto L_0x0524;
                case -51: goto L_0x051b;
                case -50: goto L_0x04f0;
                case -49: goto L_0x04e9;
                case -48: goto L_0x04df;
                case -47: goto L_0x04d8;
                case -46: goto L_0x04c0;
                case -45: goto L_0x0497;
                case -44: goto L_0x0490;
                case -43: goto L_0x0489;
                case -42: goto L_0x047b;
                case -41: goto L_0x0464;
                case -40: goto L_0x045d;
                case -39: goto L_0x0454;
                case -38: goto L_0x044d;
                case -37: goto L_0x0447;
                case -36: goto L_0x0437;
                case -35: goto L_0x042e;
                case -34: goto L_0x041b;
                case -33: goto L_0x040e;
                case -32: goto L_0x03f8;
                case -31: goto L_0x03f6;
                case -30: goto L_0x03d0;
                case -29: goto L_0x03c7;
                case -28: goto L_0x03c1;
                case -27: goto L_0x03bb;
                case -26: goto L_0x03ac;
                case -25: goto L_0x03a4;
                case -24: goto L_0x039c;
                case -23: goto L_0x0398;
                case -22: goto L_0x0387;
                case -21: goto L_0x037f;
                case -20: goto L_0x0379;
                case -19: goto L_0x0373;
                case -18: goto L_0x0366;
                case -17: goto L_0x02d5;
                case -16: goto L_0x02cc;
                case -15: goto L_0x0271;
                case -14: goto L_0x024a;
                case -13: goto L_0x0238;
                case -12: goto L_0x021c;
                case -11: goto L_0x020c;
                case -10: goto L_0x01f9;
                case -9: goto L_0x01b6;
                case -8: goto L_0x01b3;
                case -7: goto L_0x01b0;
                case -6: goto L_0x01a6;
                case -5: goto L_0x018e;
                case -4: goto L_0x0188;
                case -3: goto L_0x017f;
                case -2: goto L_0x0162;
                case -1: goto L_0x015f;
                default: goto L_0x0156;
            }     // Catch:{ all -> 0x0175 }
        L_0x0156:
            r6 = 0
            r7 = 4
        L_0x0158:
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            goto L_0x05a3
        L_0x015f:
            r0 = 80
            goto L_0x0141
        L_0x0162:
            r13.f10849c = r9     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r7 = 2
            r13.d(r7)     // Catch:{ all -> 0x0175 }
            int r0 = r13.f10848b     // Catch:{ all -> 0x0175 }
            if (r0 == 0) goto L_0x0171
            r0 = 1
            goto L_0x0172
        L_0x0171:
            r0 = 0
        L_0x0172:
            f10069k = r0     // Catch:{ all -> 0x0175 }
            goto L_0x0156
        L_0x0175:
            r0 = move-exception
        L_0x0176:
            r6 = 0
            r7 = 4
        L_0x0178:
            r8 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            goto L_0x0659
        L_0x017f:
            java.lang.String r0 = com.facetec.sdk.C0497q.f12653b     // Catch:{ all -> 0x0175 }
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
        L_0x0184:
            r13.d(r7)     // Catch:{ all -> 0x0175 }
            goto L_0x0156
        L_0x0188:
            java.lang.String r0 = ""
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
            goto L_0x0184
        L_0x018e:
            r7 = 2
            r13.f10849c = r7     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r7 = r13.j     // Catch:{ all -> 0x0175 }
            boolean r0 = r0.equals(r7)     // Catch:{ all -> 0x0175 }
            r13.f10849c = r0     // Catch:{ all -> 0x0175 }
            r7 = 6
            goto L_0x0184
        L_0x01a6:
            r13.d(r12)     // Catch:{ all -> 0x0175 }
            int r0 = r13.f10848b     // Catch:{ all -> 0x0175 }
            if (r0 != 0) goto L_0x05a3
            r0 = 8
            goto L_0x0141
        L_0x01b0:
            r0 = 96
            goto L_0x0141
        L_0x01b3:
            r0 = 13
            goto L_0x0141
        L_0x01b6:
            byte[] r0 = f10059D     // Catch:{ all -> 0x01f0 }
            byte r7 = r0[r4]     // Catch:{ all -> 0x01f0 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x01f0 }
            r10 = 1077(0x435, float:1.509E-42)
            short r10 = (short) r10     // Catch:{ all -> 0x01f0 }
            r11 = 49
            byte r12 = r0[r11]     // Catch:{ all -> 0x01f0 }
            short r11 = (short) r12     // Catch:{ all -> 0x01f0 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x01f0 }
            z(r7, r10, r11, r12)     // Catch:{ all -> 0x01f0 }
            r7 = r12[r2]     // Catch:{ all -> 0x01f0 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01f0 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x01f0 }
            r10 = 4
            byte r11 = r0[r10]     // Catch:{ all -> 0x01f0 }
            byte r10 = (byte) r11     // Catch:{ all -> 0x01f0 }
            r11 = 1064(0x428, float:1.491E-42)
            short r11 = (short) r11     // Catch:{ all -> 0x01f0 }
            byte r0 = r0[r8]     // Catch:{ all -> 0x01f0 }
            short r0 = (short) r0     // Catch:{ all -> 0x01f0 }
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x01f0 }
            z(r10, r11, r0, r8)     // Catch:{ all -> 0x01f0 }
            r0 = r8[r2]     // Catch:{ all -> 0x01f0 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x01f0 }
            r8 = 0
            java.lang.reflect.Method r0 = r7.getMethod(r0, r8)     // Catch:{ all -> 0x01f0 }
            java.lang.Object r0 = r0.invoke(r8, r8)     // Catch:{ all -> 0x01f0 }
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
            goto L_0x0184
        L_0x01f0:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ all -> 0x0175 }
            if (r7 == 0) goto L_0x01f8
            throw r7     // Catch:{ all -> 0x0175 }
        L_0x01f8:
            throw r0     // Catch:{ all -> 0x0175 }
        L_0x01f9:
            r13.f10849c = r9     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0175 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0175 }
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
            goto L_0x0184
        L_0x020c:
            r13.f10849c = r9     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0175 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0175 }
            com.facetec.sdk.C0497q.f12653b = r0     // Catch:{ all -> 0x0175 }
            goto L_0x0156
        L_0x021c:
            r7 = 2
            r13.f10849c = r7     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0175 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0175 }
            r13.d(r7)     // Catch:{ all -> 0x0175 }
            int r7 = r13.f10848b     // Catch:{ all -> 0x0175 }
            if (r7 == 0) goto L_0x0232
            r7 = 1
            goto L_0x0233
        L_0x0232:
            r7 = 0
        L_0x0233:
            d(r0, r7)     // Catch:{ all -> 0x0175 }
            goto L_0x0156
        L_0x0238:
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.INIT_START     // Catch:{ all -> 0x0247 }
            r13.f10855i = r0     // Catch:{ all -> 0x0247 }
            r7 = 4
            r13.d(r7)     // Catch:{ all -> 0x0243 }
            r6 = 0
            goto L_0x0158
        L_0x0243:
            r0 = move-exception
        L_0x0244:
            r6 = 0
            goto L_0x0178
        L_0x0247:
            r0 = move-exception
            r7 = 4
            goto L_0x0244
        L_0x024a:
            r7 = 4
            r13.f10849c = r7     // Catch:{ all -> 0x0175 }
            r13.d(r9)     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0175 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r7 = r13.j     // Catch:{ all -> 0x0175 }
            com.facetec.sdk.c r7 = (com.facetec.sdk.C0469c) r7     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r8 = r13.j     // Catch:{ all -> 0x0175 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0175 }
            r13.d(r14)     // Catch:{ all -> 0x0175 }
            java.lang.Object r10 = r13.j     // Catch:{ all -> 0x0175 }
            java.lang.Throwable r10 = (java.lang.Throwable) r10     // Catch:{ all -> 0x0175 }
            com.facetec.sdk.C0497q.d((android.content.Context) r0, (com.facetec.sdk.C0469c) r7, (java.lang.String) r8, (java.lang.Throwable) r10)     // Catch:{ all -> 0x0175 }
            goto L_0x0156
        L_0x0271:
            r13.f10849c = r9     // Catch:{ all -> 0x02c7 }
            r13.d(r9)     // Catch:{ all -> 0x02c7 }
            r13.d(r14)     // Catch:{ all -> 0x02c7 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x02c7 }
            byte[] r8 = f10059D     // Catch:{ all -> 0x02bc }
            byte r7 = r8[r7]     // Catch:{ all -> 0x02bc }
            byte r7 = (byte) r7     // Catch:{ all -> 0x02bc }
            r10 = r7 | 1034(0x40a, float:1.449E-42)
            short r10 = (short) r10     // Catch:{ all -> 0x02bc }
            r11 = 579(0x243, float:8.11E-43)
            byte r11 = r8[r11]     // Catch:{ all -> 0x02bc }
            int r11 = -r11
            short r11 = (short) r11     // Catch:{ all -> 0x02bc }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x02bc }
            z(r7, r10, r11, r12)     // Catch:{ all -> 0x02bc }
            r7 = r12[r2]     // Catch:{ all -> 0x02bc }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x02bc }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x02bc }
            r10 = 633(0x279, float:8.87E-43)
            byte r11 = r8[r10]     // Catch:{ all -> 0x02bc }
            byte r10 = (byte) r11
            r11 = 1033(0x409, float:1.448E-42)
            short r11 = (short) r11
            r15 = 49
            byte r8 = r8[r15]     // Catch:{ all -> 0x02ba }
            short r8 = (short) r8     // Catch:{ all -> 0x02ba }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x02ba }
            z(r10, r11, r8, r12)     // Catch:{ all -> 0x02ba }
            r8 = r12[r2]     // Catch:{ all -> 0x02ba }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x02ba }
            r10 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r8, r10)     // Catch:{ all -> 0x02ba }
            java.lang.Object r0 = r7.invoke(r0, r10)     // Catch:{ all -> 0x02ba }
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
            goto L_0x0184
        L_0x02ba:
            r0 = move-exception
            goto L_0x02bf
        L_0x02bc:
            r0 = move-exception
            r15 = 49
        L_0x02bf:
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ all -> 0x0175 }
            if (r7 == 0) goto L_0x02c6
            throw r7     // Catch:{ all -> 0x0175 }
        L_0x02c6:
            throw r0     // Catch:{ all -> 0x0175 }
        L_0x02c7:
            r0 = move-exception
            r15 = 49
            goto L_0x0176
        L_0x02cc:
            r15 = 49
            java.lang.String r0 = "com.facetec.zoomlogin"
            r13.f10855i = r0     // Catch:{ all -> 0x0175 }
            r7 = 4
            goto L_0x0184
        L_0x02d5:
            r8 = 2
            r15 = 49
            r13.f10849c = r8     // Catch:{ all -> 0x0362 }
            r13.d(r9)     // Catch:{ all -> 0x0362 }
            r13.d(r14)     // Catch:{ all -> 0x0362 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0362 }
            r13.d(r14)     // Catch:{ all -> 0x0362 }
            java.lang.Object r8 = r13.j     // Catch:{ all -> 0x0362 }
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0357 }
            r10[r2] = r8     // Catch:{ all -> 0x0357 }
            byte[] r8 = f10059D     // Catch:{ all -> 0x0357 }
            byte r11 = r8[r4]     // Catch:{ all -> 0x0357 }
            byte r11 = (byte) r11
            r17 = 633(0x279, float:8.87E-43)
            byte r12 = r8[r17]     // Catch:{ all -> 0x0355 }
            short r12 = (short) r12     // Catch:{ all -> 0x0355 }
            java.lang.Object[] r14 = new java.lang.Object[r9]     // Catch:{ all -> 0x0355 }
            z(r11, r5, r12, r14)     // Catch:{ all -> 0x0355 }
            r11 = r14[r2]     // Catch:{ all -> 0x0355 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0355 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0355 }
            r12 = 630(0x276, float:8.83E-43)
            byte r12 = r8[r12]     // Catch:{ all -> 0x0355 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0355 }
            r14 = 1020(0x3fc, float:1.43E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0355 }
            r16 = 6
            byte r15 = r8[r16]     // Catch:{ all -> 0x0355 }
            short r15 = (short) r15     // Catch:{ all -> 0x0355 }
            java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ all -> 0x0355 }
            z(r12, r14, r15, r6)     // Catch:{ all -> 0x0355 }
            r6 = r6[r2]     // Catch:{ all -> 0x0355 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0355 }
            byte r12 = r8[r4]     // Catch:{ all -> 0x0355 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0355 }
            r14 = 1013(0x3f5, float:1.42E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0355 }
            byte r7 = r8[r7]     // Catch:{ all -> 0x0355 }
            short r7 = (short) r7     // Catch:{ all -> 0x0355 }
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x0355 }
            z(r12, r14, r7, r8)     // Catch:{ all -> 0x0355 }
            r7 = r8[r2]     // Catch:{ all -> 0x0355 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0355 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0355 }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ all -> 0x0355 }
            r8[r2] = r7     // Catch:{ all -> 0x0355 }
            java.lang.reflect.Method r6 = r11.getMethod(r6, r8)     // Catch:{ all -> 0x0355 }
            java.lang.Object r0 = r6.invoke(r0, r10)     // Catch:{ all -> 0x0355 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0355 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0355 }
            r13.f10849c = r0     // Catch:{ all -> 0x034d }
            r6 = 6
        L_0x0343:
            r13.d(r6)     // Catch:{ all -> 0x034d }
        L_0x0346:
            r6 = 0
        L_0x0347:
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            goto L_0x05a3
        L_0x034d:
            r0 = move-exception
        L_0x034e:
            r6 = 0
        L_0x034f:
            r7 = 4
            r8 = 2
            r14 = 6
            r15 = 3
            goto L_0x0659
        L_0x0355:
            r0 = move-exception
            goto L_0x035a
        L_0x0357:
            r0 = move-exception
            r17 = 633(0x279, float:8.87E-43)
        L_0x035a:
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ all -> 0x034d }
            if (r6 == 0) goto L_0x0361
            throw r6     // Catch:{ all -> 0x034d }
        L_0x0361:
            throw r0     // Catch:{ all -> 0x034d }
        L_0x0362:
            r0 = move-exception
            r17 = 633(0x279, float:8.87E-43)
            goto L_0x034e
        L_0x0366:
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r12)     // Catch:{ all -> 0x034d }
            int r0 = r13.f10848b     // Catch:{ all -> 0x034d }
            if (r0 != 0) goto L_0x05a3
            r0 = 25
            goto L_0x0141
        L_0x0373:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 148(0x94, float:2.07E-43)
            goto L_0x0141
        L_0x0379:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 146(0x92, float:2.05E-43)
            goto L_0x0141
        L_0x037f:
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.bh$e r0 = com.facetec.sdk.bh.e.NEVER_VALIDATED     // Catch:{ all -> 0x034d }
            r13.f10855i = r0     // Catch:{ all -> 0x034d }
            r6 = 4
            goto L_0x0343
        L_0x0387:
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x034d }
            r13.d(r9)     // Catch:{ all -> 0x034d }
            r13.d(r14)     // Catch:{ all -> 0x034d }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x034d }
            com.facetec.sdk.bh$e r0 = (com.facetec.sdk.bh.e) r0     // Catch:{ all -> 0x034d }
            f10066g = r0     // Catch:{ all -> 0x034d }
            goto L_0x0346
        L_0x0398:
            r0 = 29
            goto L_0x0141
        L_0x039c:
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.bh$e r0 = f10066g     // Catch:{ all -> 0x034d }
            r13.f10855i = r0     // Catch:{ all -> 0x034d }
            r6 = 4
            goto L_0x0343
        L_0x03a4:
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.bh$e r0 = com.facetec.sdk.bh.e.VALIDATED     // Catch:{ all -> 0x034d }
            r13.f10855i = r0     // Catch:{ all -> 0x034d }
            r6 = 4
            goto L_0x0343
        L_0x03ac:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 11
            r13.d(r0)     // Catch:{ all -> 0x034d }
            int r0 = r13.f10848b     // Catch:{ all -> 0x034d }
            if (r0 != 0) goto L_0x05a3
            r0 = 33
            goto L_0x0141
        L_0x03bb:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 129(0x81, float:1.81E-43)
            goto L_0x0141
        L_0x03c1:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 41
            goto L_0x0141
        L_0x03c7:
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.INIT_SKIPPED_APP_VALIDATED     // Catch:{ all -> 0x034d }
            r13.f10855i = r0     // Catch:{ all -> 0x034d }
            r6 = 4
            goto L_0x0343
        L_0x03d0:
            r6 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r6     // Catch:{ all -> 0x034d }
            r13.d(r9)     // Catch:{ all -> 0x034d }
            r13.d(r14)     // Catch:{ all -> 0x034d }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x034d }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x034d }
            r13.d(r14)     // Catch:{ all -> 0x034d }
            java.lang.Object r6 = r13.j     // Catch:{ all -> 0x034d }
            com.facetec.sdk.FaceTecSDK$InitializeCallback r6 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r6     // Catch:{ all -> 0x034d }
            r7 = 2
            r13.d(r7)     // Catch:{ all -> 0x034d }
            int r7 = r13.f10848b     // Catch:{ all -> 0x034d }
            if (r7 == 0) goto L_0x03f0
            r7 = 1
            goto L_0x03f1
        L_0x03f0:
            r7 = 0
        L_0x03f1:
            d(r0, r6, r7)     // Catch:{ all -> 0x034d }
            goto L_0x0346
        L_0x03f6:
            r6 = 0
            return r6
        L_0x03f8:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x040b }
            r13.d(r9)     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x040b }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x040b }
            f10061b = r0     // Catch:{ all -> 0x040b }
            goto L_0x0347
        L_0x040b:
            r0 = move-exception
            goto L_0x034f
        L_0x040e:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.bh$b r0 = com.facetec.sdk.bh.b.NETWORK     // Catch:{ all -> 0x040b }
            r13.f10855i = r0     // Catch:{ all -> 0x040b }
            r7 = 4
        L_0x0416:
            r13.d(r7)     // Catch:{ all -> 0x040b }
            goto L_0x0347
        L_0x041b:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x040b }
            r13.d(r9)     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x040b }
            com.facetec.sdk.bh$b r0 = (com.facetec.sdk.bh.b) r0     // Catch:{ all -> 0x040b }
            f10073o = r0     // Catch:{ all -> 0x040b }
            goto L_0x0347
        L_0x042e:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            java.lang.String r0 = f10061b     // Catch:{ all -> 0x040b }
            r13.f10855i = r0     // Catch:{ all -> 0x040b }
            r7 = 4
            goto L_0x0416
        L_0x0437:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 14
            r13.d(r0)     // Catch:{ all -> 0x040b }
            int r0 = r13.f10848b     // Catch:{ all -> 0x040b }
            if (r0 != 0) goto L_0x05a3
            r0 = 48
            goto L_0x0141
        L_0x0447:
            r17 = 633(0x279, float:8.87E-43)
            r0 = 114(0x72, float:1.6E-43)
            goto L_0x0141
        L_0x044d:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 56
            goto L_0x0141
        L_0x0454:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.bh$e r0 = com.facetec.sdk.bh.e.REJECTED     // Catch:{ all -> 0x040b }
            r13.f10855i = r0     // Catch:{ all -> 0x040b }
            r7 = 4
            goto L_0x0416
        L_0x045d:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 85
            goto L_0x0141
        L_0x0464:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x040b }
            r13.d(r9)     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x040b }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x040b }
            boolean r0 = i((android.content.Context) r0)     // Catch:{ all -> 0x040b }
            r13.f10849c = r0     // Catch:{ all -> 0x040b }
            r7 = 6
            goto L_0x0416
        L_0x047b:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r12)     // Catch:{ all -> 0x040b }
            int r0 = r13.f10848b     // Catch:{ all -> 0x040b }
            if (r0 != 0) goto L_0x05a3
            r0 = 60
            goto L_0x0141
        L_0x0489:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 143(0x8f, float:2.0E-43)
            goto L_0x0141
        L_0x0490:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 141(0x8d, float:1.98E-43)
            goto L_0x0141
        L_0x0497:
            r6 = 0
            r7 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r7     // Catch:{ all -> 0x040b }
            r13.d(r9)     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x040b }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r7 = r13.j     // Catch:{ all -> 0x040b }
            android.content.Context r7 = (android.content.Context) r7     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r8 = r13.j     // Catch:{ all -> 0x040b }
            com.facetec.sdk.FaceTecSDK$InitializeCallback r8 = (com.facetec.sdk.FaceTecSDK.InitializeCallback) r8     // Catch:{ all -> 0x040b }
            com.facetec.sdk.G r10 = new com.facetec.sdk.G     // Catch:{ all -> 0x040b }
            r11 = 6
            r10.<init>(r0, r7, r8, r11)     // Catch:{ all -> 0x040b }
            r13.f10855i = r10     // Catch:{ all -> 0x040b }
            r7 = 4
            goto L_0x0416
        L_0x04c0:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x040b }
            r13.d(r9)     // Catch:{ all -> 0x040b }
            r13.d(r14)     // Catch:{ all -> 0x040b }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x040b }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ all -> 0x040b }
            com.facetec.sdk.db r0 = com.facetec.sdk.db.d(r0)     // Catch:{ all -> 0x040b }
            r13.f10855i = r0     // Catch:{ all -> 0x040b }
            r7 = 4
            goto L_0x0416
        L_0x04d8:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 91
            goto L_0x0141
        L_0x04df:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.INIT_FAIL_DEVICE_NOT_SUPPORTED     // Catch:{ all -> 0x040b }
            r13.f10855i = r0     // Catch:{ all -> 0x040b }
            r7 = 4
            goto L_0x0416
        L_0x04e9:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r0 = 87
            goto L_0x0141
        L_0x04f0:
            r6 = 0
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x0517 }
            r13.d(r9)     // Catch:{ all -> 0x0517 }
            r13.d(r14)     // Catch:{ all -> 0x0517 }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x0517 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0517 }
            com.facetec.sdk.L r7 = new com.facetec.sdk.L     // Catch:{ all -> 0x0517 }
            r15 = 3
            r7.<init>(r0, r15)     // Catch:{ all -> 0x0514 }
            r13.f10855i = r7     // Catch:{ all -> 0x0514 }
            r7 = 4
            r13.d(r7)     // Catch:{ all -> 0x050f }
        L_0x050b:
            r11 = 2
        L_0x050c:
            r14 = 6
            goto L_0x05a3
        L_0x050f:
            r0 = move-exception
        L_0x0510:
            r8 = 2
            r14 = 6
            goto L_0x0659
        L_0x0514:
            r0 = move-exception
            r7 = 4
            goto L_0x0510
        L_0x0517:
            r0 = move-exception
            r7 = 4
            r15 = 3
            goto L_0x0510
        L_0x051b:
            r6 = 0
            r7 = 4
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 94
            goto L_0x0141
        L_0x0524:
            r0 = 1
            goto L_0x0141
        L_0x0527:
            r6 = 0
            r7 = 4
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 75
            goto L_0x0141
        L_0x0530:
            r6 = 0
            r7 = 4
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            int r0 = x     // Catch:{ all -> 0x050f }
            r13.f10849c = r0     // Catch:{ all -> 0x050f }
            r8 = 6
            r13.d(r8)     // Catch:{ all -> 0x050f }
            goto L_0x050b
        L_0x053e:
            r6 = 0
            r7 = 4
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x0551 }
            r13.d(r9)     // Catch:{ all -> 0x0551 }
            r11 = 2
            r13.d(r11)     // Catch:{ all -> 0x050f }
            int r0 = r13.f10848b     // Catch:{ all -> 0x050f }
            f10080v = r0     // Catch:{ all -> 0x050f }
            goto L_0x050c
        L_0x0551:
            r0 = move-exception
            r11 = 2
            goto L_0x0510
        L_0x0554:
            r6 = 0
            r7 = 4
            r11 = 2
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r12)     // Catch:{ all -> 0x050f }
            int r0 = r13.f10848b     // Catch:{ all -> 0x050f }
            if (r0 != 0) goto L_0x05a3
            r0 = 105(0x69, float:1.47E-43)
            goto L_0x0141
        L_0x0565:
            r6 = 0
            r7 = 4
            r11 = 2
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 153(0x99, float:2.14E-43)
            goto L_0x0141
        L_0x056f:
            r6 = 0
            r7 = 4
            r11 = 2
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 151(0x97, float:2.12E-43)
            goto L_0x0141
        L_0x0579:
            r6 = 0
            r7 = 4
            r11 = 2
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 28
            r13.d(r0)     // Catch:{ all -> 0x050f }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x050f }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x050f }
            throw r0     // Catch:{ all -> 0x050f }
        L_0x0589:
            r6 = 0
            r7 = 4
            r11 = 2
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.f10849c = r9     // Catch:{ all -> 0x05aa }
            r13.d(r9)     // Catch:{ all -> 0x05aa }
            r13.d(r14)     // Catch:{ all -> 0x05aa }
            java.lang.Object r0 = r13.j     // Catch:{ all -> 0x05aa }
            int r0 = r0.hashCode()     // Catch:{ all -> 0x05aa }
            r13.f10849c = r0     // Catch:{ all -> 0x05aa }
            r14 = 6
            r13.d(r14)     // Catch:{ all -> 0x05a6 }
        L_0x05a3:
            r0 = r1
            goto L_0x0141
        L_0x05a6:
            r0 = move-exception
        L_0x05a7:
            r8 = 2
            goto L_0x0659
        L_0x05aa:
            r0 = move-exception
            r14 = 6
            goto L_0x05a7
        L_0x05ad:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r12)     // Catch:{ all -> 0x05a6 }
            int r0 = r13.f10848b     // Catch:{ all -> 0x05a6 }
            if (r0 != 0) goto L_0x05a3
            r0 = 122(0x7a, float:1.71E-43)
            goto L_0x0141
        L_0x05bf:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 123(0x7b, float:1.72E-43)
            goto L_0x0141
        L_0x05ca:
            r0 = 49
            goto L_0x0141
        L_0x05ce:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r12)     // Catch:{ all -> 0x05a6 }
            int r0 = r13.f10848b     // Catch:{ all -> 0x05a6 }
            if (r0 != 0) goto L_0x05a3
            r0 = 138(0x8a, float:1.93E-43)
            goto L_0x0141
        L_0x05e0:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 139(0x8b, float:1.95E-43)
            goto L_0x0141
        L_0x05eb:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 34
            goto L_0x0141
        L_0x05f6:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r10)     // Catch:{ all -> 0x05a6 }
            int r0 = r13.f10848b     // Catch:{ all -> 0x05a6 }
            if (r0 == r8) goto L_0x0608
            r0 = 67
            goto L_0x0141
        L_0x0608:
            r0 = 61
            goto L_0x0141
        L_0x060c:
            r6 = 0
            r7 = 4
            r11 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 140(0x8c, float:1.96E-43)
            goto L_0x0141
        L_0x0617:
            r6 = 0
            r7 = 4
            r8 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r10)     // Catch:{ all -> 0x062b }
            int r0 = r13.f10848b     // Catch:{ all -> 0x062b }
            if (r0 == 0) goto L_0x0627
            goto L_0x0398
        L_0x0627:
            r0 = 26
            goto L_0x0141
        L_0x062b:
            r0 = move-exception
            goto L_0x0659
        L_0x062d:
            r6 = 0
            r7 = 4
            r8 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 145(0x91, float:2.03E-43)
            goto L_0x0141
        L_0x0638:
            r6 = 0
            r7 = 4
            r8 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r13.d(r10)     // Catch:{ all -> 0x062b }
            int r0 = r13.f10848b     // Catch:{ all -> 0x062b }
            if (r0 == 0) goto L_0x064a
            r0 = 9
            goto L_0x0141
        L_0x064a:
            r0 = 107(0x6b, float:1.5E-43)
            goto L_0x0141
        L_0x064e:
            r6 = 0
            r7 = 4
            r8 = 2
            r14 = 6
            r15 = 3
            r17 = 633(0x279, float:8.87E-43)
            r0 = 150(0x96, float:2.1E-43)
            goto L_0x0141
        L_0x0659:
            r10 = 110(0x6e, float:1.54E-43)
            if (r1 < r10) goto L_0x066c
            r10 = 114(0x72, float:1.6E-43)
            if (r1 > r10) goto L_0x066c
            r13.f10855i = r0
            r0 = 39
            r13.d(r0)
            r0 = 106(0x6a, float:1.49E-43)
            goto L_0x0141
        L_0x066c:
            throw r0
        L_0x066d:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0674
            throw r1
        L_0x0674:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.b(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001e, code lost:
        if (f10068i == null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (f10068i == null) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String e(android.content.Context r4, boolean r5) {
        /*
            java.lang.Class<com.facetec.sdk.bh> r0 = com.facetec.sdk.bh.class
            monitor-enter(r0)
            int r1 = x     // Catch:{ all -> 0x001a }
            int r2 = r1 + 63
            int r3 = r2 % 128
            f10080v = r3     // Catch:{ all -> 0x001a }
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x001c
            java.lang.String r2 = f10068i     // Catch:{ all -> 0x001a }
            r3 = 77
            int r3 = r3 / 0
            if (r2 != 0) goto L_0x002b
            goto L_0x0020
        L_0x0018:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001a }
        L_0x001a:
            r4 = move-exception
            goto L_0x0035
        L_0x001c:
            java.lang.String r2 = f10068i     // Catch:{ all -> 0x001a }
            if (r2 != 0) goto L_0x002b
        L_0x0020:
            if (r4 == 0) goto L_0x002b
            int r1 = r1 + 17
            int r1 = r1 % 128
            f10080v = r1     // Catch:{ all -> 0x001a }
            l(r4)     // Catch:{ all -> 0x001a }
        L_0x002b:
            if (r5 == 0) goto L_0x0031
            java.lang.String r4 = f10065f     // Catch:{ all -> 0x001a }
            monitor-exit(r0)
            return r4
        L_0x0031:
            java.lang.String r4 = f10068i     // Catch:{ all -> 0x001a }
            monitor-exit(r0)
            return r4
        L_0x0035:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bh.e(android.content.Context, boolean):java.lang.String");
    }

    public static void b(Context context, String str, String str2, bj bjVar, FaceTecSDK.InitializeCallback initializeCallback) {
        b(820409397, qj.e.b(), -820409396, new Object[]{context, str, str2, bjVar, initializeCallback}, pa.e(), oo.o(), oo.o());
    }

    private static void c(String str) {
        b(1508900509, oo.o(), -1508900501, new Object[]{str}, bw.d(), C0515z.c.c(), fm.a());
    }
}
