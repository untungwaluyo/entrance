package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.v  reason: case insensitive filesystem */
final class C0507v {

    /* renamed from: i  reason: collision with root package name */
    public static int f13077i;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    int f13078a = 0;

    /* renamed from: b  reason: collision with root package name */
    List<List<Integer>> f13079b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    int f13080c = 0;

    /* renamed from: d  reason: collision with root package name */
    C0509w f13081d;

    /* renamed from: e  reason: collision with root package name */
    C0509w f13082e;

    /* renamed from: h  reason: collision with root package name */
    C0509w f13083h;

    /* renamed from: com.facetec.sdk.v$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13084a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.v$c[] r0 = com.facetec.sdk.C0507v.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13084a = r0
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.HASH_SET     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f13084a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.SIZE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f13084a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.SESSION_COUNT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f13084a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.INTRA_SESSION_LOOP_DETECTION_LEVEL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f13084a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.INTRA_FACETEC_SESSION_LOOP_DETECTION_LEVEL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f13084a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.v$c r1 = com.facetec.sdk.C0507v.c.INTER_FACETEC_SESSION_LOOP_DETECTION_LEVEL     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0507v.AnonymousClass5.<clinit>():void");
        }
    }

    /* renamed from: com.facetec.sdk.v$c */
    public enum c {
        HASH_SET(((String) r6[0]).intern()),
        SIZE("s"),
        SESSION_COUNT("sc"),
        INTRA_SESSION_LOOP_DETECTION_LEVEL("l1"),
        INTRA_FACETEC_SESSION_LOOP_DETECTION_LEVEL("l2"),
        INTER_FACETEC_SESSION_LOOP_DETECTION_LEVEL("l3");
        
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;

        /* renamed from: g  reason: collision with root package name */
        private static char[] f13091g;
        private static char j;

        /* renamed from: k  reason: collision with root package name */
        private static int f13093k;

        /* renamed from: l  reason: collision with root package name */
        private static int f13094l;

        /* renamed from: n  reason: collision with root package name */
        private static int f13095n;

        /* renamed from: o  reason: collision with root package name */
        private static int f13096o;

        /* renamed from: i  reason: collision with root package name */
        final String f13097i;

        /* JADX WARNING: Removed duplicated region for block: B:7:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$c(short r5, byte r6, byte r7) {
            /*
                byte[] r0 = $$a
                int r6 = r6 * 3
                int r1 = r6 + 1
                int r5 = r5 * 2
                int r5 = r5 + 65
                int r7 = r7 + 4
                byte[] r1 = new byte[r1]
                r2 = -1
                if (r0 != 0) goto L_0x0016
                r2 = r0
                r3 = -1
                r0 = r7
                r7 = r6
                goto L_0x002e
            L_0x0016:
                int r2 = r2 + 1
                byte r3 = (byte) r5
                int r7 = r7 + 1
                r1[r2] = r3
                if (r2 != r6) goto L_0x0026
                java.lang.String r5 = new java.lang.String
                r6 = 0
                r5.<init>(r1, r6)
                return r5
            L_0x0026:
                byte r3 = r0[r7]
                r4 = r7
                r7 = r5
                r5 = r3
                r3 = r2
                r2 = r0
                r0 = r4
            L_0x002e:
                int r5 = -r5
                int r5 = r5 + r7
                r7 = r0
                r0 = r2
                r2 = r3
                goto L_0x0016
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0507v.c.$$c(short, byte, byte):java.lang.String");
        }

        static {
            int i6 = f13096o + 25;
            f13095n = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }

        private c(String str) {
            this.f13097i = str;
        }

        public static void a() {
            f13091g = new char[]{63025, 50113, 50120, 63026};
            j = 63025;
        }

        public static void init$0() {
            $$a = new byte[]{102, -40, -93, -8};
            $$b = 119;
        }

        private static void m(String str, byte b9, int i6, Object[] objArr) {
            Object obj;
            int i9;
            int i10;
            char[] cArr;
            int i11;
            int i12 = i6;
            Class<Object> cls = Object.class;
            int i13 = 2;
            if (str != null) {
                obj = str.toCharArray();
            } else {
                obj = str;
            }
            char[] cArr2 = (char[]) obj;
            hc hcVar = new hc();
            char[] cArr3 = f13091g;
            if (cArr3 != null) {
                int i14 = $11 + 61;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    i11 = cArr3.length;
                    cArr = new char[i11];
                    i10 = 1;
                } else {
                    i11 = cArr3.length;
                    cArr = new char[i11];
                    i10 = 0;
                }
                while (i10 < i11) {
                    int i15 = $11 + 89;
                    $10 = i15 % 128;
                    if (i15 % i13 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr3[i10])};
                            Object c9 = jf.c(-1292548554);
                            if (c9 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = (byte) b10;
                                c9 = jf.c(23 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (ExpandableListView.getPackedPositionType(0) + 32492), 2042 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1651376664, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{Integer.TYPE});
                            }
                            cArr[i10] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i10])};
                        Object c10 = jf.c(-1292548554);
                        if (c10 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) b12;
                            c10 = jf.c((ViewConfiguration.getPressedStateDuration() >> 16) + 23, (char) (TextUtils.getOffsetAfter("", 0) + 32492), 2042 - View.MeasureSpec.makeMeasureSpec(0, 0), 1651376664, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{Integer.TYPE});
                        }
                        cArr[i10] = ((Character) ((Method) c10).invoke((Object) null, objArr3)).charValue();
                        i10++;
                    }
                    i13 = 2;
                }
                cArr3 = cArr;
            }
            Object[] objArr4 = {Integer.valueOf(j)};
            Object c11 = jf.c(-1292548554);
            float f9 = 0.0f;
            char c12 = '0';
            if (c11 == null) {
                byte b14 = (byte) 0;
                byte b15 = (byte) b14;
                c11 = jf.c(TextUtils.lastIndexOf("", '0', 0) + 24, (char) (32491 - TextUtils.indexOf("", '0', 0, 0)), 2043 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1651376664, false, $$c(b14, b15, (byte) (b15 - 1)), new Class[]{Integer.TYPE});
            }
            char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr4)).charValue();
            char[] cArr4 = new char[i12];
            if (i12 % 2 != 0) {
                $11 = ($10 + 51) % 128;
                i9 = i12 - 1;
                cArr4[i9] = (char) (cArr2[i9] - b9);
            } else {
                i9 = i12;
            }
            if (i9 > 1) {
                hcVar.f11792a = 0;
                while (true) {
                    int i16 = hcVar.f11792a;
                    if (i16 >= i9) {
                        break;
                    }
                    char c13 = cArr2[i16];
                    hcVar.f11796e = c13;
                    char c14 = cArr2[i16 + 1];
                    hcVar.f11795d = c14;
                    if (c13 == c14) {
                        cArr4[i16] = (char) (c13 - b9);
                        cArr4[i16 + 1] = (char) (c14 - b9);
                    } else {
                        Object[] objArr5 = new Object[13];
                        objArr5[12] = hcVar;
                        objArr5[11] = Integer.valueOf(charValue);
                        objArr5[10] = hcVar;
                        objArr5[9] = hcVar;
                        objArr5[8] = Integer.valueOf(charValue);
                        objArr5[7] = hcVar;
                        objArr5[6] = hcVar;
                        objArr5[5] = Integer.valueOf(charValue);
                        objArr5[4] = hcVar;
                        objArr5[3] = hcVar;
                        objArr5[2] = Integer.valueOf(charValue);
                        objArr5[1] = hcVar;
                        objArr5[0] = hcVar;
                        Object c15 = jf.c(-732887385);
                        if (c15 == null) {
                            int i17 = (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 23;
                            Class cls2 = Integer.TYPE;
                            c15 = jf.c(AndroidCharacter.getMirror(c12) - 24, (char) (6433 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), i17, 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                        }
                        int intValue = ((Integer) ((Method) c15).invoke((Object) null, objArr5)).intValue();
                        int i18 = hcVar.f11797h;
                        if (intValue == i18) {
                            Object[] objArr6 = new Object[11];
                            objArr6[10] = hcVar;
                            objArr6[9] = Integer.valueOf(charValue);
                            objArr6[8] = hcVar;
                            objArr6[7] = Integer.valueOf(charValue);
                            objArr6[6] = Integer.valueOf(charValue);
                            objArr6[5] = hcVar;
                            objArr6[4] = hcVar;
                            objArr6[3] = Integer.valueOf(charValue);
                            objArr6[2] = Integer.valueOf(charValue);
                            objArr6[1] = hcVar;
                            objArr6[0] = hcVar;
                            Object c16 = jf.c(-2060413198);
                            if (c16 == null) {
                                int i19 = (AudioTrack.getMaxVolume() > f9 ? 1 : (AudioTrack.getMaxVolume() == f9 ? 0 : -1)) + 22;
                                char c17 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 61572);
                                Class cls3 = Integer.TYPE;
                                c16 = jf.c(i19, c17, 3373 - (ViewConfiguration.getEdgeSlop() >> 16), 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                            }
                            int intValue2 = ((Integer) ((Method) c16).invoke((Object) null, objArr6)).intValue();
                            int i20 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                            int i21 = hcVar.f11792a;
                            cArr4[i21] = cArr3[intValue2];
                            cArr4[i21 + 1] = cArr3[i20];
                        } else {
                            int i22 = hcVar.f11793b;
                            int i23 = hcVar.f11794c;
                            if (i22 == i23) {
                                int i24 = ((hcVar.f11798i + charValue) - 1) % charValue;
                                hcVar.f11798i = i24;
                                int i25 = ((i18 + charValue) - 1) % charValue;
                                hcVar.f11797h = i25;
                                int i26 = (i22 * charValue) + i24;
                                int i27 = hcVar.f11792a;
                                cArr4[i27] = cArr3[i26];
                                cArr4[i27 + 1] = cArr3[(i23 * charValue) + i25];
                            } else {
                                int i28 = (i23 * charValue) + hcVar.f11798i;
                                int i29 = hcVar.f11792a;
                                cArr4[i29] = cArr3[(i22 * charValue) + i18];
                                cArr4[i29 + 1] = cArr3[i28];
                            }
                        }
                    }
                    hcVar.f11792a += 2;
                    f9 = 0.0f;
                    c12 = '0';
                }
            }
            for (int i30 = 0; i30 < i12; i30++) {
                cArr4[i30] = (char) (cArr4[i30] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }
    }

    public C0507v() {
        C0509w wVar = C0509w.NOT_RAN;
        this.f13081d = wVar;
        this.f13082e = wVar;
        this.f13083h = wVar;
    }

    public static C0507v b(String str) {
        C0507v vVar = new C0507v();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray(c.HASH_SET.f13097i);
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i6);
                ArrayList arrayList2 = new ArrayList();
                for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                    arrayList2.add(Integer.valueOf(jSONArray2.getInt(i9)));
                }
                arrayList.add(arrayList2);
            }
            for (c cVar : c.values()) {
                switch (AnonymousClass5.f13084a[cVar.ordinal()]) {
                    case 1:
                        vVar.f13079b = arrayList;
                        break;
                    case 2:
                        vVar.f13078a = jSONObject.getInt(cVar.f13097i);
                        break;
                    case 3:
                        vVar.f13080c = jSONObject.getInt(cVar.f13097i);
                        break;
                    case 4:
                        vVar.f13081d = C0509w.d(jSONObject.getInt(cVar.f13097i));
                        break;
                    case 5:
                        vVar.f13082e = C0509w.d(jSONObject.getInt(cVar.f13097i));
                        break;
                    case 6:
                        vVar.f13083h = C0509w.d(jSONObject.getInt(cVar.f13097i));
                        break;
                }
            }
        } catch (Exception unused) {
        }
        return vVar;
    }

    public static int c() {
        int i6 = j;
        int i9 = i6 % 8684525;
        j = i6 + 1;
        if (i9 != 0) {
            return f13077i;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f13077i = freeMemory;
        return freeMemory;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (c cVar : c.values()) {
                switch (AnonymousClass5.f13084a[cVar.ordinal()]) {
                    case 1:
                        jSONObject.put(cVar.f13097i, new JSONArray(this.f13079b));
                        break;
                    case 2:
                        jSONObject.put(cVar.f13097i, this.f13078a);
                        break;
                    case 3:
                        jSONObject.put(cVar.f13097i, this.f13080c);
                        break;
                    case 4:
                        jSONObject.put(cVar.f13097i, this.f13081d.f13104c);
                        break;
                    case 5:
                        jSONObject.put(cVar.f13097i, this.f13082e.f13104c);
                        break;
                    case 6:
                        jSONObject.put(cVar.f13097i, this.f13083h.f13104c);
                        break;
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
