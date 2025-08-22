package com.facetec.sdk;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.fa;
import com.facetec.sdk.fo;
import com.facetec.sdk.fw;
import com.facetec.sdk.nn;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

final class bz {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static String f10333a = "";

    /* renamed from: b  reason: collision with root package name */
    static boolean f10334b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f10335c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f10336d = false;

    /* renamed from: e  reason: collision with root package name */
    private static String f10337e = "";

    /* renamed from: f  reason: collision with root package name */
    private static int f10338f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f10339g;

    /* renamed from: h  reason: collision with root package name */
    private static LinkedList<Long> f10340h;

    /* renamed from: i  reason: collision with root package name */
    private static int[] f10341i;
    private static long j;

    /* renamed from: k  reason: collision with root package name */
    private static int f10342k;

    /* renamed from: l  reason: collision with root package name */
    private static int f10343l = 1;

    /* renamed from: m  reason: collision with root package name */
    private static int f10344m = 1;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = $$a
            int r8 = r8 * 2
            int r8 = 110 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L_0x0018
            r3 = r1
            r4 = 0
            r1 = r8
            r8 = r7
            goto L_0x0030
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r8
            int r7 = r7 + 1
            r0[r3] = r4
            if (r3 != r6) goto L_0x0026
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0026:
            byte r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L_0x0030:
            int r7 = -r7
            int r7 = r7 + r1
            r1 = r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bz.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        f10342k = 0;
        b();
        f10342k = (f10343l + 11) % 128;
    }

    public static void a(Context context) {
        f10338f = (f10344m + 55) % 128;
        if (!f10336d) {
            f10340h = new LinkedList<>();
            j = 0;
            f10339g = false;
            f10333a = context.getPackageName();
            f10337e = Settings.Secure.getString(context.getContentResolver(), "android_id");
            f10335c = j(context);
            f10336d = true;
            int i6 = f10344m + 11;
            f10338f = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }
    }

    public static void b(Context context) {
        f10344m = (f10338f + 29) % 128;
        if (f10336d) {
            if (!f10340h.isEmpty()) {
                f10340h.removeLast();
                h(context);
            }
            f10344m = (f10338f + 53) % 128;
        }
    }

    public static void c(Context context) {
        f10338f = (f10344m + 87) % 128;
        if (!f10339g) {
            f10339g = true;
            while (f10340h.size() > 3) {
                f10338f = (f10344m + 79) % 128;
                f10340h.removeFirst();
            }
            h(context);
        }
        f10344m = (f10338f + 9) % 128;
    }

    public static void d(Context context) {
        int i6 = f10344m + 35;
        f10338f = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        } else if (f10336d) {
            if (!f10340h.isEmpty()) {
                f10344m = (f10338f + 69) % 128;
                f10340h.removeLast();
            }
            e(context);
        }
    }

    public static void e(Context context) {
        int i6 = f10344m;
        f10338f = (i6 + 35) % 128;
        if (!f10336d) {
            int i9 = i6 + 23;
            f10338f = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
            return;
        }
        f10340h.add(Long.valueOf(new Date().getTime()));
        h(context);
    }

    public static boolean f(Context context) {
        int i6 = f10344m;
        f10338f = (i6 + 19) % 128;
        if (!bd.f9990d) {
            long i9 = i(context);
            if (i9 <= 0) {
                int i10 = f10344m + 77;
                f10338f = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 16 / 0;
                }
                return false;
            } else if (new Date().getTime() < i9) {
                return true;
            } else {
                return false;
            }
        } else {
            f10338f = (i6 + 107) % 128;
            return false;
        }
    }

    private static void g(Context context) {
        a(fw.AnonymousClass3.a(), -1823967481, new Object[]{context}, 1823967483, nn.c.d(), fw.AnonymousClass3.a(), pn.e());
    }

    private static void h(Context context) {
        int i6 = f10338f;
        int i9 = i6 + 23;
        f10344m = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        } else if (context == null) {
            f10344m = (i6 + 107) % 128;
        } else {
            db.e(new L(context, 7));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
        if (j != 0) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0055, code lost:
        if (j != 0) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0066, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long i(android.content.Context r12) {
        /*
            r0 = 0
            r1 = 1
            int r2 = f10338f
            int r2 = r2 + 81
            int r3 = r2 % 128
            f10344m = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 != 0) goto L_0x0034
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r0] = r12
            int r9 = com.facetec.sdk.nn.c.d()
            int r5 = com.facetec.sdk.fw.AnonymousClass3.a()
            int r10 = com.facetec.sdk.fw.AnonymousClass3.a()
            int r11 = com.facetec.sdk.pn.e()
            r6 = -1823967481(0xffffffff93487707, float:-2.5302234E-27)
            r8 = 1823967483(0x6cb788fb, float:1.7750424E27)
            a(r5, r6, r7, r8, r9, r10, r11)
            long r0 = j
            int r12 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r12 == 0) goto L_0x0066
            goto L_0x0057
        L_0x0034:
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r0] = r12
            int r9 = com.facetec.sdk.nn.c.d()
            int r5 = com.facetec.sdk.fw.AnonymousClass3.a()
            int r10 = com.facetec.sdk.fw.AnonymousClass3.a()
            int r11 = com.facetec.sdk.pn.e()
            r6 = -1823967481(0xffffffff93487707, float:-2.5302234E-27)
            r8 = 1823967483(0x6cb788fb, float:1.7750424E27)
            a(r5, r6, r7, r8, r9, r10, r11)
            long r0 = j
            int r12 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r12 == 0) goto L_0x0066
        L_0x0057:
            long r0 = j
            r2 = 300000(0x493e0, double:1.482197E-318)
            long r0 = r0 + r2
            int r12 = f10338f
            int r12 = r12 + 89
            int r12 = r12 % 128
            f10344m = r12
            return r0
        L_0x0066:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bz.i(android.content.Context):long");
    }

    public static void init$0() {
        $$a = new byte[]{30, -117, 97, -19};
        $$b = 70;
    }

    private static boolean j(Context context) {
        int i6 = f10338f + 21;
        f10344m = i6 % 128;
        boolean z9 = true;
        if (i6 % 2 == 0) {
            try {
                n(context);
            } catch (FileNotFoundException unused) {
                return true;
            } catch (Exception e9) {
                e = e9;
                ba.d(e.getMessage());
                e.getStackTrace();
                return z9;
            }
        } else {
            try {
                n(context);
            } catch (FileNotFoundException unused2) {
                return false;
            } catch (Exception e10) {
                e = e10;
                z9 = false;
                ba.d(e.getMessage());
                e.getStackTrace();
                return z9;
            }
        }
        f10338f = (f10344m + 95) % 128;
        return true;
    }

    private static void n(Context context) {
        int a3 = fo.AnonymousClass2.a();
        int c9 = fa.AnonymousClass13.c();
        byte[] d9 = bi.d(new File(context.getCacheDir(), e()), (byte[]) a(c9, 284919791, new Object[0], -284919791, a3, nn.c.d(), nn.c.d()));
        JSONObject jSONObject = new JSONObject(new String(d9, 0, d9.length, StandardCharsets.UTF_8));
        f10340h.clear();
        Object[] objArr = new Object[1];
        p(new int[]{-1438897969, -250449886}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, objArr);
        JSONArray optJSONArray = jSONObject.optJSONArray(((String) objArr[0]).intern());
        if (optJSONArray != null) {
            f10338f = (f10344m + 29) % 128;
            int i6 = 0;
            while (i6 < optJSONArray.length()) {
                f10340h.add(Long.valueOf(optJSONArray.getLong(i6)));
                i6++;
                f10344m = (f10338f + 109) % 128;
            }
            Collections.sort(f10340h);
        }
        Object[] objArr2 = new Object[1];
        p(new int[]{-1261949965, 383370146}, View.MeasureSpec.makeMeasureSpec(0, 0) + 2, objArr2);
        j = jSONObject.optLong(((String) objArr2[0]).intern(), 0);
        Object[] objArr3 = new Object[1];
        p(new int[]{-693649044, -724393941}, 2 - Drawable.resolveOpacity(0, 0), objArr3);
        f10339g = jSONObject.optBoolean(((String) objArr3[0]).intern(), false);
    }

    private static void p(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int[] iArr2;
        int[] iArr3 = iArr;
        int i9 = 16;
        int i10 = 0;
        int i11 = 1;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr3.length * 2)];
        int[] iArr4 = f10341i;
        int i12 = -1061859755;
        float f9 = 0.0f;
        if (iArr4 != null) {
            int length = iArr4.length;
            int[] iArr5 = new int[length];
            int i13 = 0;
            while (i13 < length) {
                $11 = ($10 + 121) % 128;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i10] = Integer.valueOf(iArr4[i13]);
                    Object c9 = jf.c(i12);
                    if (c9 == null) {
                        byte b9 = (byte) i10;
                        byte b10 = (byte) b9;
                        c9 = jf.c((AudioTrack.getMinVolume() > f9 ? 1 : (AudioTrack.getMinVolume() == f9 ? 0 : -1)) + 24, (char) (ViewConfiguration.getKeyRepeatDelay() >> i9), KeyEvent.keyCodeFromString("") + 1178, 271452795, false, $$c(b9, b10, (byte) (b10 + 5)), new Class[]{Integer.TYPE});
                    }
                    iArr5[i13] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i13++;
                    i9 = 16;
                    i10 = 0;
                    i12 = -1061859755;
                    f9 = 0.0f;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            $10 = ($11 + 65) % 128;
            iArr4 = iArr5;
        }
        int length2 = iArr4.length;
        int[] iArr6 = new int[length2];
        int[] iArr7 = f10341i;
        if (iArr7 != null) {
            int length3 = iArr7.length;
            int[] iArr8 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = new Object[i11];
                objArr3[0] = Integer.valueOf(iArr7[i14]);
                Object c10 = jf.c(-1061859755);
                if (c10 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    iArr2 = iArr7;
                    c10 = jf.c((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 23, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1178, 271452795, false, $$c(b11, b12, (byte) (b12 + 5)), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr7;
                }
                iArr8[i14] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                i14++;
                iArr7 = iArr2;
                i11 = 1;
            }
            iArr7 = iArr8;
        } else {
            int[] iArr9 = iArr7;
        }
        char c11 = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i15 = gzVar.f11767e;
            if (i15 < iArr3.length) {
                int i16 = iArr3[i15];
                int i17 = 16;
                char c12 = (char) (i16 >> 16);
                cArr[c11] = c12;
                char c13 = (char) i16;
                cArr[1] = c13;
                char c14 = (char) (iArr3[i15 + 1] >> 16);
                cArr[2] = c14;
                char c15 = (char) iArr3[i15 + 1];
                cArr[3] = c15;
                gzVar.f11765a = (c12 << 16) + c13;
                gzVar.f11766d = (c14 << 16) + c15;
                gz.c(iArr6);
                int i18 = 0;
                while (true) {
                    cls = Object.class;
                    if (i18 >= i17) {
                        break;
                    }
                    $10 = ($11 + 123) % 128;
                    int i19 = gzVar.f11765a ^ iArr6[i18];
                    gzVar.f11765a = i19;
                    int b13 = gz.b(i19);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = gzVar;
                    objArr4[2] = gzVar;
                    objArr4[1] = Integer.valueOf(b13);
                    objArr4[0] = gzVar;
                    Object c16 = jf.c(1049675146);
                    if (c16 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = (byte) b14;
                        c16 = jf.c(24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) TextUtils.indexOf("", ""), 546 - View.MeasureSpec.getSize(0), -301235804, false, $$c(b14, b15, (byte) b15), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr4)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i18++;
                    i17 = 16;
                }
                int i20 = gzVar.f11765a;
                int i21 = gzVar.f11766d;
                gzVar.f11765a = i21;
                gzVar.f11766d = i20;
                int i22 = i20 ^ iArr6[16];
                gzVar.f11766d = i22;
                int i23 = i21 ^ iArr6[17];
                gzVar.f11765a = i23;
                cArr[0] = (char) (i23 >>> 16);
                cArr[1] = (char) i23;
                cArr[2] = (char) (i22 >>> 16);
                cArr[3] = (char) i22;
                gz.c(iArr6);
                int i24 = gzVar.f11767e;
                cArr2[i24 * 2] = cArr[0];
                cArr2[(i24 * 2) + 1] = cArr[1];
                cArr2[(i24 * 2) + 2] = cArr[2];
                cArr2[(i24 * 2) + 3] = cArr[3];
                Object[] objArr5 = new Object[2];
                objArr5[1] = gzVar;
                objArr5[0] = gzVar;
                Object c17 = jf.c(727041434);
                if (c17 == null) {
                    byte b16 = (byte) 0;
                    byte b17 = (byte) b16;
                    c17 = jf.c(23 - View.MeasureSpec.getSize(0), (char) ((Process.myTid() >> 22) + 32492), 2042 - View.combineMeasuredStates(0, 0), -70352460, false, $$c(b16, b17, (byte) (b17 + 1)), new Class[]{cls, cls});
                }
                ((Method) c17).invoke((Object) null, objArr5);
                $11 = ($10 + 5) % 128;
                c11 = 0;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    private static void e(File file) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<Long> it = f10340h.iterator();
        while (it.hasNext()) {
            int i6 = f10344m + 63;
            f10338f = i6 % 128;
            if (i6 % 2 != 0) {
                jSONArray.put(it.next().longValue());
                int i9 = 43 / 0;
            } else {
                jSONArray.put(it.next().longValue());
            }
        }
        Object[] objArr = new Object[1];
        p(new int[]{-1438897969, -250449886}, 1 - TextUtils.lastIndexOf("", '0', 0), objArr);
        jSONObject.put(((String) objArr[0]).intern(), jSONArray);
        Object[] objArr2 = new Object[1];
        p(new int[]{-1261949965, 383370146}, (ViewConfiguration.getTouchSlop() >> 8) + 2, objArr2);
        jSONObject.put(((String) objArr2[0]).intern(), j);
        Object[] objArr3 = new Object[1];
        p(new int[]{-693649044, -724393941}, Process.getGidForName("") + 3, objArr3);
        jSONObject.put(((String) objArr3[0]).intern(), f10339g);
        Object[] objArr4 = new Object[1];
        p(new int[]{1951307259, 134939780}, 1 - (Process.myPid() >> 22), objArr4);
        jSONObject.put(((String) objArr4[0]).intern(), ba.e(16, 128));
        int a3 = fo.AnonymousClass2.a();
        int c9 = fa.AnonymousClass13.c();
        bi.b(new File(file, e()), (byte[]) a(c9, 284919791, new Object[0], -284919791, a3, nn.c.d(), nn.c.d()), jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        int i10 = f10338f + 31;
        f10344m = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 32 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001b, code lost:
        if (f10340h.isEmpty() == false) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        if (f10340h.isEmpty() == false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object b(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            android.content.Context r11 = (android.content.Context) r11
            int r1 = f10338f
            int r1 = r1 + 7
            int r2 = r1 % 128
            f10344m = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L_0x001e
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            boolean r1 = r1.isEmpty()
            r3 = 35
            int r3 = r3 / r0
            if (r1 != 0) goto L_0x00d7
            goto L_0x0026
        L_0x001e:
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x00d7
        L_0x0026:
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            int r1 = r1.size()
            long r3 = (long) r1
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            java.lang.Object r1 = r1.peekLast()
            java.lang.Long r1 = (java.lang.Long) r1
            long r5 = r1.longValue()
            boolean r1 = f10334b
            if (r1 == 0) goto L_0x0050
            int r1 = f10344m
            int r1 = r1 + 33
            int r7 = r1 % 128
            f10338f = r7
            int r1 = r1 % 2
            r7 = 600000(0x927c0, double:2.964394E-318)
            if (r1 == 0) goto L_0x0053
            r1 = 22
            int r1 = r1 / r0
            goto L_0x0053
        L_0x0050:
            r7 = 300000(0x493e0, double:1.482197E-318)
        L_0x0053:
            long r7 = r5 - r7
        L_0x0055:
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x009d
            int r1 = f10338f
            int r1 = r1 + 5
            int r9 = r1 % 128
            f10344m = r9
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0091
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            java.lang.Object r1 = r1.peekFirst()
            java.lang.Long r1 = (java.lang.Long) r1
            long r9 = r1.longValue()
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x009d
            int r1 = f10344m
            int r1 = r1 + 33
            int r9 = r1 % 128
            f10338f = r9
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x008b
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            r1.removeFirst()
            goto L_0x0055
        L_0x008b:
            java.util.LinkedList<java.lang.Long> r11 = f10340h
            r11.removeFirst()
            throw r2
        L_0x0091:
            java.util.LinkedList<java.lang.Long> r11 = f10340h
            java.lang.Object r11 = r11.peekFirst()
            java.lang.Long r11 = (java.lang.Long) r11
            r11.longValue()
            throw r2
        L_0x009d:
            boolean r1 = f10334b
            if (r1 == 0) goto L_0x00a4
            r7 = 16
            goto L_0x00a6
        L_0x00a4:
            r7 = 14
        L_0x00a6:
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            int r1 = r1.size()
            long r9 = (long) r1
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 < 0) goto L_0x00b8
            j = r5
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            r1.clear()
        L_0x00b8:
            java.util.LinkedList<java.lang.Long> r1 = f10340h
            int r1 = r1.size()
            long r5 = (long) r1
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x00d7
            int r1 = f10344m
            int r1 = r1 + 71
            int r3 = r1 % 128
            f10338f = r3
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x00d3
            h(r11)
            goto L_0x00d7
        L_0x00d3:
            h(r11)
            throw r2
        L_0x00d7:
            int r11 = f10338f
            int r11 = r11 + 29
            int r1 = r11 % 128
            f10344m = r1
            int r11 = r11 % 2
            if (r11 != 0) goto L_0x00e6
            r11 = 43
            int r11 = r11 / r0
        L_0x00e6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bz.b(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        Context context = objArr[0];
        f10344m = (f10338f + 25) % 128;
        try {
            e(context.getCacheDir());
            int i6 = f10338f + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
            f10344m = i6 % 128;
            if (i6 % 2 == 0) {
                int i9 = 58 / 0;
            }
            return null;
        } catch (Exception e9) {
            ba.d(e9.getMessage());
            return null;
        }
    }

    public static void a(Context context, int i6) {
        if (!f10335c) {
            int i9 = f10338f + 107;
            f10344m = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            } else if (i6 > 0) {
                long time = new Date().getTime();
                f10338f = (f10344m + 97) % 128;
                for (int i10 = 0; i10 < i6; i10++) {
                    f10340h.add(Long.valueOf(time));
                }
                h(context);
                f10338f = (f10344m + 51) % 128;
            }
        }
    }

    public static /* synthetic */ Object a(int i6, int i9, Object[] objArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i9;
        int i15 = ~i10;
        int i16 = ~i11;
        int i17 = ~(i11 | i10);
        int i18 = (~(i14 | i15 | i16)) | (~(i9 | i10)) | i17;
        int i19 = (i18 * 325430244) + (237349861 * i10) + (-413510627 * i9) + 1558183936;
        int i20 = ~(i14 | i10);
        int i21 = i17 | i14 | (~(i15 | i16));
        int i22 = -88080384 * i6;
        int i23 = (469762048 * i13) + (-1337982976 * i12) + i22 + (-325430244 * i21) + (325430244 * i20) + i19;
        int i24 = (1735201104 * i13) + (1349231875 * i12) + i9 + i10 + i6;
        int i25 = i24 * i24;
        int i26 = i18 * -836;
        int i27 = i20 * -836;
        int i28 = i21 * 836;
        int i29 = i6 * 236313959;
        int i30 = i12 * -66979019;
        int i31 = i13 * -1872492752;
        int i32 = i25 * -417333248;
        int i33 = i32 + i31 + i30 + i29 + i28 + i27 + i26 + (i10 * 236313123) + ((i9 * 236314795) - 374860141);
        int i34 = (i33 * i33 * 639631360) + (1272971264 * i25) + i23;
        if (i34 == 1) {
            return c(objArr);
        }
        if (i34 == 2) {
            return b(objArr);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f10333a);
        sb.append(f10337e);
        Object[] objArr2 = new Object[1];
        p(new int[]{-71983777, 1202231456, 507955712, -1500604101, 330008322, 1901676651}, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 10, objArr2);
        sb.append(((String) objArr2[0]).intern());
        byte[] e9 = bk.e(sb.toString());
        f10338f = (f10344m + 35) % 128;
        return e9;
    }

    private static byte[] a() {
        int a3 = fo.AnonymousClass2.a();
        return (byte[]) a(fa.AnonymousClass13.c(), 284919791, new Object[0], -284919791, a3, nn.c.d(), nn.c.d());
    }

    private static String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(f10333a);
        sb.append(f10337e);
        Object[] objArr = new Object[1];
        p(new int[]{-71983777, 1202231456, 507955712, -1500604101, -287662254, -288499709, 925034572, 686408780, -1964154974, -646333839, 779551319, -284580664}, 21 - KeyEvent.normalizeMetaState(0), objArr);
        sb.append(((String) objArr[0]).intern());
        String b9 = bk.b(sb.toString());
        int i6 = f10338f + 39;
        f10344m = i6 % 128;
        if (i6 % 2 != 0) {
            return b9;
        }
        throw null;
    }

    public static void b() {
        f10341i = new int[]{1092970734, 429086525, -892528224, -2070359782, 1850697295, -1137393433, 2080614809, -265158972, 1719028808, -2048955645, -1018406561, -789729922, 398515424, -1946029954, 933738430, 1937358609, -750186199, 965351318};
    }
}
