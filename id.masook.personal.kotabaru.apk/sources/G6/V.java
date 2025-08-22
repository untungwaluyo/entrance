package g6;

import G3.f;
import I0.Q;
import I4.w;
import L.l;
import S0.h;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.WorkDatabase_Impl;
import b3.C0334A;
import b3.C0367k1;
import c1.K;
import com.bumptech.glide.c;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.tabs.TabLayout;
import h0.C1015a;
import io.sentry.B2;
import io.sentry.C1190c;
import io.sentry.C1198e;
import io.sentry.C1199e0;
import io.sentry.C1207g0;
import io.sentry.C1214i;
import io.sentry.C1217j;
import io.sentry.C1219j1;
import io.sentry.C1222k1;
import io.sentry.C1225l1;
import io.sentry.C1228m1;
import io.sentry.C1231n1;
import io.sentry.C1249r1;
import io.sentry.F;
import io.sentry.M1;
import io.sentry.N0;
import io.sentry.S1;
import io.sentry.Z;
import io.sentry.m2;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.E;
import io.sentry.protocol.n;
import io.sentry.util.e;
import io.sentry.v2;
import io.sentry.z2;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import k4.u0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import l1.C1390c;
import l1.u;
import l1.v;
import m2.C1409d;
import n0.C1434d;
import n0.t;
import p.r;
import p2.i;
import q8.C1617A;
import u4.C1765d;
import v7.C1806a;
import w.C1807a;
import w1.C1814f;
import w4.C1827a;
import z3.b;

public final class V implements io.sentry.V, v {

    /* renamed from: e  reason: collision with root package name */
    public static V f16480e;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16481a;

    /* renamed from: b  reason: collision with root package name */
    public Object f16482b;

    /* renamed from: c  reason: collision with root package name */
    public Object f16483c;

    /* renamed from: d  reason: collision with root package name */
    public Object f16484d;

    public /* synthetic */ V(int i6, boolean z9) {
        this.f16481a = i6;
    }

    public static final Object H(V v9) {
        v9.getClass();
        if (!k.a(Looper.myLooper(), Looper.getMainLooper())) {
            return ((Future) v9.f16482b).get();
        }
        throw new IllegalThreadStateException("Operation should not run from main thread.");
    }

    public static String L(String str, HashMap hashMap) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        if (entry.getValue() != null) {
            str2 = URLEncoder.encode((String) entry.getValue(), Utf8Charset.NAME);
        } else {
            str2 = "";
        }
        sb.append(str2);
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            if (entry2.getValue() != null) {
                str3 = URLEncoder.encode((String) entry2.getValue(), Utf8Charset.NAME);
            } else {
                str3 = "";
            }
            sb.append(str3);
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return j.g(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return j.f(str, sb2);
    }

    public static boolean M(Editable editable, KeyEvent keyEvent, boolean z9) {
        t[] tVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!(selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd || (tVarArr = (t[]) editable.getSpans(selectionStart, selectionEnd, t.class)) == null || tVarArr.length <= 0)) {
            int length = tVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                t tVar = tVarArr[i6];
                int spanStart = editable.getSpanStart(tVar);
                int spanEnd = editable.getSpanEnd(tVar);
                if ((!z9 || spanStart != selectionStart) && ((z9 || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i6++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static V W(Context context, AttributeSet attributeSet, int[] iArr) {
        return new V(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static V X(Context context, AttributeSet attributeSet, int[] iArr, int i6) {
        return new V(context, context.obtainStyledAttributes(attributeSet, iArr, i6, 0));
    }

    public v2 A(C1225l1 l1Var) {
        return T((C1249r1) null).A(l1Var);
    }

    public void B(V v9) {
        T((C1249r1) null).B(v9);
    }

    public CopyOnWriteArrayList C() {
        return c.s((CopyOnWriteArrayList) i());
    }

    public void D(String str) {
        T((C1249r1) null).D(str);
    }

    public String E() {
        String E9 = ((io.sentry.V) this.f16484d).E();
        if (E9 != null) {
            return E9;
        }
        String E10 = ((io.sentry.V) this.f16483c).E();
        if (E10 != null) {
            return E10;
        }
        return ((C1231n1) this.f16482b).E();
    }

    public Z F() {
        Z F4 = ((io.sentry.V) this.f16484d).F();
        if (!(F4 instanceof N0)) {
            return F4;
        }
        Z F9 = ((io.sentry.V) this.f16483c).F();
        if (!(F9 instanceof N0)) {
            return F9;
        }
        return ((C1231n1) this.f16482b).f19052t;
    }

    public ConcurrentHashMap G() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(K.s(((C1231n1) this.f16482b).f19041h));
        concurrentHashMap.putAll(((io.sentry.V) this.f16483c).G());
        concurrentHashMap.putAll(((io.sentry.V) this.f16484d).G());
        return concurrentHashMap;
    }

    public void I(int[] iArr, ValueAnimator valueAnimator) {
        Object obj = new Object();
        valueAnimator.addListener((f) this.f16484d);
        ((ArrayList) this.f16482b).add(obj);
    }

    public void J(M1 m12) {
        C1231n1 n1Var = (C1231n1) this.f16482b;
        if (n1Var.f19043k.isTracingEnabled() && m12.a() != null) {
            Map map = n1Var.f19053u;
            Throwable a3 = m12.a();
            u0.y(a3, "throwable cannot be null");
            while (a3.getCause() != null && a3.getCause() != a3) {
                a3 = a3.getCause();
            }
            e eVar = (e) map.get(a3);
        }
    }

    public i K() {
        String str;
        if (((String) this.f16482b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((C1409d) this.f16484d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new i((String) this.f16482b, (byte[]) this.f16483c, (C1409d) this.f16484d);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void N(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = (HashMap) this.f16482b;
        x4.f fVar = new x4.f(byteArrayOutputStream, hashMap, (HashMap) this.f16483c, (C1827a) this.f16484d);
        C1765d dVar = (C1765d) hashMap.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, fVar);
            return;
        }
        throw new RuntimeException("No encoder for " + obj.getClass());
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [B1.j, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public B1.j O() {
        /*
            r8 = this;
            i4.C1120d.b()
            r0 = 0
            java.lang.Object r1 = r8.f16482b     // Catch:{ all -> 0x00a9 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x00a9 }
            java.lang.Object r2 = r8.f16483c     // Catch:{ all -> 0x00a9 }
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch:{ all -> 0x00a9 }
            java.lang.String r1 = L(r1, r2)     // Catch:{ all -> 0x00a3 }
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 2
            android.util.Log.isLoggable(r2, r3)     // Catch:{ all -> 0x00a6 }
            java.net.URL r2 = new java.net.URL     // Catch:{ all -> 0x00a3 }
            r2.<init>(r1)     // Catch:{ all -> 0x00a3 }
            java.net.URLConnection r1 = r2.openConnection()     // Catch:{ all -> 0x00a3 }
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch:{ all -> 0x00a3 }
            r2 = 10000(0x2710, float:1.4013E-41)
            r1.setReadTimeout(r2)     // Catch:{ all -> 0x0056 }
            r1.setConnectTimeout(r2)     // Catch:{ all -> 0x0056 }
            java.lang.String r2 = "GET"
            r1.setRequestMethod(r2)     // Catch:{ all -> 0x0056 }
            java.lang.Object r2 = r8.f16484d     // Catch:{ all -> 0x0056 }
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch:{ all -> 0x0056 }
            java.util.Set r2 = r2.entrySet()     // Catch:{ all -> 0x0056 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0056 }
        L_0x003a:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0056 }
            if (r3 == 0) goto L_0x0058
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0056 }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x0056 }
            java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x0056 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0056 }
            java.lang.Object r3 = r3.getValue()     // Catch:{ all -> 0x0056 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0056 }
            r1.addRequestProperty(r4, r3)     // Catch:{ all -> 0x0056 }
            goto L_0x003a
        L_0x0056:
            r2 = move-exception
            goto L_0x00ab
        L_0x0058:
            r1.connect()     // Catch:{ all -> 0x0056 }
            int r2 = r1.getResponseCode()     // Catch:{ all -> 0x0056 }
            java.io.InputStream r3 = r1.getInputStream()     // Catch:{ all -> 0x0056 }
            if (r3 == 0) goto L_0x0091
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ all -> 0x008d }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ all -> 0x008d }
            java.lang.String r5 = "UTF-8"
            r4.<init>(r3, r5)     // Catch:{ all -> 0x008d }
            r0.<init>(r4)     // Catch:{ all -> 0x008d }
            r4 = 8192(0x2000, float:1.14794E-41)
            char[] r4 = new char[r4]     // Catch:{ all -> 0x008d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x008d }
            r5.<init>()     // Catch:{ all -> 0x008d }
        L_0x007a:
            int r6 = r0.read(r4)     // Catch:{ all -> 0x008d }
            r7 = -1
            if (r6 == r7) goto L_0x0086
            r7 = 0
            r5.append(r4, r7, r6)     // Catch:{ all -> 0x008d }
            goto L_0x007a
        L_0x0086:
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x008d }
            goto L_0x0091
        L_0x008b:
            r2 = r0
            goto L_0x008f
        L_0x008d:
            r0 = move-exception
            goto L_0x008b
        L_0x008f:
            r0 = r3
            goto L_0x00ab
        L_0x0091:
            if (r3 == 0) goto L_0x0096
            r3.close()
        L_0x0096:
            r1.disconnect()
            B1.j r1 = new B1.j
            r1.<init>()
            r1.f359a = r2
            r1.f360b = r0
            return r1
        L_0x00a3:
            r2 = move-exception
        L_0x00a4:
            r1 = r0
            goto L_0x00ab
        L_0x00a6:
            r1 = move-exception
        L_0x00a7:
            r2 = r1
            goto L_0x00a4
        L_0x00a9:
            r1 = move-exception
            goto L_0x00a7
        L_0x00ab:
            if (r0 == 0) goto L_0x00b0
            r0.close()
        L_0x00b0:
            if (r1 == 0) goto L_0x00b5
            r1.disconnect()
        L_0x00b5:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.V.O():B1.j");
    }

    public ColorStateList P(int i6) {
        int resourceId;
        ColorStateList d9;
        TypedArray typedArray = (TypedArray) this.f16483c;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (d9 = K.e.d((Context) this.f16482b, resourceId)) == null) {
            return typedArray.getColorStateList(i6);
        }
        return d9;
    }

    public Drawable Q(int i6) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f16483c;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0) {
            return typedArray.getDrawable(i6);
        }
        return C1807a.n((Context) this.f16482b, resourceId);
    }

    public Drawable R(int i6) {
        int resourceId;
        Drawable g5;
        if (!((TypedArray) this.f16483c).hasValue(i6) || (resourceId = ((TypedArray) this.f16483c).getResourceId(i6, 0)) == 0) {
            return null;
        }
        r a3 = r.a();
        Context context = (Context) this.f16482b;
        synchronized (a3) {
            g5 = a3.f21894a.g(context, resourceId, true);
        }
        return g5;
    }

    public Typeface S(int i6, int i9, p.K k2) {
        int resourceId = ((TypedArray) this.f16483c).getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f16484d) == null) {
            this.f16484d = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f16484d;
        ThreadLocal threadLocal = l.f3655a;
        Context context = (Context) this.f16482b;
        if (context.isRestricted()) {
            return null;
        }
        return l.c(context, resourceId, typedValue, i9, k2, true, false);
    }

    public io.sentry.V T(C1249r1 r1Var) {
        io.sentry.V v9 = (io.sentry.V) this.f16483c;
        io.sentry.V v10 = (io.sentry.V) this.f16484d;
        C1231n1 n1Var = (C1231n1) this.f16482b;
        if (r1Var != null) {
            int i6 = C1217j.f19013a[r1Var.ordinal()];
            if (i6 == 1) {
                return v10;
            }
            if (i6 == 2) {
                return v9;
            }
            if (i6 == 3) {
                return n1Var;
            }
            if (i6 == 4) {
                return this;
            }
        }
        int i9 = C1217j.f19013a[n1Var.f19043k.getDefaultScopeType().ordinal()];
        if (i9 == 1) {
            return v10;
        }
        if (i9 == 2) {
            return v9;
        }
        if (i9 != 3) {
            return v10;
        }
        return n1Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bb, code lost:
        if (r6 >= r7) goto L_0x0031;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean U(java.lang.CharSequence r10, int r11, int r12, n0.s r13) {
        /*
            r9 = this;
            r0 = 1
            int r1 = r13.f20778c
            r1 = r1 & 3
            r2 = 2
            r3 = 0
            if (r1 != 0) goto L_0x0110
            java.lang.Object r1 = r9.f16484d
            n0.d r1 = (n0.C1434d) r1
            o0.a r4 = r13.c()
            r5 = 8
            int r5 = r4.a(r5)
            if (r5 == 0) goto L_0x0025
            java.lang.Object r6 = r4.f3203d
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            int r4 = r4.f3200a
            int r5 = r5 + r4
            short r4 = r6.getShort(r5)
            goto L_0x0026
        L_0x0025:
            r4 = 0
        L_0x0026:
            r1.getClass()
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 23
            if (r5 >= r6) goto L_0x0034
            if (r4 <= r5) goto L_0x0034
        L_0x0031:
            r10 = 0
            goto L_0x0103
        L_0x0034:
            java.lang.ThreadLocal r4 = n0.C1434d.f20737b
            java.lang.Object r5 = r4.get()
            if (r5 != 0) goto L_0x0044
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r4.set(r5)
        L_0x0044:
            java.lang.Object r4 = r4.get()
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            r4.setLength(r3)
        L_0x004d:
            if (r11 >= r12) goto L_0x0058
            char r5 = r10.charAt(r11)
            r4.append(r5)
            int r11 = r11 + r0
            goto L_0x004d
        L_0x0058:
            android.text.TextPaint r10 = r1.f20738a
            java.lang.String r11 = r4.toString()
            java.lang.ThreadLocal r12 = M.d.f3881a
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 < r6) goto L_0x006a
            boolean r10 = K.a.h(r10, r11)
            goto L_0x0103
        L_0x006a:
            int r12 = r11.length()
            if (r12 != r0) goto L_0x007d
            char r1 = r11.charAt(r3)
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x007d
        L_0x007a:
            r10 = 1
            goto L_0x0103
        L_0x007d:
            java.lang.String r1 = "󟿽"
            float r4 = r10.measureText(r1)
            java.lang.String r5 = "m"
            float r5 = r10.measureText(r5)
            float r6 = r10.measureText(r11)
            r7 = 0
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 != 0) goto L_0x0093
            goto L_0x0031
        L_0x0093:
            int r8 = r11.length()
            int r8 = r11.codePointCount(r3, r8)
            if (r8 <= r0) goto L_0x00bf
            r8 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 * r8
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00a6
            goto L_0x0031
        L_0x00a6:
            r5 = 0
        L_0x00a7:
            if (r5 >= r12) goto L_0x00b9
            int r8 = r11.codePointAt(r5)
            int r8 = java.lang.Character.charCount(r8)
            int r8 = r8 + r5
            float r5 = r10.measureText(r11, r5, r8)
            float r7 = r7 + r5
            r5 = r8
            goto L_0x00a7
        L_0x00b9:
            int r5 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x00bf
            goto L_0x0031
        L_0x00bf:
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x00c4
            goto L_0x007a
        L_0x00c4:
            java.lang.ThreadLocal r4 = M.d.f3881a
            java.lang.Object r5 = r4.get()
            U.b r5 = (U.b) r5
            if (r5 != 0) goto L_0x00e1
            U.b r5 = new U.b
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r5.<init>(r6, r7)
            r4.set(r5)
            goto L_0x00ef
        L_0x00e1:
            java.lang.Object r4 = r5.f5512a
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r4.setEmpty()
            java.lang.Object r4 = r5.f5513b
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r4.setEmpty()
        L_0x00ef:
            java.lang.Object r4 = r5.f5512a
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r10.getTextBounds(r1, r3, r2, r4)
            java.lang.Object r1 = r5.f5513b
            r5 = r1
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            r10.getTextBounds(r11, r3, r12, r5)
            boolean r10 = r4.equals(r1)
            r10 = r10 ^ r0
        L_0x0103:
            int r11 = r13.f20778c
            r11 = r11 & 4
            if (r10 == 0) goto L_0x010c
            r10 = r11 | 2
            goto L_0x010e
        L_0x010c:
            r10 = r11 | 1
        L_0x010e:
            r13.f20778c = r10
        L_0x0110:
            int r10 = r13.f20778c
            r10 = r10 & 3
            if (r10 != r2) goto L_0x0117
            goto L_0x0118
        L_0x0117:
            r0 = 0
        L_0x0118:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.V.U(java.lang.CharSequence, int, int, n0.s):boolean");
    }

    public boolean V() {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00bd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object Y(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, n0.l r22) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            n0.m r5 = new n0.m
            java.lang.Object r6 = r0.f16483c
            I4.w r6 = (I4.w) r6
            java.lang.Object r6 = r6.f2685d
            n0.p r6 = (n0.p) r6
            r5.<init>(r6)
            int r6 = java.lang.Character.codePointAt(r17, r18)
            r7 = 1
            r8 = 0
            r8 = r18
            r9 = r6
            r10 = 0
            r11 = 1
            r6 = r8
        L_0x0023:
            r12 = 2
            if (r6 >= r2) goto L_0x00ce
            if (r10 >= r3) goto L_0x00ce
            if (r11 == 0) goto L_0x00ce
            n0.p r13 = r5.f20756c
            android.util.SparseArray r13 = r13.f20769a
            if (r13 != 0) goto L_0x0032
            r13 = 0
            goto L_0x0038
        L_0x0032:
            java.lang.Object r13 = r13.get(r9)
            n0.p r13 = (n0.p) r13
        L_0x0038:
            int r14 = r5.f20754a
            r15 = 3
            if (r14 == r12) goto L_0x004c
            if (r13 != 0) goto L_0x0044
            r5.a()
        L_0x0042:
            r13 = 1
            goto L_0x008c
        L_0x0044:
            r5.f20754a = r12
            r5.f20756c = r13
            r5.f20759f = r7
        L_0x004a:
            r13 = 2
            goto L_0x008c
        L_0x004c:
            if (r13 == 0) goto L_0x0056
            r5.f20756c = r13
            int r13 = r5.f20759f
            int r13 = r13 + r7
            r5.f20759f = r13
            goto L_0x004a
        L_0x0056:
            r13 = 65038(0xfe0e, float:9.1138E-41)
            if (r9 != r13) goto L_0x005f
            r5.a()
            goto L_0x0042
        L_0x005f:
            r13 = 65039(0xfe0f, float:9.1139E-41)
            if (r9 != r13) goto L_0x0065
            goto L_0x004a
        L_0x0065:
            n0.p r13 = r5.f20756c
            n0.s r14 = r13.f20770b
            if (r14 == 0) goto L_0x0088
            int r14 = r5.f20759f
            if (r14 != r7) goto L_0x0082
            boolean r13 = r5.b()
            if (r13 == 0) goto L_0x007e
            n0.p r13 = r5.f20756c
            r5.f20757d = r13
            r5.a()
        L_0x007c:
            r13 = 3
            goto L_0x008c
        L_0x007e:
            r5.a()
            goto L_0x0042
        L_0x0082:
            r5.f20757d = r13
            r5.a()
            goto L_0x007c
        L_0x0088:
            r5.a()
            goto L_0x0042
        L_0x008c:
            r5.f20758e = r9
            if (r13 == r7) goto L_0x00bd
            if (r13 == r12) goto L_0x00ae
            if (r13 == r15) goto L_0x0095
            goto L_0x0023
        L_0x0095:
            if (r21 != 0) goto L_0x00a1
            n0.p r12 = r5.f20757d
            n0.s r12 = r12.f20770b
            boolean r12 = r0.U(r1, r8, r6, r12)
            if (r12 != 0) goto L_0x00ab
        L_0x00a1:
            n0.p r11 = r5.f20757d
            n0.s r11 = r11.f20770b
            boolean r11 = r4.e(r1, r8, r6, r11)
            int r10 = r10 + 1
        L_0x00ab:
            r8 = r6
            goto L_0x0023
        L_0x00ae:
            int r12 = java.lang.Character.charCount(r9)
            int r12 = r12 + r6
            if (r12 >= r2) goto L_0x00ba
            int r6 = java.lang.Character.codePointAt(r1, r12)
            r9 = r6
        L_0x00ba:
            r6 = r12
            goto L_0x0023
        L_0x00bd:
            int r6 = java.lang.Character.codePointAt(r1, r8)
            int r6 = java.lang.Character.charCount(r6)
            int r6 = r6 + r8
            if (r6 >= r2) goto L_0x00ab
            int r8 = java.lang.Character.codePointAt(r1, r6)
            r9 = r8
            goto L_0x00ab
        L_0x00ce:
            int r2 = r5.f20754a
            if (r2 != r12) goto L_0x00f9
            n0.p r2 = r5.f20756c
            n0.s r2 = r2.f20770b
            if (r2 == 0) goto L_0x00f9
            int r2 = r5.f20759f
            if (r2 > r7) goto L_0x00e2
            boolean r2 = r5.b()
            if (r2 == 0) goto L_0x00f9
        L_0x00e2:
            if (r10 >= r3) goto L_0x00f9
            if (r11 == 0) goto L_0x00f9
            if (r21 != 0) goto L_0x00f2
            n0.p r2 = r5.f20756c
            n0.s r2 = r2.f20770b
            boolean r2 = r0.U(r1, r8, r6, r2)
            if (r2 != 0) goto L_0x00f9
        L_0x00f2:
            n0.p r2 = r5.f20756c
            n0.s r2 = r2.f20770b
            r4.e(r1, r8, r6, r2)
        L_0x00f9:
            java.lang.Object r1 = r22.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.V.Y(java.lang.CharSequence, int, int, int, boolean, n0.l):java.lang.Object");
    }

    public void Z() {
        ((TypedArray) this.f16483c).recycle();
    }

    public void a(E e9) {
        T((C1249r1) null).a(e9);
    }

    public void a0(int i6) {
        Toolbar toolbar = (Toolbar) this.f16482b;
        if (i6 == 0) {
            toolbar.setNavigationContentDescription((CharSequence) this.f16484d);
        } else {
            toolbar.setNavigationContentDescription(i6);
        }
    }

    public C1207g0 b() {
        C1207g0 b9 = ((io.sentry.V) this.f16484d).b();
        if (b9 != null) {
            return b9;
        }
        C1207g0 b10 = ((io.sentry.V) this.f16483c).b();
        if (b10 != null) {
            return b10;
        }
        return ((C1231n1) this.f16482b).f19034a;
    }

    public void b0(Drawable drawable, int i6) {
        ((Toolbar) this.f16482b).setNavigationIcon(drawable);
        a0(i6);
    }

    public void c(C1198e eVar, F f9) {
        T((C1249r1) null).c(eVar, f9);
    }

    public void c0(String str) {
        if (str != null) {
            this.f16482b = str;
            return;
        }
        throw new NullPointerException("Null backendName");
    }

    public void clear() {
        T((C1249r1) null).clear();
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f16481a) {
            case 3:
                return r();
            default:
                return super.clone();
        }
    }

    public v2 d() {
        return T((C1249r1) null).d();
    }

    public void d0(V7.l lVar) {
        ((ExecutorService) this.f16484d).execute(new C0367k1(21, this, lVar, false));
    }

    public void deleteByWorkSpecId(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16482b;
        workDatabase_Impl.b();
        l1.i iVar = (l1.i) this.f16484d;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public C1219j1 e() {
        return T((C1249r1) null).e();
    }

    public n f() {
        n f9 = ((io.sentry.V) this.f16484d).f();
        if (f9 != null) {
            return f9;
        }
        n f10 = ((io.sentry.V) this.f16483c).f();
        if (f10 != null) {
            return f10;
        }
        return ((C1231n1) this.f16482b).f19038e;
    }

    public void g(io.sentry.protocol.t tVar) {
        T((C1249r1) null).g(tVar);
    }

    public Map getExtras() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(((C1231n1) this.f16482b).f19042i);
        concurrentHashMap.putAll(((io.sentry.V) this.f16483c).getExtras());
        concurrentHashMap.putAll(((io.sentry.V) this.f16484d).getExtras());
        return concurrentHashMap;
    }

    public List getTagsForWorkSpecId(String str) {
        Q a3 = Q.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16482b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getWorkSpecIdsWithTag(String str) {
        Q a3 = Q.a(1, "SELECT work_spec_id FROM worktag WHERE tag=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16482b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public m2 h() {
        return ((C1231n1) this.f16482b).f19043k;
    }

    public List i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(((C1231n1) this.f16482b).j);
        copyOnWriteArrayList.addAll(((io.sentry.V) this.f16483c).i());
        copyOnWriteArrayList.addAll(((io.sentry.V) this.f16484d).i());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    public void insert(u uVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16482b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f16483c).h(uVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public CopyOnWriteArrayList j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(((C1231n1) this.f16482b).j());
        copyOnWriteArrayList.addAll(((io.sentry.V) this.f16483c).j());
        copyOnWriteArrayList.addAll(((io.sentry.V) this.f16484d).j());
        return copyOnWriteArrayList;
    }

    public void k() {
        T((C1249r1) null).k();
    }

    public C1240c l() {
        C1231n1 n1Var = (C1231n1) this.f16482b;
        return new C1214i(n1Var.f19048p, ((io.sentry.V) this.f16483c).l(), ((io.sentry.V) this.f16484d).l(), n1Var.f19043k.getDefaultScopeType());
    }

    public V m(C1222k1 k1Var) {
        return T((C1249r1) null).m(k1Var);
    }

    public String n() {
        String n5 = ((io.sentry.V) this.f16484d).n();
        if (n5 != null) {
            return n5;
        }
        String n9 = ((io.sentry.V) this.f16483c).n();
        if (n9 != null) {
            return n9;
        }
        return ((C1231n1) this.f16482b).f19037d;
    }

    public C1199e0 o() {
        C1199e0 o5 = ((io.sentry.V) this.f16484d).o();
        if (o5 != null) {
            return o5;
        }
        C1199e0 o9 = ((io.sentry.V) this.f16483c).o();
        if (o9 != null) {
            return o9;
        }
        return ((C1231n1) this.f16482b).o();
    }

    public void p(C1228m1 m1Var) {
        T((C1249r1) null).p(m1Var);
    }

    public void q(io.sentry.protocol.t tVar) {
        ((C1231n1) this.f16482b).getClass();
        ((io.sentry.V) this.f16483c).q(tVar);
        ((io.sentry.V) this.f16484d).q(tVar);
    }

    public io.sentry.V r() {
        return new V((Object) (C1231n1) this.f16482b, (Object) ((io.sentry.V) this.f16483c).r(), (Object) ((io.sentry.V) this.f16484d).r(), 3);
    }

    public void s(C1207g0 g0Var) {
        T((C1249r1) null).s(g0Var);
    }

    public List t() {
        List t2 = ((io.sentry.V) this.f16484d).t();
        if (!t2.isEmpty()) {
            return t2;
        }
        List t4 = ((io.sentry.V) this.f16483c).t();
        if (!t4.isEmpty()) {
            return t4;
        }
        return ((C1231n1) this.f16482b).f19039f;
    }

    public v2 u() {
        v2 u9 = ((io.sentry.V) this.f16484d).u();
        if (u9 != null) {
            return u9;
        }
        v2 u10 = ((io.sentry.V) this.f16483c).u();
        if (u10 != null) {
            return u10;
        }
        return ((C1231n1) this.f16482b).f19044l;
    }

    public Queue v() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((C1231n1) this.f16482b).f19040g);
        arrayList.addAll(((io.sentry.V) this.f16483c).v());
        io.sentry.V v9 = (io.sentry.V) this.f16484d;
        arrayList.addAll(v9.v());
        Collections.sort(arrayList);
        B2 H8 = C1231n1.H(v9.h().getMaxBreadcrumbs());
        H8.addAll(arrayList);
        return H8;
    }

    public E w() {
        E w7 = ((io.sentry.V) this.f16484d).w();
        if (w7 != null) {
            return w7;
        }
        E w9 = ((io.sentry.V) this.f16483c).w();
        if (w9 != null) {
            return w9;
        }
        return ((C1231n1) this.f16482b).f19036c;
    }

    public S1 x() {
        S1 x = ((io.sentry.V) this.f16484d).x();
        if (x != null) {
            return x;
        }
        S1 x9 = ((io.sentry.V) this.f16483c).x();
        if (x9 != null) {
            return x9;
        }
        ((C1231n1) this.f16482b).getClass();
        return null;
    }

    public io.sentry.protocol.t y() {
        io.sentry.protocol.t y8 = ((io.sentry.V) this.f16484d).y();
        io.sentry.protocol.t tVar = io.sentry.protocol.t.f19249b;
        if (!tVar.equals(y8)) {
            return y8;
        }
        io.sentry.protocol.t y9 = ((io.sentry.V) this.f16483c).y();
        if (!tVar.equals(y9)) {
            return y9;
        }
        return ((C1231n1) this.f16482b).f19051s;
    }

    public V z() {
        return T((C1249r1) null).z();
    }

    public /* synthetic */ V(Object obj, Object obj2, Object obj3, int i6) {
        this.f16481a = i6;
        this.f16482b = obj;
        this.f16483c = obj2;
        this.f16484d = obj3;
    }

    public V(List list) {
        this.f16481a = 13;
        this.f16484d = list;
        this.f16482b = new ArrayList(list.size());
        this.f16483c = new ArrayList(list.size());
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((ArrayList) this.f16482b).add(new s1.n((List) ((C1814f) list.get(i6)).f23832b.f2148b));
            ((ArrayList) this.f16483c).add(((C1814f) list.get(i6)).f23833c.f());
        }
    }

    public V(Future future, C0334A a3, ExecutorService executorService) {
        this.f16481a = 16;
        k.g(a3, "logger");
        k.g(executorService, "executor");
        this.f16482b = future;
        this.f16483c = a3;
        this.f16484d = executorService;
    }

    public V(WorkDatabase_Impl workDatabase_Impl) {
        this.f16481a = 5;
        this.f16482b = workDatabase_Impl;
        this.f16483c = new C1390c(workDatabase_Impl, 6);
        this.f16484d = new l1.i(workDatabase_Impl, 20);
    }

    public V(String str, HashMap hashMap) {
        this.f16481a = 7;
        this.f16482b = str;
        this.f16483c = hashMap;
        this.f16484d = new HashMap();
    }

    public V(ConstraintLayout constraintLayout, ImageView imageView, TabLayout tabLayout, ViewPager viewPager) {
        this.f16481a = 0;
        this.f16482b = imageView;
        this.f16483c = tabLayout;
        this.f16484d = viewPager;
    }

    public V(b bVar, View view) {
        Object obj;
        this.f16481a = 18;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            obj = new Object();
        } else {
            obj = i6 >= 33 ? new Object() : null;
        }
        this.f16482b = obj;
        this.f16483c = bVar;
        this.f16484d = view;
    }

    public V(Context context, TypedArray typedArray) {
        this.f16481a = 10;
        this.f16482b = context;
        this.f16483c = typedArray;
    }

    public V(Context context, LocationManager locationManager) {
        this.f16481a = 2;
        this.f16484d = new Object();
        this.f16482b = context;
        this.f16483c = locationManager;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public V(int i6) {
        this(new io.sentry.protocol.t(), new z2(), (C1190c) null);
        this.f16481a = i6;
        switch (i6) {
            case 12:
                String uuid = UUID.randomUUID().toString();
                k.e(uuid, "toString(...)");
                I8.l lVar = I8.l.f2894d;
                this.f16482b = io.sentry.hints.i.u(uuid);
                this.f16483c = C1617A.f22382f;
                this.f16484d = new ArrayList();
                return;
            case 15:
                this.f16482b = new ArrayList();
                this.f16483c = null;
                this.f16484d = new f((Object) this, 12);
                return;
            default:
                return;
        }
    }

    public V(io.sentry.protocol.t tVar, z2 z2Var, C1190c cVar) {
        this.f16481a = 4;
        this.f16482b = tVar;
        this.f16483c = z2Var;
        this.f16484d = C1806a.e(cVar, (Boolean) null, (Double) null, (Double) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public V(V v9) {
        this((io.sentry.protocol.t) v9.f16482b, (z2) v9.f16483c, (C1190c) v9.f16484d);
        this.f16481a = 4;
    }

    public V(w wVar, C0334A a3, C1434d dVar, Set set) {
        this.f16481a = 8;
        this.f16482b = a3;
        this.f16483c = wVar;
        this.f16484d = dVar;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int[] iArr = (int[]) it.next();
                String str = new String(iArr, 0, iArr.length);
                Y(str, 0, str.length(), 1, true, new k8.u(str, 1));
            }
        }
    }

    public V(C1015a aVar) {
        this.f16481a = 6;
        this.f16481a = 6;
        this.f16482b = aVar;
        this.f16483c = Choreographer.getInstance();
        this.f16484d = new d0.e(this, 1);
    }

    public V(Toolbar toolbar) {
        this.f16481a = 1;
        this.f16482b = toolbar;
        this.f16483c = toolbar.getNavigationIcon();
        this.f16484d = toolbar.getNavigationContentDescription();
    }
}
