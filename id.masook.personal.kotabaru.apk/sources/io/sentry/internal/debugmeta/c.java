package io.sentry.internal.debugmeta;

import H0.U;
import H0.o0;
import H0.u0;
import H0.x0;
import H0.y0;
import H0.z0;
import I0.C0055l;
import I0.G;
import I0.L;
import I8.l;
import J1.D;
import J1.k;
import J1.m;
import K1.h;
import K5.a;
import K5.f;
import N1.q;
import R0.b;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.SparseIntArray;
import android.view.View;
import androidx.lifecycle.C;
import com.bumptech.glide.load.data.d;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0540e2;
import f3.C0924a;
import f3.C0927d;
import f3.C0933j;
import f3.C0939p;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;
import id.masook.personal.kotabaru.R;
import io.sentry.ILogger;
import io.sentry.S1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.Attributes;
import p1.F;
import u.g;
import u.i;
import z.e;

public class c implements a, C0924a, C0927d, b, d, a, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18994a;

    /* renamed from: b  reason: collision with root package name */
    public Object f18995b;

    /* renamed from: c  reason: collision with root package name */
    public Object f18996c;

    public /* synthetic */ c(int i6, Object obj, Object obj2, boolean z9) {
        this.f18994a = i6;
        this.f18996c = obj;
        this.f18995b = obj2;
    }

    public static int D(String str) {
        if (str.endsWith("%")) {
            return Math.round((Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f) * 255.0f);
        }
        return Integer.parseInt(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c A[SYNTHETIC, Splitter:B:14:0x002c] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0033 A[SYNTHETIC, Splitter:B:18:0x0033] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.internal.debugmeta.c e(android.content.Context r4) {
        /*
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            java.io.File r4 = r4.getFilesDir()     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            r2.<init>(r4, r0)     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            java.lang.String r0 = "rw"
            r4.<init>(r2, r0)     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            java.nio.channels.FileChannel r4 = r4.getChannel()     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0027 }
            java.nio.channels.FileLock r0 = r4.lock()     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0024 }
            io.sentry.internal.debugmeta.c r2 = new io.sentry.internal.debugmeta.c     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0022 }
            r3 = 3
            r2.<init>((java.lang.Object) r4, (java.lang.Object) r0, (int) r3)     // Catch:{ IOException | Error | OverlappingFileLockException -> 0x0022 }
            return r2
        L_0x0022:
            goto L_0x002a
        L_0x0024:
            r0 = r1
            goto L_0x002a
        L_0x0027:
            r4 = r1
            r0 = r4
        L_0x002a:
            if (r0 == 0) goto L_0x0031
            r0.release()     // Catch:{ IOException -> 0x0030 }
            goto L_0x0031
        L_0x0030:
        L_0x0031:
            if (r4 == 0) goto L_0x0036
            r4.close()     // Catch:{ IOException -> 0x0036 }
        L_0x0036:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.c.e(android.content.Context):io.sentry.internal.debugmeta.c");
    }

    public static int q(int i6, int i9) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i6; i12++) {
            i10++;
            if (i10 == i9) {
                i11++;
                i10 = 0;
            } else if (i10 > i9) {
                i11++;
                i10 = 1;
            }
        }
        if (i10 + 1 > i9) {
            return i11 + 1;
        }
        return i11;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [I8.i, java.lang.Object] */
    public static c z(String... strArr) {
        String str;
        try {
            l[] lVarArr = new l[strArr.length];
            ? obj = new Object();
            for (int i6 = 0; i6 < strArr.length; i6++) {
                String str2 = strArr[i6];
                String[] strArr2 = A1.d.f13e;
                obj.H0(34);
                int length = str2.length();
                int i9 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = str2.charAt(i10);
                    if (charAt < 128) {
                        str = strArr2[charAt];
                        if (str == null) {
                        }
                    } else if (charAt == 8232) {
                        str = "\\u2028";
                    } else if (charAt == 8233) {
                        str = "\\u2029";
                    }
                    if (i9 < i10) {
                        obj.M0(str2, i9, i10);
                    }
                    obj.L0(str);
                    i9 = i10 + 1;
                }
                if (i9 < length) {
                    obj.M0(str2, i9, length);
                }
                obj.H0(34);
                obj.r0();
                lVarArr[i6] = obj.t0(obj.f2893b);
            }
            return new c((Object) (String[]) strArr.clone(), (Object) A1.t(lVarArr), 1);
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    public void A(int i6, int i9) {
        int[] iArr = (int[]) this.f18995b;
        if (iArr != null && i6 < iArr.length) {
            int i10 = i6 + i9;
            i(i10);
            int[] iArr2 = (int[]) this.f18995b;
            System.arraycopy(iArr2, i6, iArr2, i10, (iArr2.length - i6) - i9);
            Arrays.fill((int[]) this.f18995b, i6, i10, -1);
            ArrayList arrayList = (ArrayList) this.f18996c;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    u0 u0Var = (u0) ((ArrayList) this.f18996c).get(size);
                    int i11 = u0Var.f1794a;
                    if (i11 >= i6) {
                        u0Var.f1794a = i11 + i9;
                    }
                }
            }
        }
    }

    public void B(int i6, int i9) {
        int[] iArr = (int[]) this.f18995b;
        if (iArr != null && i6 < iArr.length) {
            int i10 = i6 + i9;
            i(i10);
            int[] iArr2 = (int[]) this.f18995b;
            System.arraycopy(iArr2, i10, iArr2, i6, (iArr2.length - i6) - i9);
            int[] iArr3 = (int[]) this.f18995b;
            Arrays.fill(iArr3, iArr3.length - i9, iArr3.length, -1);
            ArrayList arrayList = (ArrayList) this.f18996c;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    u0 u0Var = (u0) ((ArrayList) this.f18996c).get(size);
                    int i11 = u0Var.f1794a;
                    if (i11 >= i6) {
                        if (i11 < i10) {
                            ((ArrayList) this.f18996c).remove(size);
                        } else {
                            u0Var.f1794a = i11 - i9;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x021c, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
        r5 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a3, code lost:
        if (r5 == 0) goto L_0x0222;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a5, code lost:
        if (r5 == 1) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a7, code lost:
        if (r5 == 2) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a9, code lost:
        if (r5 == 3) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ad, code lost:
        r0.f886c.put(java.lang.Integer.valueOf(r7.f786a), r7);
        r7 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void C(android.content.Context r12, android.content.res.XmlResourceParser r13) {
        /*
            r11 = this;
            E.o r0 = new E.o
            r0.<init>()
            int r1 = r13.getAttributeCount()
            r2 = 0
            r3 = 0
        L_0x000b:
            if (r3 >= r1) goto L_0x022e
            java.lang.String r4 = r13.getAttributeName(r3)
            java.lang.String r5 = r13.getAttributeValue(r3)
            if (r4 == 0) goto L_0x022a
            if (r5 != 0) goto L_0x001b
            goto L_0x022a
        L_0x001b:
            java.lang.String r6 = "id"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x022a
            java.lang.String r1 = "/"
            boolean r1 = r5.contains(r1)
            r3 = 1
            r4 = -1
            if (r1 == 0) goto L_0x0045
            r1 = 47
            int r1 = r5.indexOf(r1)
            int r1 = r1 + r3
            java.lang.String r1 = r5.substring(r1)
            android.content.res.Resources r7 = r12.getResources()
            java.lang.String r8 = r12.getPackageName()
            int r1 = r7.getIdentifier(r1, r6, r8)
            goto L_0x0046
        L_0x0045:
            r1 = -1
        L_0x0046:
            if (r1 != r4) goto L_0x0056
            int r6 = r5.length()
            if (r6 <= r3) goto L_0x0056
            java.lang.String r1 = r5.substring(r3)
            int r1 = java.lang.Integer.parseInt(r1)
        L_0x0056:
            int r5 = r13.getEventType()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r6 = 0
            r7 = r6
        L_0x005c:
            if (r5 == r3) goto L_0x0222
            if (r5 == 0) goto L_0x0219
            r8 = 3
            r9 = 2
            if (r5 == r9) goto L_0x00bb
            if (r5 == r8) goto L_0x0068
            goto L_0x021c
        L_0x0068:
            java.lang.String r5 = r13.getName()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.util.Locale r10 = java.util.Locale.ROOT     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r5 = r5.toLowerCase(r10)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r10 = r5.hashCode()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            switch(r10) {
                case -2075718416: goto L_0x0098;
                case -190376483: goto L_0x008e;
                case 426575017: goto L_0x0084;
                case 2146106725: goto L_0x007a;
                default: goto L_0x0079;
            }     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x0079:
            goto L_0x00a2
        L_0x007a:
            java.lang.String r10 = "constraintset"
            boolean r5 = r5.equals(r10)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x00a2
            r5 = 0
            goto L_0x00a3
        L_0x0084:
            java.lang.String r10 = "constraintoverride"
            boolean r5 = r5.equals(r10)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x00a2
            r5 = 2
            goto L_0x00a3
        L_0x008e:
            java.lang.String r10 = "constraint"
            boolean r5 = r5.equals(r10)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x00a2
            r5 = 1
            goto L_0x00a3
        L_0x0098:
            java.lang.String r10 = "guideline"
            boolean r5 = r5.equals(r10)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x00a2
            r5 = 3
            goto L_0x00a3
        L_0x00a2:
            r5 = -1
        L_0x00a3:
            if (r5 == 0) goto L_0x0222
            if (r5 == r3) goto L_0x00ad
            if (r5 == r9) goto L_0x00ad
            if (r5 == r8) goto L_0x00ad
            goto L_0x021c
        L_0x00ad:
            java.util.HashMap r5 = r0.f886c     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r8 = r7.f786a     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.put(r8, r7)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r7 = r6
            goto L_0x021c
        L_0x00bb:
            java.lang.String r5 = r13.getName()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r10 = r5.hashCode()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            switch(r10) {
                case -2025855158: goto L_0x0123;
                case -1984451626: goto L_0x0119;
                case -1962203927: goto L_0x010f;
                case -1269513683: goto L_0x0105;
                case -1238332596: goto L_0x00fb;
                case -71750448: goto L_0x00f1;
                case 366511058: goto L_0x00e6;
                case 1331510167: goto L_0x00dd;
                case 1791837707: goto L_0x00d2;
                case 1803088381: goto L_0x00c8;
                default: goto L_0x00c6;
            }     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x00c6:
            goto L_0x012d
        L_0x00c8:
            java.lang.String r8 = "Constraint"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 0
            goto L_0x012e
        L_0x00d2:
            java.lang.String r8 = "CustomAttribute"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 8
            goto L_0x012e
        L_0x00dd:
            java.lang.String r9 = "Barrier"
            boolean r5 = r5.equals(r9)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            goto L_0x012e
        L_0x00e6:
            java.lang.String r8 = "CustomMethod"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 9
            goto L_0x012e
        L_0x00f1:
            java.lang.String r8 = "Guideline"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 2
            goto L_0x012e
        L_0x00fb:
            java.lang.String r8 = "Transform"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 5
            goto L_0x012e
        L_0x0105:
            java.lang.String r8 = "PropertySet"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 4
            goto L_0x012e
        L_0x010f:
            java.lang.String r8 = "ConstraintOverride"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 1
            goto L_0x012e
        L_0x0119:
            java.lang.String r8 = "Motion"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 7
            goto L_0x012e
        L_0x0123:
            java.lang.String r8 = "Layout"
            boolean r5 = r5.equals(r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            if (r5 == 0) goto L_0x012d
            r8 = 6
            goto L_0x012e
        L_0x012d:
            r8 = -1
        L_0x012e:
            java.lang.String r5 = "XML parser error must be within a Constraint "
            switch(r8) {
                case 0: goto L_0x0210;
                case 1: goto L_0x0207;
                case 2: goto L_0x01fa;
                case 3: goto L_0x01ed;
                case 4: goto L_0x01c8;
                case 5: goto L_0x01a3;
                case 6: goto L_0x017d;
                case 7: goto L_0x0157;
                case 8: goto L_0x0135;
                case 9: goto L_0x0135;
                default: goto L_0x0133;
            }
        L_0x0133:
            goto L_0x021c
        L_0x0135:
            if (r7 == 0) goto L_0x013e
            java.util.HashMap r5 = r7.f791f     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.b.a(r12, r13, r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x013e:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r13 = r13.getLineNumber()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r12.<init>(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            throw r12     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x0157:
            if (r7 == 0) goto L_0x0164
            E.l r5 = r7.f788c     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.a(r12, r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x0164:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r13 = r13.getLineNumber()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r12.<init>(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            throw r12     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x017d:
            if (r7 == 0) goto L_0x018a
            E.k r5 = r7.f789d     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.a(r12, r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x018a:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r13 = r13.getLineNumber()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r12.<init>(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            throw r12     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x01a3:
            if (r7 == 0) goto L_0x01af
            E.n r5 = r7.f790e     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.a(r12, r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x01af:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r13 = r13.getLineNumber()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r12.<init>(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            throw r12     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x01c8:
            if (r7 == 0) goto L_0x01d4
            E.m r5 = r7.f787b     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.a(r12, r8)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x01d4:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r5)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            int r13 = r13.getLineNumber()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r2.append(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            java.lang.String r13 = r2.toString()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r12.<init>(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            throw r12     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x01ed:
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.j r7 = E.o.d(r12, r5, r2)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.k r5 = r7.f789d     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.f831h0 = r3     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x01fa:
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.j r7 = E.o.d(r12, r5, r2)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.k r5 = r7.f789d     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            r5.f818a = r3     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x0207:
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.j r7 = E.o.d(r12, r5, r3)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x0210:
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            E.j r7 = E.o.d(r12, r5, r2)     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x021c
        L_0x0219:
            r13.getName()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
        L_0x021c:
            int r5 = r13.next()     // Catch:{ IOException | XmlPullParserException -> 0x0222 }
            goto L_0x005c
        L_0x0222:
            java.lang.Object r12 = r11.f18996c
            android.util.SparseArray r12 = (android.util.SparseArray) r12
            r12.put(r1, r0)
            goto L_0x022e
        L_0x022a:
            int r3 = r3 + 1
            goto L_0x000b
        L_0x022e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.c.C(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public U E(o0 o0Var, int i6) {
        z0 z0Var;
        U u9;
        i iVar = (i) this.f18995b;
        int d9 = iVar.d(o0Var);
        if (d9 >= 0 && (z0Var = (z0) iVar.j(d9)) != null) {
            int i9 = z0Var.f1866a;
            if ((i9 & i6) != 0) {
                int i10 = i9 & (~i6);
                z0Var.f1866a = i10;
                if (i6 == 4) {
                    u9 = z0Var.f1867b;
                } else if (i6 == 8) {
                    u9 = z0Var.f1868c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i10 & 12) == 0) {
                    iVar.h(d9);
                    z0Var.f1866a = 0;
                    z0Var.f1867b = null;
                    z0Var.f1868c = null;
                    z0.f1865d.c(z0Var);
                }
                return u9;
            }
        }
        return null;
    }

    public void F(h hVar, Object obj) {
        HashMap hashMap = (HashMap) this.f18996c;
        K1.c cVar = (K1.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new K1.c(hVar);
            cVar.f3381d = cVar;
            K1.c cVar2 = (K1.c) this.f18995b;
            cVar.f3381d = cVar2.f3381d;
            cVar.f3380c = cVar2;
            cVar2.f3381d = cVar;
            cVar.f3381d.f3380c = cVar;
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        if (cVar.f3379b == null) {
            cVar.f3379b = new ArrayList();
        }
        cVar.f3379b.add(obj);
    }

    public D4.b G() {
        JSONObject jSONObject;
        String str;
        FileInputStream fileInputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            fileInputStream = new FileInputStream(n());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        String optString = jSONObject.optString("Fid", (String) null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", (String) null);
        String optString3 = jSONObject.optString("RefreshToken", (String) null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0);
        String optString4 = jSONObject.optString("FisError", (String) null);
        int i6 = e.e(5)[optInt];
        if (i6 != 0) {
            if (i6 == 0) {
                str = " registrationStatus";
            } else {
                str = "";
            }
            if (str.isEmpty()) {
                return new D4.b(optString, i6, optString2, optString3, optLong2, optLong, optString4);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        throw new NullPointerException("Null registrationStatus");
        throw th;
    }

    public void H() {
        try {
            ((FileLock) this.f18996c).release();
            ((FileChannel) this.f18995b).close();
        } catch (IOException unused) {
        }
    }

    public void I(o0 o0Var) {
        z0 z0Var = (z0) ((i) this.f18995b).get(o0Var);
        if (z0Var != null) {
            z0Var.f1866a &= -2;
        }
    }

    public Object J() {
        int i6;
        K1.c cVar = (K1.c) this.f18995b;
        K1.c cVar2 = cVar.f3381d;
        while (true) {
            Object obj = null;
            if (cVar2.equals(cVar)) {
                return null;
            }
            ArrayList arrayList = cVar2.f3379b;
            if (arrayList != null) {
                i6 = arrayList.size();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                obj = cVar2.f3379b.remove(i6 - 1);
            }
            if (obj != null) {
                return obj;
            }
            K1.c cVar3 = cVar2.f3381d;
            cVar3.f3380c = cVar2.f3380c;
            cVar2.f3380c.f3381d = cVar3;
            h hVar = cVar2.f3378a;
            ((HashMap) this.f18996c).remove(hVar);
            hVar.a();
            cVar2 = cVar2.f3381d;
        }
    }

    public void K(o0 o0Var) {
        g gVar = (g) this.f18996c;
        int i6 = gVar.i() - 1;
        while (true) {
            if (i6 < 0) {
                break;
            } else if (o0Var == gVar.j(i6)) {
                Object[] objArr = gVar.f23402c;
                Object obj = objArr[i6];
                Object obj2 = u.h.f23404a;
                if (obj != obj2) {
                    objArr[i6] = obj2;
                    gVar.f23400a = true;
                }
            } else {
                i6--;
            }
        }
        z0 z0Var = (z0) ((i) this.f18995b).remove(o0Var);
        if (z0Var != null) {
            z0Var.f1866a = 0;
            z0Var.f1867b = null;
            z0Var.f1868c = null;
            z0.f1865d.c(z0Var);
        }
    }

    public void L() {
        synchronized (this) {
            ((AtomicInteger) this.f18995b).decrementAndGet();
            if (((AtomicInteger) this.f18995b).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M(boolean r5, com.google.android.gms.common.api.Status r6) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f18995b
            java.util.Map r0 = (java.util.Map) r0
            monitor-enter(r0)
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x0084 }
            java.lang.Object r2 = r4.f18995b     // Catch:{ all -> 0x0084 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ all -> 0x0084 }
            r1.<init>(r2)     // Catch:{ all -> 0x0084 }
            monitor-exit(r0)     // Catch:{ all -> 0x0084 }
            java.lang.Object r0 = r4.f18996c
            r2 = r0
            java.util.Map r2 = (java.util.Map) r2
            monitor-enter(r2)
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0081 }
            java.lang.Object r3 = r4.f18996c     // Catch:{ all -> 0x0081 }
            java.util.Map r3 = (java.util.Map) r3     // Catch:{ all -> 0x0081 }
            r0.<init>(r3)     // Catch:{ all -> 0x0081 }
            monitor-exit(r2)     // Catch:{ all -> 0x0081 }
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0027:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r5 != 0) goto L_0x0042
            java.lang.Object r3 = r2.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0042
            goto L_0x0027
        L_0x0042:
            java.lang.Object r5 = r2.getKey()
            r5.getClass()
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        L_0x004f:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0057:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0080
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r5 != 0) goto L_0x0071
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0057
        L_0x0071:
            java.lang.Object r1 = r1.getKey()
            f3.j r1 = (f3.C0933j) r1
            G2.d r2 = new G2.d
            r2.<init>(r6)
            r1.b(r2)
            goto L_0x0057
        L_0x0080:
            return
        L_0x0081:
            r5 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0081 }
            throw r5
        L_0x0084:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0084 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.c.M(boolean, com.google.android.gms.common.api.Status):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0093, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0094, code lost:
        r2.f18996c = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0096, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00b3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00b4, code lost:
        r2.f18996c = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00b6, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00b8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00b9, code lost:
        if (r4 != false) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00bc, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00d6, code lost:
        throw new java.lang.IllegalStateException("Unable to open database '" + r9 + "'. Was a proper path / name used in Room's database builder?", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00d7, code lost:
        r1.unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00da, code lost:
        throw r9;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:36:0x0086, B:39:0x008d, B:56:0x00ad] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public R0.a a(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.k.f(r9, r0)
            java.lang.Object r0 = r8.f18996c
            I0.G r0 = (I0.G) r0
            r0.getClass()
            java.lang.String r1 = ":memory:"
            boolean r2 = r9.equals(r1)
            if (r2 != 0) goto L_0x0023
            I0.a r2 = r0.f2168c
            android.content.Context r2 = r2.f2259a
            java.io.File r9 = r2.getDatabasePath(r9)
            java.lang.String r9 = r9.getAbsolutePath()
            kotlin.jvm.internal.k.c(r9)
        L_0x0023:
            J0.a r2 = new J0.a
            boolean r3 = r0.f2166a
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0037
            boolean r3 = r0.f2167b
            if (r3 != 0) goto L_0x0037
            boolean r1 = r9.equals(r1)
            if (r1 != 0) goto L_0x0037
            r1 = 1
            goto L_0x0038
        L_0x0037:
            r1 = 0
        L_0x0038:
            r2.<init>(r9, r1)
            java.util.concurrent.locks.ReentrantLock r1 = r2.f2937a
            r1.lock()
            io.sentry.internal.debugmeta.c r2 = r2.f2938b
            if (r2 == 0) goto L_0x004c
            r2.y()     // Catch:{ all -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r0 = move-exception
            r4 = 0
            goto L_0x00b9
        L_0x004c:
            r3 = 0
            boolean r6 = r0.f2167b     // Catch:{ all -> 0x00a3 }
            if (r6 != 0) goto L_0x009b
            java.lang.Object r6 = r8.f18995b     // Catch:{ all -> 0x00a3 }
            R0.b r6 = (R0.b) r6     // Catch:{ all -> 0x00a3 }
            R0.a r6 = r6.a(r9)     // Catch:{ all -> 0x00a3 }
            boolean r7 = r0.f2166a     // Catch:{ all -> 0x00a3 }
            if (r7 != 0) goto L_0x0069
            r0.f2167b = r4     // Catch:{ all -> 0x0065 }
            I0.G.a(r0, r6)     // Catch:{ all -> 0x0065 }
            r0.f2167b = r5     // Catch:{ all -> 0x00a3 }
            goto L_0x0084
        L_0x0065:
            r6 = move-exception
            r0.f2167b = r5     // Catch:{ all -> 0x00a3 }
            throw r6     // Catch:{ all -> 0x00a3 }
        L_0x0069:
            I0.a r5 = r0.f2168c     // Catch:{ all -> 0x00a3 }
            I0.J r5 = r5.f2265g     // Catch:{ all -> 0x00a3 }
            I0.J r7 = I0.J.f2196c     // Catch:{ all -> 0x00a3 }
            if (r5 != r7) goto L_0x0077
            java.lang.String r5 = "PRAGMA synchronous = NORMAL"
            com.google.android.gms.internal.measurement.A1.h(r6, r5)     // Catch:{ all -> 0x00a3 }
            goto L_0x007c
        L_0x0077:
            java.lang.String r5 = "PRAGMA synchronous = FULL"
            com.google.android.gms.internal.measurement.A1.h(r6, r5)     // Catch:{ all -> 0x00a3 }
        L_0x007c:
            I0.G.b(r6)     // Catch:{ all -> 0x00a3 }
            H0.J r0 = r0.f2169d     // Catch:{ all -> 0x00a3 }
            r0.t(r6)     // Catch:{ all -> 0x00a3 }
        L_0x0084:
            if (r2 == 0) goto L_0x0097
            java.lang.Object r0 = r2.f18996c     // Catch:{ all -> 0x00b8 }
            java.nio.channels.FileChannel r0 = (java.nio.channels.FileChannel) r0     // Catch:{ all -> 0x00b8 }
            if (r0 != 0) goto L_0x008d
            goto L_0x0097
        L_0x008d:
            r0.close()     // Catch:{ all -> 0x0093 }
            r2.f18996c = r3     // Catch:{ all -> 0x00b8 }
            goto L_0x0097
        L_0x0093:
            r0 = move-exception
            r2.f18996c = r3     // Catch:{ all -> 0x00b8 }
            throw r0     // Catch:{ all -> 0x00b8 }
        L_0x0097:
            r1.unlock()
            return r6
        L_0x009b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?"
            r0.<init>(r5)     // Catch:{ all -> 0x00a3 }
            throw r0     // Catch:{ all -> 0x00a3 }
        L_0x00a3:
            r0 = move-exception
            if (r2 == 0) goto L_0x00b7
            java.lang.Object r5 = r2.f18996c     // Catch:{ all -> 0x00b8 }
            java.nio.channels.FileChannel r5 = (java.nio.channels.FileChannel) r5     // Catch:{ all -> 0x00b8 }
            if (r5 != 0) goto L_0x00ad
            goto L_0x00b7
        L_0x00ad:
            r5.close()     // Catch:{ all -> 0x00b3 }
            r2.f18996c = r3     // Catch:{ all -> 0x00b8 }
            goto L_0x00b7
        L_0x00b3:
            r0 = move-exception
            r2.f18996c = r3     // Catch:{ all -> 0x00b8 }
            throw r0     // Catch:{ all -> 0x00b8 }
        L_0x00b7:
            throw r0     // Catch:{ all -> 0x00b8 }
        L_0x00b8:
            r0 = move-exception
        L_0x00b9:
            if (r4 == 0) goto L_0x00be
            throw r0     // Catch:{ all -> 0x00bc }
        L_0x00bc:
            r9 = move-exception
            goto L_0x00d7
        L_0x00be:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00bc }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bc }
            java.lang.String r4 = "Unable to open database '"
            r3.<init>(r4)     // Catch:{ all -> 0x00bc }
            r3.append(r9)     // Catch:{ all -> 0x00bc }
            java.lang.String r9 = "'. Was a proper path / name used in Room's database builder?"
            r3.append(r9)     // Catch:{ all -> 0x00bc }
            java.lang.String r9 = r3.toString()     // Catch:{ all -> 0x00bc }
            r2.<init>(r9, r0)     // Catch:{ all -> 0x00bc }
            throw r2     // Catch:{ all -> 0x00bc }
        L_0x00d7:
            r1.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.c.a(java.lang.String):R0.a");
    }

    public Object addDaftarCuti(List list, L7.d dVar) {
        list.getClass();
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new K5.d(this, list, 1), false, true);
    }

    public List b() {
        InputStream openStream;
        ILogger iLogger = (ILogger) this.f18995b;
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = ((ClassLoader) this.f18996c).getResources("sentry-debug-meta.properties");
            while (resources.hasMoreElements()) {
                URL nextElement = resources.nextElement();
                try {
                    openStream = nextElement.openStream();
                    Properties properties = new Properties();
                    properties.load(openStream);
                    arrayList.add(properties);
                    iLogger.h(S1.INFO, "Debug Meta Data Properties loaded from %s", nextElement);
                    if (openStream != null) {
                        openStream.close();
                    }
                } catch (RuntimeException e9) {
                    iLogger.m(S1.ERROR, e9, "%s file is malformed.", nextElement);
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        } catch (IOException e10) {
            iLogger.m(S1.ERROR, e10, "Failed to load %s", "sentry-debug-meta.properties");
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        iLogger.h(S1.INFO, "No %s file was found.", "sentry-debug-meta.properties");
        return null;
        throw th;
    }

    public void c(Exception exc) {
        q qVar = (q) this.f18995b;
        q qVar2 = ((D) this.f18996c).f2963f;
        if (qVar2 != null && qVar2 == qVar) {
            D d9 = (D) this.f18996c;
            k kVar = d9.f2959b;
            J1.f fVar = d9.f2964g;
            com.bumptech.glide.load.data.e eVar = ((q) this.f18995b).f4238c;
            kVar.c(fVar, exc, eVar, eVar.f());
        }
    }

    public void d(Object obj) {
        q qVar = (q) this.f18995b;
        q qVar2 = ((D) this.f18996c).f2963f;
        if (qVar2 != null && qVar2 == qVar) {
            D d9 = (D) this.f18996c;
            q qVar3 = (q) this.f18995b;
            m mVar = d9.f2958a.f2996p;
            if (obj == null || !mVar.a(qVar3.f4238c.f())) {
                k kVar = d9.f2959b;
                H1.e eVar = qVar3.f4236a;
                com.bumptech.glide.load.data.e eVar2 = qVar3.f4238c;
                kVar.a(eVar, obj, eVar2, eVar2.f(), d9.f2964g);
                return;
            }
            d9.f2962e = obj;
            d9.f2959b.n(2);
        }
    }

    public Object deleteAllDaftarCuti(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new H6.k(19), false, true);
    }

    public Object deleteRowAktivitasManual(long j, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new K5.b(0, j), false, true);
    }

    public void f(o0 o0Var, U u9) {
        i iVar = (i) this.f18995b;
        z0 z0Var = (z0) iVar.get(o0Var);
        if (z0Var == null) {
            z0Var = z0.a();
            iVar.put(o0Var, z0Var);
        }
        z0Var.f1868c = u9;
        z0Var.f1866a |= 8;
    }

    public boolean g() {
        synchronized (this) {
            if (((AtomicBoolean) this.f18996c).get()) {
                return false;
            }
            ((AtomicInteger) this.f18995b).incrementAndGet();
            return true;
        }
    }

    public Object getAllAktivitasManual(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new H6.k(15), true, false);
    }

    public List getAllAktivitasManualTidakSus() {
        return (List) C0540e2.x((MasookDB_Impl) this.f18995b, true, false, new H6.k(14));
    }

    public Object getAllAktivitasOfPresensi(int i6, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new K5.c(i6, 0), true, false);
    }

    public C getAllDaftarCuti() {
        return ((MasookDB_Impl) this.f18995b).j().b(new String[]{"daftar_cuti"}, new H6.k(16));
    }

    public C getDaftarCutiMenunggu() {
        return ((MasookDB_Impl) this.f18995b).j().b(new String[]{"daftar_cuti"}, new H6.k(18));
    }

    public C getDaftarCutiSetujui() {
        return ((MasookDB_Impl) this.f18995b).j().b(new String[]{"daftar_cuti"}, new H6.k(17));
    }

    public C getDaftarCutiTolak() {
        return ((MasookDB_Impl) this.f18995b).j().b(new String[]{"daftar_cuti"}, new H6.k(20));
    }

    public void h() {
        int[] iArr = (int[]) this.f18995b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f18996c = null;
    }

    public void i(int i6) {
        int[] iArr = (int[]) this.f18995b;
        if (iArr == null) {
            int[] iArr2 = new int[(Math.max(i6, 10) + 1)];
            this.f18995b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i6 >= iArr.length) {
            int length = iArr.length;
            while (length <= i6) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f18995b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f18995b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public Object insert(L5.a aVar, L7.d dVar) {
        aVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f18995b, dVar, new K5.d(this, aVar, 0), false, true);
    }

    public View j(int i6, int i9, int i10, int i11) {
        int i12;
        y0 y0Var = (y0) this.f18995b;
        int p5 = y0Var.p();
        int g5 = y0Var.g();
        if (i9 > i6) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        View view = null;
        while (i6 != i9) {
            View o5 = y0Var.o(i6);
            int j = y0Var.j(o5);
            int s3 = y0Var.s(o5);
            x0 x0Var = (x0) this.f18996c;
            x0Var.f1853b = p5;
            x0Var.f1854c = g5;
            x0Var.f1855d = j;
            x0Var.f1856e = s3;
            if (i10 != 0) {
                x0Var.f1852a = i10;
                if (x0Var.a()) {
                    return o5;
                }
            }
            if (i11 != 0) {
                x0Var.f1852a = i11;
                if (x0Var.a()) {
                    view = o5;
                }
            }
            i6 += i12;
        }
        return view;
    }

    public Object k(h hVar) {
        int i6;
        HashMap hashMap = (HashMap) this.f18996c;
        K1.c cVar = (K1.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new K1.c(hVar);
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        K1.c cVar2 = cVar.f3381d;
        cVar2.f3380c = cVar.f3380c;
        cVar.f3380c.f3381d = cVar2;
        K1.c cVar3 = (K1.c) this.f18995b;
        cVar.f3381d = cVar3;
        K1.c cVar4 = cVar3.f3380c;
        cVar.f3380c = cVar4;
        cVar4.f3381d = cVar;
        cVar.f3381d.f3380c = cVar;
        ArrayList arrayList = cVar.f3379b;
        if (arrayList != null) {
            i6 = arrayList.size();
        } else {
            i6 = 0;
        }
        if (i6 > 0) {
            return cVar.f3379b.remove(i6 - 1);
        }
        return null;
    }

    public String l(String str) {
        String str2;
        G5.d dVar = (G5.d) this.f18995b;
        if (dVar != null) {
            str2 = (String) dVar.f1452a.get(str);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return G5.a.c(str, (Attributes) this.f18996c);
        }
        return str2;
    }

    public Integer m(String str) {
        String l5 = l(str);
        if (l5 == null) {
            return null;
        }
        if (l5.startsWith("#")) {
            try {
                int parseInt = Integer.parseInt(l5.substring(1), 16);
                if (l5.length() == 4) {
                    int i6 = parseInt & 3840;
                    int i9 = (i6 << 12) | (i6 << 8);
                    int i10 = parseInt & 240;
                    int i11 = parseInt & 15;
                    parseInt = i11 | i9 | (i10 << 4) | (i10 << 8) | (i11 << 4);
                }
                return Integer.valueOf(parseInt);
            } catch (NumberFormatException unused) {
                return null;
            }
        } else if (!l5.startsWith("rgb(") || !l5.endsWith(")")) {
            return (Integer) G5.i.f1497a.get(l5.toLowerCase(Locale.US));
        } else {
            String[] split = l5.substring(4, l5.length() - 1).split(",");
            try {
                int D9 = D(split[0]);
                int D10 = D(split[1]);
                return Integer.valueOf((D(split[2]) & 255) | ((D9 & 255) << 16) | ((D10 & 255) << 8));
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused2) {
                return null;
            }
        }
    }

    public File n() {
        if (((File) this.f18995b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f18995b) == null) {
                        V3.g gVar = (V3.g) this.f18996c;
                        gVar.a();
                        File filesDir = gVar.f5977a.getFilesDir();
                        this.f18995b = new File(filesDir, "PersistedInstallation." + ((V3.g) this.f18996c).d() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.f18995b;
    }

    public Float o(String str) {
        String l5 = l(str);
        if (l5 == null) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat(l5));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public Object p(C0939p pVar) {
        Bundle bundle;
        E2.b bVar = (E2.b) this.f18995b;
        bVar.getClass();
        if (pVar.j() && (bundle = (Bundle) pVar.h()) != null && bundle.containsKey("google.messenger")) {
            return bVar.a((Bundle) this.f18996c).k(E2.i.f957c, E2.d.f950d);
        }
        return pVar;
    }

    public String r(String str) {
        Resources resources = (Resources) this.f18995b;
        int identifier = resources.getIdentifier(str, "string", (String) this.f18996c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public Object s(C1.b bVar) {
        return (F) this.f18996c;
    }

    public Object t(float f9, float f10, Object obj, Object obj2, float f11, float f12, float f13) {
        C1.b bVar = (C1.b) this.f18995b;
        bVar.f529a = f9;
        bVar.f530b = f10;
        bVar.f534f = obj;
        bVar.f535g = obj2;
        bVar.f531c = f11;
        bVar.f532d = f12;
        bVar.f533e = f13;
        return s(bVar);
    }

    public String toString() {
        int i6;
        switch (this.f18994a) {
            case 27:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                K1.c cVar = (K1.c) this.f18995b;
                K1.c cVar2 = cVar.f3380c;
                boolean z9 = false;
                while (!cVar2.equals(cVar)) {
                    sb.append('{');
                    sb.append(cVar2.f3378a);
                    sb.append(':');
                    ArrayList arrayList = cVar2.f3379b;
                    if (arrayList != null) {
                        i6 = arrayList.size();
                    } else {
                        i6 = 0;
                    }
                    sb.append(i6);
                    sb.append("}, ");
                    cVar2 = cVar2.f3380c;
                    z9 = true;
                }
                if (z9) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(C0939p pVar) {
        ((Map) ((c) this.f18996c).f18996c).remove((C0933j) this.f18995b);
    }

    public void v(D4.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.f631a);
            jSONObject.put("Status", e.d(bVar.f632b));
            jSONObject.put("AuthToken", bVar.f633c);
            jSONObject.put("RefreshToken", bVar.f634d);
            jSONObject.put("TokenCreationEpochInSecs", bVar.f636f);
            jSONObject.put("ExpiresInSecs", bVar.f635e);
            jSONObject.put("FisError", bVar.f637g);
            V3.g gVar = (V3.g) this.f18996c;
            gVar.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", gVar.f5977a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(Utf8Charset.NAME));
            fileOutputStream.close();
            if (!createTempFile.renameTo(n())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void w() {
        ((SparseIntArray) this.f18995b).clear();
    }

    public boolean x(View view) {
        y0 y0Var = (y0) this.f18995b;
        int p5 = y0Var.p();
        int g5 = y0Var.g();
        int j = y0Var.j(view);
        int s3 = y0Var.s(view);
        x0 x0Var = (x0) this.f18996c;
        x0Var.f1853b = p5;
        x0Var.f1854c = g5;
        x0Var.f1855d = j;
        x0Var.f1856e = s3;
        x0Var.f1852a = 24579;
        return x0Var.a();
    }

    public void y() {
        String str = (String) this.f18995b;
        if (((FileChannel) this.f18996c) == null) {
            try {
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                this.f18996c = channel;
                if (channel != null) {
                    channel.lock();
                }
            } catch (Throwable th) {
                FileChannel fileChannel = (FileChannel) this.f18996c;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                this.f18996c = null;
                throw new IllegalStateException(A1.c.k("Unable to lock file: '", str, "'."), th);
            }
        }
    }

    public /* synthetic */ c(int i6, boolean z9) {
        this.f18994a = i6;
    }

    public c(E2.q qVar, H2.i iVar, int i6) {
        this.f18994a = 18;
        this.f18996c = qVar;
        this.f18995b = iVar;
    }

    public /* synthetic */ c(Object obj, Object obj2, int i6) {
        this.f18994a = i6;
        this.f18995b = obj;
        this.f18996c = obj2;
    }

    public c(Context context) {
        this.f18994a = 22;
        I2.D.g(context);
        Resources resources = context.getResources();
        this.f18995b = resources;
        this.f18996c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public c(IBinder iBinder) {
        this.f18994a = 6;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f18995b = new Messenger(iBinder);
            this.f18996c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f18996c = new E2.h(iBinder);
            this.f18995b = null;
        } else {
            "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
            throw new RemoteException();
        }
    }

    public c(String str, O3.b bVar, io.sentry.hints.i iVar) {
        this.f18994a = 8;
        this.f18996c = str;
        this.f18995b = bVar;
    }

    public c(ILogger iLogger) {
        this.f18994a = 0;
        ClassLoader classLoader = c.class.getClassLoader();
        this.f18995b = iLogger;
        this.f18996c = android.support.v4.media.session.i.h(classLoader);
    }

    public c(L l5) {
        this.f18994a = 21;
        this.f18995b = l5;
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        kotlin.jvm.internal.k.e(newSetFromMap, "newSetFromMap(...)");
        this.f18996c = newSetFromMap;
    }

    public c(MasookDB_Impl masookDB_Impl, int i6) {
        this.f18994a = i6;
        switch (i6) {
            case 29:
                this.f18995b = masookDB_Impl;
                this.f18996c = new K5.e(1);
                return;
            default:
                this.f18995b = masookDB_Impl;
                this.f18996c = new K5.e(0);
                return;
        }
    }

    public c(String str) {
        this.f18994a = 25;
        this.f18995b = str.concat(".lck");
    }

    public c(int i6) {
        this.f18994a = i6;
        switch (i6) {
            case 12:
                this.f18995b = new SparseIntArray();
                this.f18996c = new SparseIntArray();
                return;
            case 15:
                this.f18995b = new i(0);
                this.f18996c = new g();
                return;
            case 17:
                this.f18995b = Collections.synchronizedMap(new WeakHashMap());
                this.f18996c = Collections.synchronizedMap(new WeakHashMap());
                return;
            case 23:
                F2.e eVar = F2.e.f1142d;
                this.f18995b = new SparseIntArray();
                this.f18996c = eVar;
                return;
            case 27:
                this.f18995b = new K1.c((h) null);
                this.f18996c = new HashMap();
                return;
            default:
                this.f18995b = new Object();
                this.f18996c = null;
                return;
        }
    }

    public c(C0055l lVar) {
        this.f18994a = 24;
        this.f18995b = new AtomicInteger(0);
        this.f18996c = new AtomicBoolean(false);
    }

    public c(F f9) {
        this.f18994a = 2;
        this.f18995b = new Object();
        this.f18996c = f9;
    }

    public c(G g5, b bVar) {
        this.f18994a = 20;
        kotlin.jvm.internal.k.f(bVar, "actual");
        this.f18996c = g5;
        this.f18995b = bVar;
    }

    public c(V3.g gVar) {
        this.f18994a = 4;
        this.f18996c = gVar;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [H0.x0, java.lang.Object] */
    public c(y0 y0Var) {
        this.f18994a = 14;
        this.f18995b = y0Var;
        ? obj = new Object();
        obj.f1852a = 0;
        this.f18996c = obj;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [G5.d, java.lang.Object] */
    public c(Attributes attributes) {
        this.f18994a = 9;
        this.f18995b = null;
        this.f18996c = attributes;
        String c9 = G5.a.c("style", attributes);
        if (c9 != null) {
            ? obj = new Object();
            obj.f1452a = new HashMap();
            for (String split : c9.split(";")) {
                String[] split2 = split.split(":");
                if (split2.length == 2) {
                    obj.f1452a.put(split2[0], split2[1]);
                }
            }
            this.f18995b = obj;
        }
    }
}
