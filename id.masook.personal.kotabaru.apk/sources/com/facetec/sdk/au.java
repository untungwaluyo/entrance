package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import android.widget.ExpandableListView;
import com.facetec.sdk.C0473e;
import com.facetec.sdk.C0477g;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.fa;
import com.facetec.sdk.ga;
import com.facetec.sdk.nq;
import com.facetec.sdk.oa;
import com.facetec.sdk.of;
import com.facetec.sdk.qb;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

final class au {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static au f9834a;

    /* renamed from: b  reason: collision with root package name */
    private static String f9835b;

    /* renamed from: c  reason: collision with root package name */
    static String f9836c;

    /* renamed from: d  reason: collision with root package name */
    static int f9837d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static String f9838e;

    /* renamed from: f  reason: collision with root package name */
    private static String f9839f;

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f9840g;

    /* renamed from: h  reason: collision with root package name */
    private static int f9841h;

    /* renamed from: k  reason: collision with root package name */
    private static char[] f9842k;

    /* renamed from: l  reason: collision with root package name */
    private static char f9843l;

    /* renamed from: m  reason: collision with root package name */
    private static int f9844m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static int f9845n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static int f9846o;

    /* renamed from: p  reason: collision with root package name */
    private static int f9847p = 1;

    /* renamed from: i  reason: collision with root package name */
    private TelephonyManager f9848i;
    private final of j = c();

    @FunctionalInterface
    public interface b {
        void onCompletion(c cVar, String str);
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static int f9861a;

        /* renamed from: e  reason: collision with root package name */
        public static int f9862e;

        /* renamed from: b  reason: collision with root package name */
        boolean f9863b;

        /* renamed from: d  reason: collision with root package name */
        boolean f9864d;

        public c(boolean z9, boolean z10) {
            this.f9863b = z9;
            this.f9864d = z10;
        }

        public static int e() {
            int i6 = f9862e;
            int i9 = i6 % 6074578;
            f9862e = i6 + 1;
            if (i9 != 0) {
                return f9861a;
            }
            int myPid = Process.myPid();
            f9861a = myPid;
            return myPid;
        }
    }

    public static abstract class e {

        /* renamed from: b  reason: collision with root package name */
        public static int f9865b;

        /* renamed from: c  reason: collision with root package name */
        public static int f9866c;

        public static int d() {
            int i6 = f9865b;
            int i9 = i6 % 5834882;
            f9865b = i6 + 1;
            if (i9 != 0) {
                return f9866c;
            }
            int activeCount = Thread.activeCount();
            f9866c = activeCount;
            return activeCount;
        }

        public void c(boolean z9) {
        }

        public void e() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r8 = r8 * 2
            int r8 = r8 + 65
            int r6 = r6 + 4
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r1 != 0) goto L_0x0018
            r3 = r1
            r4 = -1
            r1 = r7
            goto L_0x002e
        L_0x0018:
            int r3 = r3 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0025:
            int r6 = r6 + 1
            byte r4 = r1[r6]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002e:
            int r8 = -r8
            int r8 = r8 + r1
            r1 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.au.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        f9846o = 0;
        a();
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        TextUtils.getCapsMode("", 0, 0);
        Color.rgb(0, 0, 0);
        AudioTrack.getMaxVolume();
        ExpandableListView.getPackedPositionChild(0);
        TextUtils.getOffsetBefore("", 0);
        AndroidCharacter.getMirror('0');
        ViewConfiguration.getScrollFriction();
        Color.rgb(0, 0, 0);
        Process.getThreadPriority(0);
        TextUtils.indexOf("", '0', 0);
        Object[] objArr = new Object[1];
        q((ViewConfiguration.getScrollBarSize() >> 8) + 34, "\t#\u0001￦￩)￼￮￤.￹￺￥\u0001￼\f￻￺￬\f\f￸￦\u001e￶/￼￺￾￨￮￿\n￲\u001d#￮\n\u0000\u0004\f￬￶\u0003", 260 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 45 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), false, objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        r("\u0011(\"\u000b\u000f\u0006!3\t-%:0\u00034\u0000\u0001)7\u001e\u0012\u001c?\u0002\u0003\u0004.\u001b5+\n\u000f175\u0017,..\u001f%\u00054\u0014", (byte) (ImageFormat.getBitsPerPixel(0) + 124), View.MeasureSpec.getSize(0) + 44, objArr2);
        f9840g = new String[]{intern, ((String) objArr2[0]).intern()};
        f9846o = (f9847p + 83) % 128;
    }

    private au(Context context) {
        Object[] objArr = new Object[1];
        q(((byte) KeyEvent.getModifierMetaStateMask()) + 5, "\u0003\u0004�\u0005￺", TextUtils.lastIndexOf("", '0', 0, 0) + 293, TextUtils.getOffsetBefore("", 0) + 5, true, objArr);
        this.f9848i = (TelephonyManager) context.getSystemService(((String) objArr[0]).intern());
        if (f9839f == null) {
            f9839f = bh.e(context, true);
        }
        if (f9838e == null) {
            f9838e = context.getPackageName();
        }
        if (f9835b == null) {
            f9835b = ba.d(context);
        }
    }

    public static synchronized void b() {
        synchronized (au.class) {
            int i6 = f9845n + 75;
            f9844m = i6 % 128;
            if (i6 % 2 != 0) {
                f9834a = null;
            } else {
                f9834a = null;
                throw null;
            }
        }
    }

    private static synchronized of c() {
        of d9;
        synchronized (au.class) {
            try {
                nq.c cVar = new nq.c();
                String[] strArr = f9840g;
                int length = strArr.length;
                int i6 = 0;
                while (i6 < length) {
                    String str = strArr[i6];
                    Object[] objArr = new Object[1];
                    q(2 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0007\u0012\u0005\u0007￻ￆ\u0000\f\r￹\u0005\u0007", 289 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), View.combineMeasuredStates(0, 0) + 12, true, objArr);
                    String intern = ((String) objArr[0]).intern();
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    q((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 6, "￬￫￨\u0017\u001e)￥", 259 - ExpandableListView.getPackedPositionType(0), 8 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), true, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    sb.append(str);
                    String[] strArr2 = {sb.toString()};
                    if (intern != null) {
                        for (int i9 = 0; i9 <= 0; i9++) {
                            cVar.f12032b.add(new nq.e(intern, strArr2[0]));
                        }
                        i6++;
                    } else {
                        throw new NullPointerException("pattern == null");
                    }
                }
                of.a aVar = new of.a();
                aVar.f12217q = cVar.a();
                d9 = aVar.d();
                ny l5 = d9.l();
                synchronized (l5) {
                    l5.f12102c = 1;
                }
                l5.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        return d9;
    }

    public static /* synthetic */ Object d(int i6, int i9, int i10, int i11, int i12, Object[] objArr, int i13) {
        int i14 = (~(i9 | i10)) | i13;
        int i15 = i10 | i9 | i13;
        int i16 = ~i9;
        int i17 = (888930304 * i6) + (-2125594624 * i12) + (-2036465664 * i11) + (1407420559 * i16) + (-1407420559 * i15) + (i14 * -1407420559) + (-629045104 * i13) + (i9 * -629045104) + 1817116672;
        int i18 = (-859425246 * i6) + (-421447895 * i12) + i9 + i13 + i11;
        int i19 = i18 * i18;
        int i20 = i15 * -49;
        int i21 = i16 * 49;
        int i22 = i11 * 1303038783;
        int i23 = i12 * 1583617559;
        int i24 = i6 * -1102559138;
        int i25 = i19 * 510722048;
        int i26 = i25 + i24 + i23 + i22 + i21 + i20 + (i14 * -49) + (i13 * 1303038832) + (i9 * 1303038832) + 2077918271;
        return ((i26 * i26) * 607191040) + ((441384960 * i19) + i17) != 1 ? a(objArr) : d(objArr);
    }

    public static /* synthetic */ void e(Context context, String str, b bVar) {
        int i6 = f9844m + 83;
        f9845n = i6 % 128;
        if (i6 % 2 != 0) {
            int d9 = qv.d();
            int a3 = C0497q.AnonymousClass1.a();
            int b9 = dk.b();
            d(fa.AnonymousClass18.c(), 2105556890, d9, a3, b9, new Object[]{context, str, bVar}, -2105556890);
            int i9 = 40 / 0;
        } else {
            int d10 = qv.d();
            int a7 = C0497q.AnonymousClass1.a();
            int b10 = dk.b();
            d(fa.AnonymousClass18.c(), 2105556890, d10, a7, b10, new Object[]{context, str, bVar}, -2105556890);
        }
        f9845n = (f9844m + 41) % 128;
    }

    public static void init$0() {
        $$a = new byte[]{16, 68, -108, -88};
        $$b = 58;
    }

    private static void q(int i6, String str, int i9, int i10, boolean z9, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11;
        int i12 = i6;
        int i13 = i10;
        int i14 = 0;
        char c9 = 1;
        if (str != null) {
            int i15 = $10 + 41;
            $11 = i15 % 128;
            if (i15 % 2 != 0) {
                obj = str.toCharArray();
            } else {
                str.toCharArray();
                throw null;
            }
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        ha haVar = new ha();
        char[] cArr2 = new char[i13];
        haVar.f11776d = 0;
        while (true) {
            int i16 = haVar.f11776d;
            cls = Object.class;
            if (i16 >= i13) {
                break;
            }
            char c10 = cArr[i16];
            haVar.f11774a = c10;
            char c11 = (char) (i9 + c10);
            cArr2[i16] = c11;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[c9] = Integer.valueOf(f9841h);
                objArr2[i14] = Integer.valueOf(c11);
                Object c12 = jf.c(-46826885);
                if (c12 == null) {
                    byte b9 = (byte) -1;
                    byte b10 = (byte) (b9 + 1);
                    String $$c = $$c(b9, b10, (byte) (b10 + 3));
                    Class cls2 = Integer.TYPE;
                    c12 = jf.c((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, (char) Color.alpha(i14), 593 - Color.blue(i14), 766393941, false, $$c, new Class[]{cls2, cls2});
                }
                cArr2[i16] = ((Character) ((Method) c12).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[0] = haVar;
                Object c13 = jf.c(857350968);
                if (c13 == null) {
                    byte b11 = (byte) -1;
                    byte b12 = (byte) (b11 + 1);
                    c13 = jf.c(TextUtils.getOffsetBefore("", 0) + 24, (char) (ViewConfiguration.getLongPressTimeout() >> 16), Color.green(0) + 641, -478058730, false, $$c(b11, b12, (byte) (b12 + 2)), new Class[]{cls, cls});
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
            $11 = ($10 + 55) % 128;
            haVar.f11775c = i12;
            char[] cArr3 = new char[i13];
            i11 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i13);
            int i17 = haVar.f11775c;
            System.arraycopy(cArr3, 0, cArr2, i13 - i17, i17);
            int i18 = haVar.f11775c;
            System.arraycopy(cArr3, i18, cArr2, 0, i13 - i18);
        } else {
            i11 = 0;
        }
        if (z9) {
            char[] cArr4 = new char[i13];
            haVar.f11776d = i11;
            while (true) {
                int i19 = haVar.f11776d;
                if (i19 >= i13) {
                    break;
                }
                int i20 = $11 + 87;
                $10 = i20 % 128;
                if (i20 % 2 != 0) {
                    cArr4[i19] = cArr2[i13 >> i19];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = haVar;
                    objArr4[0] = haVar;
                    Object c14 = jf.c(857350968);
                    if (c14 == null) {
                        byte b13 = (byte) -1;
                        byte b14 = (byte) (b13 + 1);
                        c14 = jf.c(24 - TextUtils.getOffsetBefore("", 0), (char) KeyEvent.normalizeMetaState(0), 641 - TextUtils.indexOf("", ""), -478058730, false, $$c(b13, b14, (byte) (b14 + 2)), new Class[]{cls, cls});
                    }
                    ((Method) c14).invoke((Object) null, objArr4);
                } else {
                    cArr4[i19] = cArr2[(i13 - i19) - 1];
                    Object[] objArr5 = new Object[2];
                    objArr5[1] = haVar;
                    objArr5[0] = haVar;
                    Object c15 = jf.c(857350968);
                    if (c15 == null) {
                        byte b15 = (byte) -1;
                        byte b16 = (byte) (b15 + 1);
                        c15 = jf.c(TextUtils.getOffsetAfter("", 0) + 24, (char) View.getDefaultSize(0, 0), 641 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), -478058730, false, $$c(b15, b16, (byte) (b16 + 2)), new Class[]{cls, cls});
                    }
                    ((Method) c15).invoke((Object) null, objArr5);
                }
                $10 = ($11 + 125) % 128;
            }
            $10 = ($11 + 53) % 128;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private static void r(String str, byte b9, int i6, Object[] objArr) {
        Object obj;
        int i9;
        int i10 = i6;
        Class<Object> cls = Object.class;
        int i11 = -1;
        int i12 = 0;
        $10 = ($11 + 57) % 128;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hc hcVar = new hc();
        char[] cArr2 = f9842k;
        char c9 = '0';
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i12] = Integer.valueOf(cArr2[i13]);
                    Object c10 = jf.c(-1292548554);
                    if (c10 == null) {
                        byte b10 = (byte) i11;
                        byte b11 = (byte) (b10 + 1);
                        c10 = jf.c(22 - TextUtils.lastIndexOf("", c9, i12, i12), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32491), 2042 - ExpandableListView.getPackedPositionGroup(0), 1651376664, false, $$c(b10, b11, (byte) b11), new Class[]{Integer.TYPE});
                    }
                    cArr3[i13] = ((Character) ((Method) c10).invoke((Object) null, objArr2)).charValue();
                    i13++;
                    $11 = ($10 + 13) % 128;
                    i11 = -1;
                    c9 = '0';
                    i12 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(f9843l)};
        Object c11 = jf.c(-1292548554);
        if (c11 == null) {
            byte b12 = (byte) -1;
            byte b13 = (byte) (b12 + 1);
            c11 = jf.c(23 - Color.red(0), (char) (32491 - ((byte) KeyEvent.getModifierMetaStateMask())), 2042 - View.MeasureSpec.makeMeasureSpec(0, 0), 1651376664, false, $$c(b12, b13, (byte) b13), new Class[]{Integer.TYPE});
        }
        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr3)).charValue();
        char[] cArr4 = new char[i10];
        if (i10 % 2 != 0) {
            int i14 = $10 + 51;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                i9 = i10 + 104;
                cArr4[i9] = (char) (cArr[i9] + b9);
            } else {
                i9 = -1 + i10;
                cArr4[i9] = (char) (cArr[i9] - b9);
            }
        } else {
            i9 = i10;
        }
        if (i9 > 1) {
            int i15 = $10;
            hcVar.f11792a = 0;
            $11 = (i15 + 15) % 128;
            while (true) {
                int i16 = hcVar.f11792a;
                if (i16 >= i9) {
                    break;
                }
                $11 = ($10 + 75) % 128;
                char c12 = cArr[i16];
                hcVar.f11796e = c12;
                char c13 = cArr[i16 + 1];
                hcVar.f11795d = c13;
                if (c12 == c13) {
                    cArr4[i16] = (char) (c12 - b9);
                    cArr4[i16 + 1] = (char) (c13 - b9);
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = hcVar;
                    objArr4[11] = Integer.valueOf(charValue);
                    objArr4[10] = hcVar;
                    objArr4[9] = hcVar;
                    objArr4[8] = Integer.valueOf(charValue);
                    objArr4[7] = hcVar;
                    objArr4[6] = hcVar;
                    objArr4[5] = Integer.valueOf(charValue);
                    objArr4[4] = hcVar;
                    objArr4[3] = hcVar;
                    objArr4[2] = Integer.valueOf(charValue);
                    objArr4[1] = hcVar;
                    objArr4[0] = hcVar;
                    Object c14 = jf.c(-732887385);
                    if (c14 == null) {
                        int lastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 25;
                        char green = (char) (Color.green(0) + 6432);
                        int tapTimeout = 24 - (ViewConfiguration.getTapTimeout() >> 16);
                        Class cls2 = Integer.TYPE;
                        c14 = jf.c(lastIndexOf, green, tapTimeout, 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                    }
                    int intValue = ((Integer) ((Method) c14).invoke((Object) null, objArr4)).intValue();
                    int i17 = hcVar.f11797h;
                    if (intValue == i17) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = hcVar;
                        objArr5[9] = Integer.valueOf(charValue);
                        objArr5[8] = hcVar;
                        objArr5[7] = Integer.valueOf(charValue);
                        objArr5[6] = Integer.valueOf(charValue);
                        objArr5[5] = hcVar;
                        objArr5[4] = hcVar;
                        objArr5[3] = Integer.valueOf(charValue);
                        objArr5[2] = Integer.valueOf(charValue);
                        objArr5[1] = hcVar;
                        objArr5[0] = hcVar;
                        Object c15 = jf.c(-2060413198);
                        if (c15 == null) {
                            Class cls3 = Integer.TYPE;
                            c15 = jf.c((Process.myPid() >> 22) + 23, (char) (61572 - TextUtils.getCapsMode("", 0, 0)), TextUtils.getTrimmedLength("") + 3373, 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                        }
                        int intValue2 = ((Integer) ((Method) c15).invoke((Object) null, objArr5)).intValue();
                        int i18 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                        int i19 = hcVar.f11792a;
                        cArr4[i19] = cArr2[intValue2];
                        cArr4[i19 + 1] = cArr2[i18];
                    } else {
                        int i20 = hcVar.f11793b;
                        int i21 = hcVar.f11794c;
                        if (i20 == i21) {
                            $11 = ($10 + 81) % 128;
                            int i22 = ((hcVar.f11798i + charValue) - 1) % charValue;
                            hcVar.f11798i = i22;
                            int i23 = ((i17 + charValue) - 1) % charValue;
                            hcVar.f11797h = i23;
                            int i24 = (i20 * charValue) + i22;
                            int i25 = hcVar.f11792a;
                            cArr4[i25] = cArr2[i24];
                            cArr4[i25 + 1] = cArr2[(i21 * charValue) + i23];
                        } else {
                            int i26 = (i21 * charValue) + hcVar.f11798i;
                            int i27 = hcVar.f11792a;
                            cArr4[i27] = cArr2[(i20 * charValue) + i17];
                            cArr4[i27 + 1] = cArr2[i26];
                        }
                    }
                }
                hcVar.f11792a += 2;
            }
        }
        for (int i28 = 0; i28 < i10; i28++) {
            cArr4[i28] = (char) (cArr4[i28] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    public static String a(String str) {
        Object[] objArr = new Object[1];
        r("㙀", (byte) (90 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr);
        String intern = ((String) objArr[0]).intern();
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        r("\u0000:\u0003\u0016\u0013\u001b\u0005&*>\u0015$9=>\n\u0019&=\"", (byte) (98 - KeyEvent.normalizeMetaState(0)), 21 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
        sb.append(((String) objArr2[0]).intern());
        A1.c.p(sb, f9838e, intern, str, intern);
        sb.append(f9839f);
        sb.append(intern);
        sb.append(Build.MODEL);
        sb.append(intern);
        sb.append(FaceTecSDK.version());
        sb.append(intern);
        sb.append(locale.toString());
        sb.append(intern);
        sb.append(locale.getLanguage());
        sb.append(intern);
        sb.append(ch.f10491d);
        String obj = sb.toString();
        int i6 = f9844m + 53;
        f9845n = i6 % 128;
        if (i6 % 2 == 0) {
            return obj;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int i6 = f9845n + 123;
        f9844m = i6 % 128;
        int i9 = i6 % 2;
        e(objArr[0], objArr[1], objArr[2]);
        if (i9 != 0) {
            f9844m = (f9845n + 87) % 128;
            return null;
        }
        throw null;
    }

    public static synchronized au e(Context context) {
        synchronized (au.class) {
            try {
                int i6 = f9844m + 115;
                f9845n = i6 % 128;
                if (i6 % 2 == 0) {
                    if (f9834a == null) {
                        f9834a = new au(context);
                    }
                    au auVar = f9834a;
                    int i9 = f9844m + 11;
                    f9845n = i9 % 128;
                    if (i9 % 2 == 0) {
                        return auVar;
                    }
                    int i10 = 57 / 0;
                    return auVar;
                }
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static of d(Context context) {
        f9844m = (f9845n + 7) % 128;
        of ofVar = e(context).j;
        f9844m = (f9845n + 59) % 128;
        return ofVar;
    }

    public static void d(Context context, b bVar) {
        int i6 = f9844m + 19;
        f9845n = i6 % 128;
        if (i6 % 2 == 0) {
            e(context).e(context, bVar);
            int i9 = f9845n + 69;
            f9844m = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 21 / 0;
                return;
            }
            return;
        }
        e(context).e(context, bVar);
        throw null;
    }

    public static String b(Context context) {
        f9844m = (f9845n + 73) % 128;
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        int i6 = f9844m + 81;
        f9845n = i6 % 128;
        if (i6 % 2 == 0) {
            return defaultUserAgent;
        }
        throw null;
    }

    public static /* synthetic */ void b(b bVar, c cVar, String str) {
        int e9 = qb.b.e();
        int k2 = eo.k();
        int a3 = C0497q.AnonymousClass1.a();
        d(ga.AnonymousClass3.a(), 884694494, e9, k2, a3, new Object[]{bVar, cVar, str}, -884694493);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(b bVar, c cVar, String str) {
        f9845n = (f9844m + 21) % 128;
        bVar.onCompletion(cVar, str);
        int i6 = f9844m + 93;
        f9845n = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private synchronized void e(Context context, final b bVar) {
        try {
            final Context applicationContext = context.getApplicationContext();
            try {
                Object[] objArr = new Object[1];
                r("\u0003\t\u000f3(&㗎㗎?0\")&\u001f\u001f\u001e<0\t\u0003.\u0002\u001f\u001e <1'!\u001c\u001c &\u001f\u001f\u001e&,\u0016+)&\u001c>", (byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 25), 44 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr);
                this.j.b(C0477g.d(context, ((String) objArr[0]).intern(), Boolean.FALSE).e(new oa.b().d()).a()).d(new nu() {

                    /* renamed from: d  reason: collision with root package name */
                    public static int f9849d;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f9850e;

                    public static int c() {
                        int i6 = f9849d;
                        int i9 = i6 % 5879422;
                        f9849d = i6 + 1;
                        if (i9 != 0) {
                            return f9850e;
                        }
                        int priority = Thread.currentThread().getPriority();
                        f9850e = priority;
                        return priority;
                    }

                    public final void b(oo ooVar) {
                        String str = "";
                        if (ooVar.a()) {
                            ok c9 = ooVar.c();
                            Context context = applicationContext;
                            if (c9 != null) {
                                str = c9.e();
                            }
                            au.e(context, str, bVar);
                        } else if (ooVar.b() == 401) {
                            int e9 = qb.b.e();
                            int k2 = eo.k();
                            int a3 = C0497q.AnonymousClass1.a();
                            au.d(ga.AnonymousClass3.a(), 884694494, e9, k2, a3, new Object[]{bVar, new c(false, false), str}, -884694493);
                        } else {
                            int e10 = qb.b.e();
                            int k5 = eo.k();
                            int a7 = C0497q.AnonymousClass1.a();
                            au.d(ga.AnonymousClass3.a(), 884694494, e10, k5, a7, new Object[]{bVar, null, ooVar.f12308c}, -884694493);
                        }
                    }

                    public final void b(IOException iOException) {
                        int e9 = qb.b.e();
                        int k2 = eo.k();
                        int a3 = C0497q.AnonymousClass1.a();
                        au.d(ga.AnonymousClass3.a(), 884694494, e9, k2, a3, new Object[]{bVar, null, iOException.toString()}, -884694493);
                    }
                });
                int i6 = f9844m + 99;
                f9845n = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            } catch (C0477g.b e9) {
                e(bVar, (c) null, e9.toString());
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        boolean z9;
        boolean z10;
        C0473e.c e9;
        boolean booleanValue;
        boolean z11 = false;
        Context context = objArr[0];
        String str = objArr[1];
        b bVar = objArr[2];
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object[] objArr2 = new Object[1];
            r("\u001b\u0015\b;", (byte) (113 - View.getDefaultSize(0, 0)), TextUtils.indexOf("", '0', 0, 0) + 5, objArr2);
            JSONObject jSONObject2 = jSONObject.getJSONObject(((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            r("\u001c\u0016", (byte) (Color.blue(0) + 95), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, objArr3);
            if (jSONObject2.getBoolean(((String) objArr3[0]).intern())) {
                try {
                    if (bh.c()) {
                        f9844m = (f9845n + 113) % 128;
                        Object[] objArr4 = new Object[1];
                        q(5 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "￼￻\u0006\u0004", (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 290, (ViewConfiguration.getEdgeSlop() >> 16) + 4, true, objArr4);
                        String string = jSONObject2.getString(((String) objArr4[0]).intern());
                        Object[] objArr5 = new Object[1];
                        r(";\u0012㗺", (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 14), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 2, objArr5);
                        if (!string.equals(((String) objArr5[0]).intern())) {
                            bh.j();
                        } else {
                            bh.h();
                        }
                    }
                    Object[] objArr6 = new Object[1];
                    q(1 - TextUtils.lastIndexOf("", '0', 0), "￻￾￻\u000e", 335 - AndroidCharacter.getMirror('0'), 4 - TextUtils.indexOf("", ""), true, objArr6);
                    e9 = C0473e.c.e(jSONObject.getJSONObject(((String) objArr6[0]).intern()));
                    C0473e.d(context, e9);
                    bh.f10063d = e9.f11031c;
                    f9836c = e9.f11032d;
                    booleanValue = e9.f11033e.booleanValue();
                } catch (Throwable th) {
                    th = th;
                    z11 = true;
                    z10 = false;
                    try {
                        ExpandableListView.getPackedPositionGroup(0);
                        ExpandableListView.getPackedPositionType(0);
                        ba.d(th.getMessage());
                        z9 = z10;
                        e(bVar, new c(z11, z9), "");
                        f9845n = (f9844m + 33) % 128;
                    } catch (Throwable th2) {
                        Throwable th3 = th2;
                        e(bVar, new c(z11, z10), "");
                        throw th3;
                    }
                    C0497q.e(context);
                    ao.d(context);
                    return null;
                }
                try {
                    bh.f10062c = e9.j.intValue();
                    int intValue = e9.f11034f.intValue();
                    if (intValue > 0) {
                        int i6 = f9845n + 23;
                        f9844m = i6 % 128;
                        if (i6 % 2 != 0) {
                            bz.a(context, intValue);
                            f9844m = (f9845n + 25) % 128;
                        } else {
                            bz.a(context, intValue);
                            throw null;
                        }
                    }
                    z9 = booleanValue;
                    z11 = true;
                } catch (Throwable th4) {
                    th = th4;
                    z10 = booleanValue;
                    z11 = true;
                    ExpandableListView.getPackedPositionGroup(0);
                    ExpandableListView.getPackedPositionType(0);
                    ba.d(th.getMessage());
                    z9 = z10;
                    e(bVar, new c(z11, z9), "");
                    f9845n = (f9844m + 33) % 128;
                    C0497q.e(context);
                    ao.d(context);
                    return null;
                }
            } else {
                z9 = false;
            }
        } catch (Throwable th5) {
            th = th5;
            z10 = false;
            ExpandableListView.getPackedPositionGroup(0);
            ExpandableListView.getPackedPositionType(0);
            ba.d(th.getMessage());
            z9 = z10;
            e(bVar, new c(z11, z9), "");
            f9845n = (f9844m + 33) % 128;
            C0497q.e(context);
            ao.d(context);
            return null;
        }
        e(bVar, new c(z11, z9), "");
        f9845n = (f9844m + 33) % 128;
        C0497q.e(context);
        ao.d(context);
        return null;
    }

    private static void c(Context context, String str, b bVar) {
        int d9 = qv.d();
        int a3 = C0497q.AnonymousClass1.a();
        int b9 = dk.b();
        d(fa.AnonymousClass18.c(), 2105556890, d9, a3, b9, new Object[]{context, str, bVar}, -2105556890);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r2 != null) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r2 != null) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void e(com.facetec.sdk.au.b r2, com.facetec.sdk.au.c r3, java.lang.String r4) {
        /*
            int r0 = f9844m
            int r0 = r0 + 113
            int r1 = r0 % 128
            f9845n = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0013
            r0 = 20
            int r0 = r0 / 0
            if (r2 == 0) goto L_0x001e
            goto L_0x0015
        L_0x0013:
            if (r2 == 0) goto L_0x001e
        L_0x0015:
            com.facetec.sdk.G r0 = new com.facetec.sdk.G
            r1 = 1
            r0.<init>(r2, r3, r4, r1)
            android.os.AsyncTask.execute(r0)
        L_0x001e:
            int r2 = f9844m
            int r2 = r2 + 49
            int r3 = r2 % 128
            f9845n = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L_0x002b
            return
        L_0x002b:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.au.e(com.facetec.sdk.au$b, com.facetec.sdk.au$c, java.lang.String):void");
    }

    public final void a(Context context, C0489m mVar, boolean z9, e eVar) {
        int i6;
        String intern;
        Context context2 = context;
        C0489m mVar2 = mVar;
        ea e9 = new ec().d().e();
        eo eoVar = new eo();
        if (mVar2.f11964b == C0501s.FACE_SCAN) {
            Object[] objArr = new Object[1];
            r("\u0000>\u0007\u0002㘪", (byte) (ExpandableListView.getPackedPositionChild(0) + 44), 4 - Process.getGidForName(""), objArr);
            eoVar.e(((String) objArr[0]).intern(), 1);
            Object[] objArr2 = new Object[1];
            r("+\u0016㗮㗮&\u0019;\u001c9<.\u001b9;", (byte) (5 - View.getDefaultSize(0, 0)), 14 - Color.blue(0), objArr2);
            eoVar.b(((String) objArr2[0]).intern(), mVar2.f11966d);
            if (bh.c()) {
                Object[] objArr3 = new Object[1];
                r("?2", (byte) (108 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 3, objArr3);
                eoVar.b(((String) objArr3[0]).intern(), C0485k.f11941c);
            }
            ej d9 = e9.d((Object) mVar2.f11963a);
            Object[] objArr4 = new Object[1];
            r("\u001b\u000e", (byte) (8 - TextUtils.indexOf("", '0')), ((byte) KeyEvent.getModifierMetaStateMask()) + 3, objArr4);
            eoVar.d(((String) objArr4[0]).intern(), d9);
            if (z9) {
                eh ehVar = new eh();
                Object[] objArr5 = new Object[1];
                r("\u001a\u0006\u0003*$9\u0012\u001b3/\u0018>㙯", (byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 113), 13 - Color.argb(0, 0, 0, 0), objArr5);
                ehVar.b(((String) objArr5[0]).intern());
                Object[] objArr6 = new Object[1];
                r("\b;6*", (byte) (65 - TextUtils.getOffsetAfter("", 0)), 4 - (Process.myPid() >> 22), objArr6);
                eoVar.d(((String) objArr6[0]).intern(), ehVar);
            }
            Object[] objArr7 = new Object[1];
            q(11 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "￪\u000b\u0005￼\u0004\u0003\u0003\u0006\t\u0005￼￻￠\u0005\u0006\u0000\n\n￼", 289 - ExpandableListView.getPackedPositionChild(0), (Process.myPid() >> 22) + 19, true, objArr7);
            eoVar.b(((String) objArr7[0]).intern(), mVar2.f11967e);
            Object[] objArr8 = new Object[1];
            q((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 3, "\u0000￺\u0002��￢\u0007\b\u0002\f\f￾￬￼\u0002\r\f\b\u0007", KeyEvent.getDeadChar(0, 0) + 288, 18 - TextUtils.lastIndexOf("", '0', 0, 0), true, objArr8);
            eoVar.b(((String) objArr8[0]).intern(), mVar2.f11970h);
            Object[] objArr9 = new Object[1];
            r("9\":0>\u001c+\u000e&\u0001?;", (byte) ((ViewConfiguration.getTapTimeout() >> 16) + 20), 11 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr9);
            eoVar.b(((String) objArr9[0]).intern(), mVar2.f11969g);
            Object[] objArr10 = new Object[1];
            r(";\u0012!)\u0003\u0016?;", (byte) (View.MeasureSpec.getSize(0) + 1), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 7, objArr10);
            eoVar.b(((String) objArr10[0]).intern(), f9839f);
            Object[] objArr11 = new Object[1];
            q(Color.rgb(0, 0, 0) + 16777219, "�\t\u0001\u0000\u0001\u0012\u0005￿\u0001￪", 285 - View.MeasureSpec.makeMeasureSpec(0, 0), TextUtils.indexOf("", '0', 0) + 11, false, objArr11);
            eoVar.b(((String) objArr11[0]).intern(), Build.MANUFACTURER);
            Object[] objArr12 = new Object[1];
            q(TextUtils.getOffsetAfter("", 0) + 11, "￿\u0000\u0011\u0004￾\u0000￨\n￿\u0000\u0007", Color.argb(0, 0, 0, 0) + 286, (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 10, false, objArr12);
            eoVar.b(((String) objArr12[0]).intern(), Build.MODEL);
            Object[] objArr13 = new Object[1];
            q(3 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "�￼\u0006\u0007\u0001\u000b\n�￮\u000b￧�￻\u0001\u000e", Drawable.resolveOpacity(0, 0) + 289, -16777201 - Color.rgb(0, 0, 0), true, objArr13);
            eoVar.b(((String) objArr13[0]).intern(), Build.VERSION.RELEASE);
            Object[] objArr14 = new Object[1];
            r(";\u0012!)\u0003\u0016>6><3\u0017", (byte) (19 - ExpandableListView.getPackedPositionChild(0)), (Process.myPid() >> 22) + 12, objArr14);
            String intern2 = ((String) objArr14[0]).intern();
            Object[] objArr15 = new Object[1];
            q(5 - Color.green(0), "\u000b\u000e\u0000\n￝\u0000\u0005", (KeyEvent.getMaxKeyCode() >> 16) + 285, (ViewConfiguration.getTapTimeout() >> 16) + 7, true, objArr15);
            eoVar.b(intern2, ((String) objArr15[0]).intern());
            Object[] objArr16 = new Object[1];
            r(";\u0012!)\u0003\u00166\b9=㘨", (byte) (MotionEvent.axisFromString("") + 43), Color.red(0) + 11, objArr16);
            eoVar.b(((String) objArr16[0]).intern(), Build.BRAND);
            Object[] objArr17 = new Object[1];
            q(1 - View.MeasureSpec.getMode(0), "\u000b�￾\u000f\u0002￼￾ￛ\b\b\r\u0005\b￺�￾", 336 - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15, false, objArr17);
            eoVar.b(((String) objArr17[0]).intern(), Build.BOOTLOADER);
            Object[] objArr18 = new Object[1];
            r(";\u0012!)\u0003\u00169':4\u0016\u000b6\u000f$9㘗", (byte) (41 - KeyEvent.keyCodeFromString("")), 17 - TextUtils.indexOf("", "", 0, 0), objArr18);
            eoVar.b(((String) objArr18[0]).intern(), Build.FINGERPRINT);
            Object[] objArr19 = new Object[1];
            q(13 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0010\u000f\u0002￳￨￡￰\u0002\u0000\u0006\u0013\u0002\u0001\u000b\f\u0006", 284 - (KeyEvent.getMaxKeyCode() >> 16), Gravity.getAbsoluteGravity(0, 0) + 16, true, objArr19);
            eoVar.e(((String) objArr19[0]).intern(), Integer.valueOf(Build.VERSION.SDK_INT));
            Object[] objArr20 = new Object[1];
            q((ViewConfiguration.getFadingEdgeLength() >> 16) + 13, "\u0000\u0002￼\u0006￾￼￫\u000f\t\u0000\u0004\u0007￾", 286 - TextUtils.indexOf("", "", 0), 13 - View.MeasureSpec.makeMeasureSpec(0, 0), true, objArr20);
            eoVar.b(((String) objArr20[0]).intern(), f9838e);
            Object[] objArr21 = new Object[1];
            q((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 2, "�\u0003\u0002\u000e\u0003\u0003\u0001￪￹\u0006\u0007", TextUtils.indexOf("", '0') + 294, 11 - Color.red(0), false, objArr21);
            eoVar.b(((String) objArr21[0]).intern(), FaceTecSDK.version());
            Object[] objArr22 = new Object[1];
            r("?03/&\u0001;\b&\u0019=?㙋", (byte) (77 - View.MeasureSpec.getMode(0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 13, objArr22);
            eoVar.e(((String) objArr22[0]).intern(), Integer.valueOf(bh.f10062c));
            Object[] objArr23 = new Object[1];
            q(TextUtils.indexOf("", "", 0, 0) + 18, "\u0005￾ￜ￺\u0006￾\u000b￺￫￾\f\b\u0005\u000e\r\u0002\b\u0007\u0001\u0002\u0000\u0001￾\f\rￚ\u000f￺\u0002\u0005￺￻", 288 - Drawable.resolveOpacity(0, 0), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 31, false, objArr23);
            eoVar.b(((String) objArr23[0]).intern(), ah.f9636d);
            Object[] objArr24 = new Object[1];
            r(";\u0012!)\u0003\u0016$2㘗㘗&\u0016\u0013\u001b<*68㘖", (byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 45), ExpandableListView.getPackedPositionType(0) + 19, objArr24);
            eoVar.b(((String) objArr24[0]).intern(), Arrays.toString(Build.SUPPORTED_ABIS));
        } else {
            Object[] objArr25 = new Object[1];
            r("\"96\u000e9=", (byte) (100 - TextUtils.indexOf("", "", 0)), 6 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr25);
            eoVar.e(((String) objArr25[0]).intern(), 1);
            if (mVar2.f11964b == C0501s.ID_SCAN_ONLY) {
                f9845n = (f9844m + 51) % 128;
                Object[] objArr26 = new Object[1];
                q(TextUtils.lastIndexOf("", '0') + 8, "\u0004\u0003￶￸\b￹￾\u000e\u0001\u0003", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 292, 10 - Color.blue(0), true, objArr26);
                eoVar.e(((String) objArr26[0]).intern(), 1);
                if (mVar2.f11971i) {
                    Object[] objArr27 = new Object[1];
                    r("\"96\u000e9=\u001c>3\u0003$9#\t", (byte) (58 - ExpandableListView.getPackedPositionType(0)), Color.argb(0, 0, 0, 0) + 14, objArr27);
                    eoVar.e(((String) objArr27[0]).intern(), 1);
                    f9844m = (f9845n + 81) % 128;
                }
                mVar2.f11963a.add(cd.a(as.f9814g));
                ej d10 = e9.d((Object) mVar2.f11963a);
                Object[] objArr28 = new Object[1];
                r("\u001b\u000e", (byte) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 8), View.MeasureSpec.getMode(0) + 2, objArr28);
                eoVar.d(((String) objArr28[0]).intern(), d10);
            } else {
                eh ehVar2 = new eh();
                ehVar2.b(cd.a(as.f9814g));
                Object[] objArr29 = new Object[1];
                r("\u001b\u000e", (byte) (9 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), ExpandableListView.getPackedPositionGroup(0) + 2, objArr29);
                eoVar.d(((String) objArr29[0]).intern(), ehVar2);
            }
            Object[] objArr30 = new Object[1];
            q(4 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), "\b￾￺", 299 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, false, objArr30);
            eoVar.e(((String) objArr30[0]).intern(), 1);
            Object[] objArr31 = new Object[1];
            q((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, "￶\u0005\f￻", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 294, 4 - TextUtils.indexOf("", ""), true, objArr31);
            eoVar.b(((String) objArr31[0]).intern(), mVar2.f11969g);
            Object[] objArr32 = new Object[1];
            r("9\"\"9㘚", (byte) (49 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 4, objArr32);
            eoVar.b(((String) objArr32[0]).intern(), mVar2.j);
            Object[] objArr33 = new Object[1];
            r("9\u0000", (byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 8), 1 - ImageFormat.getBitsPerPixel(0), objArr33);
            eoVar.b(((String) objArr33[0]).intern(), bh.f10061b);
            Object[] objArr34 = new Object[1];
            q(KeyEvent.keyCodeFromString("") + 2, "\u0003�", ((Process.getThreadPriority(0) + 20) >> 6) + 285, 2 - (ViewConfiguration.getDoubleTapTimeout() >> 16), true, objArr34);
            eoVar.b(((String) objArr34[0]).intern(), f9838e);
            Object[] objArr35 = new Object[1];
            q(1 - (ViewConfiguration.getPressedStateDuration() >> 16), "￼\u0005", 288 - Process.getGidForName(""), View.resolveSizeAndState(0, 0, 0) + 2, true, objArr35);
            eoVar.b(((String) objArr35[0]).intern(), Build.MODEL);
            Object[] objArr36 = new Object[1];
            r("!\u001f", (byte) (View.combineMeasuredStates(0, 0) + 48), ImageFormat.getBitsPerPixel(0) + 3, objArr36);
            eoVar.b(((String) objArr36[0]).intern(), FaceTecSDK.version());
            Object[] objArr37 = new Object[1];
            q(3 - TextUtils.getTrimmedLength(""), "\u0003\u0003￾￾", Drawable.resolveOpacity(0, 0) + 287, 4 - (ViewConfiguration.getDoubleTapTimeout() >> 16), false, objArr37);
            eoVar.b(((String) objArr37[0]).intern(), UUID.randomUUID().toString());
            Object[] objArr38 = new Object[1];
            r("\u001b\u0015\b;;9\b;", (byte) (View.resolveSize(0, 0) + 54), (ViewConfiguration.getJumpTapTimeout() >> 16) + 8, objArr38);
            eoVar.b(((String) objArr38[0]).intern(), "");
            Object[] objArr39 = new Object[1];
            r("9\"", (byte) (AndroidCharacter.getMirror('0') - ' '), 2 - KeyEvent.keyCodeFromString(""), objArr39);
            eoVar.b(((String) objArr39[0]).intern(), f9839f);
        }
        Object[] objArr40 = new Object[1];
        r("\u0000:\u0003\u0016\u0013\u001b\u0002.*>\u0012,6\u000f\u0012\u0003㗵", (byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 12), 17 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr40);
        SharedPreferences sharedPreferences = context2.getSharedPreferences(((String) objArr40[0]).intern(), 0);
        Object[] objArr41 = new Object[1];
        r("\u0000:\u0003\u0016\u0013\u001b\u0002.*>\u0012,6\u000f\u0012\u0003/+\u0006#6,\u0016\u000b#\u0016\u0018=#)", (byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 107), TextUtils.indexOf("", '0') + 31, objArr41);
        String string = sharedPreferences.getString(((String) objArr41[0]).intern(), (String) null);
        if (string != null) {
            f9844m = (f9845n + 11) % 128;
            Object[] objArr42 = new Object[1];
            q(1 - Color.blue(0), "�\u0004\u0001￹\u0005", TextUtils.indexOf("", '0', 0) + 290, Drawable.resolveOpacity(0, 0) + 5, true, objArr42);
            eoVar.b(((String) objArr42[0]).intern(), string);
            i6 = 0;
        } else {
            Object[] objArr43 = new Object[1];
            q((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), "�\u0004\u0001￹\u0005", View.MeasureSpec.makeMeasureSpec(0, 0) + 289, (ViewConfiguration.getScrollBarSize() >> 8) + 5, true, objArr43);
            i6 = 0;
            eoVar.b(((String) objArr43[0]).intern(), "");
        }
        String str = mVar2.f11965c;
        if (str == null || str.isEmpty()) {
            Object[] objArr44 = new Object[1];
            q((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24, "\u0010\u0012\u0006￑\u000b\u0017\u0018\u0004\u0010\u0012\u0012\u001d￑\f\u0013\u0004ￒￒ￝\u0016\u0013\u0017\u0017\u000b\u0011\u0012\f\u0016\u0016\b\u0016ￒ\u0010\u0012\u0012\u001dￒￔ￑ￔ\u0019ￒ\f\u0013\u0004ￒ", 278 - View.combineMeasuredStates(0, 0), 46 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, objArr44);
            intern = ((String) objArr44[0]).intern();
            f9845n = (f9844m + 105) % 128;
        } else {
            Object[] objArr45 = new Object[1];
            r("\u0016\u000b\u0016&\u000f>\u0016&\u001f\u0015\u0011\u001b&\u0001㙽", (byte) ((TypedValue.complexToFloat(i6) > 0.0f ? 1 : (TypedValue.complexToFloat(i6) == 0.0f ? 0 : -1)) + 126), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 15, objArr45);
            eoVar.b(((String) objArr45[0]).intern(), str);
            Object[] objArr46 = new Object[1];
            r("\u0003\t\u000f3(&㘎㘎\u0000>\u0007\u0002\u0012+&\u001f\u001f\u001e<0\t\u0003.\u0002\u001f\u001e&\u00105+\u001c &\u001f\u001f\u001e\"< 94:&6\t#\u000e6\t\u000f\u0016&㙁", (byte) (89 - Color.green(0)), 53 - KeyEvent.keyCodeFromString(""), objArr46);
            intern = ((String) objArr46[0]).intern();
        }
        final String str2 = intern;
        try {
            on a3 = C0477g.a(context2, str2, eoVar);
            try {
                final Context context3 = context;
                final e eVar2 = eVar;
                final boolean z10 = z9;
                this.j.b(a3).d(new nu() {

                    /* renamed from: c  reason: collision with root package name */
                    public static int f9854c;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f9855e;

                    public static int d() {
                        int i6 = f9854c;
                        int i9 = i6 % 9750728;
                        f9854c = i6 + 1;
                        if (i9 != 0) {
                            return f9855e;
                        }
                        int myPid = Process.myPid();
                        f9855e = myPid;
                        return myPid;
                    }

                    public final void b(oo ooVar) {
                        String str;
                        C0497q.f12652a = true;
                        if (ooVar.b() != 200) {
                            if (ooVar.c() != null) {
                                str = ooVar.c().e();
                            } else {
                                str = "";
                            }
                            Context context = context3;
                            C0469c cVar = C0469c.DIAGNOSTIC_UPLOAD_ERROR;
                            StringBuilder sb = new StringBuilder("- URL: ");
                            sb.append(str2);
                            sb.append(" - Status code: ");
                            sb.append(ooVar.b());
                            sb.append(" - Response body: ");
                            sb.append(str);
                            C0497q.d(context, cVar, sb.toString(), (Throwable) null);
                        }
                        if (ooVar.a()) {
                            au.f9837d++;
                            eVar2.e();
                            return;
                        }
                        eVar2.c(z10);
                    }

                    public final void b(IOException iOException) {
                        Context context = context3;
                        C0469c cVar = C0469c.DIAGNOSTIC_UPLOAD_ERROR;
                        StringBuilder sb = new StringBuilder("Diagnostic Upload failed with IOException: ");
                        sb.append(iOException.getMessage());
                        C0497q.d(context, cVar, sb.toString(), (Throwable) iOException);
                        eVar2.c(z10);
                    }
                });
            } catch (C0477g.b e10) {
                e = e10;
                e.printStackTrace();
            }
        } catch (C0477g.b e11) {
            e = e11;
            e.printStackTrace();
        }
    }

    public static void a() {
        f9841h = -697709235;
        f9842k = new char[]{50145, 50113, 50127, 50129, 50142, 50135, 50122, 50149, 50156, 50163, 50160, 50141, 50068, 50151, 50139, 50134, 50136, 50057, 50130, 50124, 50114, 50148, 50077, 50157, 50072, 50143, 50172, 50169, 50056, 50116, 50118, 50154, 50067, 50112, 50170, 50146, 50054, 50133, 50052, 50131, 50158, 50174, 50055, 50117, 50152, 50075, 50138, 50168, 50155, 50161, 50126, 50074, 50140, 50153, 50150, 50137, 50120, 50076, 50125, 50128, 50119, 50173, 50144, 50159};
        f9843l = 63035;
    }
}
