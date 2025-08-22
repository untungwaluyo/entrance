package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

class ca {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static /* synthetic */ boolean f10399a = true;

    /* renamed from: b  reason: collision with root package name */
    private static int f10400b;

    /* renamed from: c  reason: collision with root package name */
    private static int f10401c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static long f10402d;

    /* renamed from: e  reason: collision with root package name */
    private static int f10403e = 0;
    private static int j = 1;

    public enum d {
        NOT_PRESENT,
        INVALID,
        VALIDATED
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            byte[] r0 = $$a
            int r6 = r6 * 4
            int r6 = r6 + 118
            int r8 = r8 * 4
            int r1 = r8 + 1
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r6 = r7
            r4 = r8
            r3 = 0
            goto L_0x002a
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L_0x002a:
            int r7 = r7 + r4
            int r6 = r6 + 1
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ca.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        f10400b = 0;
        c();
        Color.blue(0);
        ViewConfiguration.getKeyRepeatTimeout();
        f10400b = (j + 121) % 128;
    }

    private static boolean c(byte[] bArr, byte[] bArr2) {
        Object[] objArr = new Object[1];
        f("럃밇랎褍炴燮ᩇ抶똌伥Ҳᷨ揄搖㯣젩ࢱ骬滙㙚쾵蔃鹸롳䢙蠁᤼插뗊丿֞Ḓ抬擭㣏줃ྜྷ駄演㕲캊艫黥륎䧍远ᠸ撆듌仭ˌἷ憆揘㤿쩊ཕ颬氋㐛쵍荞龞릊䫉軅ᜇ攩믢䷽ϻၹ慆抿㙻쭤๙靺浸㬅창莺邧뚽䭬跽៿昝몫䲊\u000eᄛ恅憞㜝쮝ണ陌橾㫾쬛肅釹럖䰔貟ᛝ朮먑", Color.blue(0), objArr);
        PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(((String) objArr[0]).intern(), 0)));
        Signature instance = Signature.getInstance("SHA256withECDSA");
        instance.initVerify(generatePublic);
        instance.update(bArr);
        boolean verify = instance.verify(bArr2);
        f10403e = (f10401c + 61) % 128;
        return verify;
    }

    public static d e(Context context, String str, String str2) {
        long j5;
        Properties properties = new Properties();
        try {
            properties.load(new StringReader(str));
            f10403e = (f10401c + 91) % 128;
            String property = properties.getProperty("expiryDate", "");
            String replaceAll = properties.getProperty("appId", "").replaceAll("\"", "");
            String property2 = properties.getProperty("key", "");
            if (property.isEmpty() || replaceAll.isEmpty() || property2.isEmpty()) {
                return d.INVALID;
            }
            String property3 = properties.getProperty("features", "");
            if (!c(context, replaceAll)) {
                return d.INVALID;
            }
            try {
                Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(property);
                if (!(!replaceAll.equals("*"))) {
                    j5 = 7;
                } else {
                    j5 = 14;
                }
                if (f10399a || parse != null) {
                    if (new Date().after(new Date(TimeUnit.DAYS.toMillis(j5) + parse.getTime()))) {
                        f10403e = (f10401c + 83) % 128;
                        return d.INVALID;
                    }
                    byte[] c9 = c(property2);
                    byte[] copyOfRange = Arrays.copyOfRange(c9, 1, c9.length);
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(replaceAll);
                        sb.append(property);
                        sb.append(property3);
                        String obj = sb.toString();
                        Object[] objArr = new Object[1];
                        f("큌?큭釲䂮﬋?ԟ햨깯㗩穆B蕻ઍ꿤欧箌徇蒿嗇⺆됳蓮", (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1, objArr);
                        boolean c10 = c(bk.d(((String) objArr[0]).intern().getBytes(), obj), copyOfRange);
                        if (c10) {
                            int i6 = f10403e + 9;
                            f10401c = i6 % 128;
                            if (i6 % 2 == 0) {
                                property3.isEmpty();
                                throw null;
                            } else if (!property3.isEmpty()) {
                                if (Arrays.asList(property3.split(",")).contains("rlo")) {
                                    bz.f10334b = true;
                                }
                            }
                        }
                        if (!c10) {
                            return d.INVALID;
                        }
                        d dVar = d.VALIDATED;
                        f10403e = (f10401c + 113) % 128;
                        return dVar;
                    } catch (Exception unused) {
                        return d.INVALID;
                    }
                } else {
                    throw new AssertionError();
                }
            } catch (ParseException unused2) {
                return d.INVALID;
            }
        } catch (IOException unused3) {
            return d.NOT_PRESENT;
        }
    }

    private static void f(String str, int i6, Object[] objArr) {
        Object obj;
        if (str != null) {
            int i9 = $11 + 77;
            $10 = i9 % 128;
            if (i9 % 2 == 0) {
                obj = str.toCharArray();
            } else {
                str.toCharArray();
                throw null;
            }
        } else {
            obj = str;
        }
        hg hgVar = new hg();
        char[] b9 = hg.b(f10402d ^ -2999983094288759713L, (char[]) obj, i6);
        hgVar.f11805e = 4;
        while (true) {
            int i10 = hgVar.f11805e;
            if (i10 < b9.length) {
                $11 = ($10 + 19) % 128;
                int i11 = i10 - 4;
                hgVar.f11804d = i11;
                long j5 = (long) (b9[i10] ^ b9[i10 % 4]);
                long j9 = (long) i11;
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = Long.valueOf(f10402d);
                    objArr2[1] = Long.valueOf(j9);
                    objArr2[0] = Long.valueOf(j5);
                    Object c9 = jf.c(-797244403);
                    if (c9 == null) {
                        int indexOf = TextUtils.indexOf("", '0', 0, 0) + 365;
                        byte b10 = (byte) 0;
                        byte b11 = (byte) b10;
                        String $$c = $$c(b10, b11, (byte) b11);
                        Class cls = Long.TYPE;
                        c9 = jf.c(24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (-1 - TextUtils.indexOf("", '0', 0)), indexOf, 14696483, false, $$c, new Class[]{cls, cls, cls});
                    }
                    b9[i10] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = hgVar;
                    objArr3[0] = hgVar;
                    Object c10 = jf.c(789480839);
                    if (c10 == null) {
                        Class<Object> cls2 = Object.class;
                        c10 = jf.c(View.getDefaultSize(0, 0) + 22, (char) (61294 - Color.red(0)), KeyEvent.keyCodeFromString("") + 191, -6962775, false, "y", new Class[]{cls2, cls2});
                    }
                    ((Method) c10).invoke((Object) null, objArr3);
                    $11 = ($10 + 1) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                objArr[0] = new String(b9, 4, b9.length - 4);
                return;
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{9, -48, -34, 39};
        $$b = 147;
    }

    private static byte[] c(String str) {
        int length;
        int i6;
        int i9 = f10403e + 7;
        f10401c = i9 % 128;
        int i10 = 0;
        if (i9 % 2 == 0) {
            length = str.length();
            i6 = length % 4;
        } else {
            length = str.length();
            i6 = length / 2;
        }
        byte[] bArr = new byte[i6];
        while (i10 < length) {
            f10403e = (f10401c + 103) % 128;
            bArr[i10 / 2] = (byte) (Character.digit(str.charAt(i10 + 1), 16) + (Character.digit(str.charAt(i10), 16) << 4));
            i10 += 2;
            f10403e = (f10401c + 27) % 128;
        }
        return bArr;
    }

    private static boolean c(Context context, String str) {
        String[] strArr;
        int i6;
        int i9;
        boolean z9;
        int length;
        int i10 = f10403e + 33;
        f10401c = i10 % 128;
        if (i10 % 2 == 0) {
            strArr = str.split(",");
            i9 = strArr.length;
            i6 = 1;
        } else {
            strArr = str.split(",");
            i9 = strArr.length;
            i6 = 0;
        }
        while (i6 < i9) {
            f10403e = (f10401c + 109) % 128;
            String str2 = strArr[i6];
            if (!(!str2.endsWith("*"))) {
                int i11 = f10403e + 81;
                f10401c = i11 % 128;
                if (i11 % 2 == 0) {
                    length = str2.length() % 1;
                } else {
                    length = str2.length() - 1;
                }
                z9 = context.getPackageName().startsWith(str2.substring(0, length));
            } else {
                z9 = str2.equals(context.getPackageName());
            }
            if (!z9) {
                i6++;
            } else {
                f10403e = (f10401c + 29) % 128;
                return true;
            }
        }
        return false;
    }

    public static void c() {
        f10402d = 8350538628940493075L;
    }
}
