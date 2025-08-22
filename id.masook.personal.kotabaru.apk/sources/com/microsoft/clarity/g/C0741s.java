package com.microsoft.clarity.g;

import I7.q;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.i.C0759k;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.viewhierarchy.ViewNode;
import com.microsoft.clarity.q.o;
import com.microsoft.clarity.q.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.s  reason: case insensitive filesystem */
public final class C0741s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14889a;

    /* renamed from: b  reason: collision with root package name */
    public final ClarityConfig f14890b;

    /* renamed from: c  reason: collision with root package name */
    public final C0746x f14891c;

    /* renamed from: d  reason: collision with root package name */
    public final DynamicConfig f14892d;

    /* renamed from: e  reason: collision with root package name */
    public final C0759k f14893e;

    /* renamed from: f  reason: collision with root package name */
    public final DisplayMetrics f14894f;

    /* renamed from: g  reason: collision with root package name */
    public final LinkedHashSet f14895g = new LinkedHashSet();

    /* renamed from: h  reason: collision with root package name */
    public final LinkedHashSet f14896h = new LinkedHashSet();

    /* renamed from: i  reason: collision with root package name */
    public final C0730g f14897i;
    public final Integer j;

    /* renamed from: k  reason: collision with root package name */
    public final LinkedHashMap f14898k;

    /* renamed from: l  reason: collision with root package name */
    public final LinkedHashMap f14899l;

    /* renamed from: m  reason: collision with root package name */
    public int f14900m;

    /* renamed from: n  reason: collision with root package name */
    public LinkedHashMap f14901n;

    /* renamed from: o  reason: collision with root package name */
    public final Class f14902o;

    /* renamed from: p  reason: collision with root package name */
    public final int f14903p;

    public C0741s(Context context, ClarityConfig clarityConfig, C0746x xVar, DynamicConfig dynamicConfig, C0759k kVar) {
        Integer num;
        boolean z9;
        int i6;
        int i9;
        k.f(context, "context");
        k.f(clarityConfig, "config");
        k.f(xVar, "hardwareBitmapCache");
        k.f(dynamicConfig, "dynamicConfig");
        k.f(kVar, "errorCallback");
        this.f14889a = context;
        this.f14890b = clarityConfig;
        this.f14891c = xVar;
        this.f14892d = dynamicConfig;
        this.f14893e = kVar;
        this.f14894f = context.getResources().getDisplayMetrics();
        this.f14897i = new C0730g(kVar);
        Class cls = null;
        try {
            num = Integer.valueOf(context.getResources().getIdentifier("fragment_container_view_tag", "id", context.getPackageName()));
        } catch (Exception unused) {
            num = null;
        }
        this.j = num;
        this.f14898k = new LinkedHashMap();
        this.f14899l = new LinkedHashMap();
        this.f14901n = new LinkedHashMap();
        try {
            HashMap hashMap = p.f15429a;
            cls = o.a("com.facebook.react.views.view.ReactViewGroup");
        } catch (Exception unused2) {
        }
        this.f14902o = cls;
        if ((this.f14889a.getResources().getConfiguration().uiMode & 48) == 32) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            if (z9) {
                i6 = 17170581;
            } else {
                i6 = 17170538;
            }
        } else if (z9) {
            i6 = 17170446;
        } else {
            i6 = 17170447;
        }
        try {
            i9 = this.f14889a.getResources().getColor(i6, this.f14889a.getTheme());
        } catch (Exception unused3) {
            if (z9) {
                i9 = -16777216;
            } else {
                i9 = -1;
            }
        }
        this.f14903p = i9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v32, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v39, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r14v3, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0109, code lost:
        if (kotlin.jvm.internal.k.a(r7, r0) != false) goto L_0x010d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x0105 A[EDGE_INSN: B:233:0x0105->B:59:0x0105 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.models.observers.FramePicture a(android.app.Activity r31, com.microsoft.clarity.models.observers.ScreenMetadata r32, boolean r33, boolean r34, boolean r35, V7.l r36, boolean r37) {
        /*
            r30 = this;
            r9 = r30
            r0 = r31
            r13 = r34
            r10 = 0
            r11 = 1
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.k.f(r0, r1)
            java.lang.String r1 = "screenMetadata"
            r12 = r32
            kotlin.jvm.internal.k.f(r12, r1)
            com.microsoft.clarity.models.LogLevel r1 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Capture frame for "
            r1.<init>(r2)
            r1.append(r0)
            r2 = 46
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.b(r1)
            android.view.Window r1 = r31.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.View r1 = r1.getRootView()
            r14 = 0
            if (r1 == 0) goto L_0x0058
            android.view.View r3 = r1.getRootView()
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x0058
            boolean r3 = r1.isLaidOut()
            if (r3 == 0) goto L_0x0058
            boolean r3 = r1.isShown()
            if (r3 == 0) goto L_0x0058
            boolean r3 = r1.isAttachedToWindow()
            if (r3 == 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r1 = r14
        L_0x0059:
            if (r1 != 0) goto L_0x0061
            I7.s r1 = I7.s.f2836a
        L_0x005d:
            r24 = r1
            goto L_0x0123
        L_0x0061:
            android.view.Window r3 = r31.getWindow()
            java.lang.String r4 = "activity.window"
            kotlin.jvm.internal.k.e(r3, r4)
            android.view.Window[] r4 = new android.view.Window[r11]
            r4[r10] = r3
            java.util.ArrayList r3 = V3.b.H(r4)
            java.util.List r4 = android.view.inspector.WindowInspector.getGlobalWindowViews()
            java.lang.String r5 = "getGlobalWindowViews()"
            kotlin.jvm.internal.k.e(r4, r5)
            java.util.Iterator r4 = r4.iterator()
        L_0x007f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0114
            java.lang.Object r5 = r4.next()
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L_0x010c
            boolean r6 = r5.equals(r1)
            if (r6 != 0) goto L_0x00b0
            android.view.View r6 = r5.getRootView()
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L_0x00b0
            boolean r6 = r5.isLaidOut()
            if (r6 == 0) goto L_0x00b0
            boolean r6 = r5.isShown()
            if (r6 == 0) goto L_0x00b0
            boolean r6 = r5.isAttachedToWindow()
            if (r6 == 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r5 = r14
        L_0x00b1:
            if (r5 == 0) goto L_0x010c
            java.util.HashMap r6 = com.microsoft.clarity.q.p.f15429a
            java.lang.Class r6 = r5.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "mWindow"
            com.microsoft.clarity.q.m r8 = new com.microsoft.clarity.q.m
            r8.<init>(r6, r7)
            java.lang.Object r6 = r8.invoke()     // Catch:{ Exception -> 0x00c9 }
            goto L_0x00cb
        L_0x00c9:
            r6 = r14
        L_0x00cb:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            if (r6 == 0) goto L_0x00d4
            java.lang.Object r5 = r6.get(r5)
            goto L_0x00d5
        L_0x00d4:
            r5 = r14
        L_0x00d5:
            boolean r6 = r5 instanceof android.view.Window
            if (r6 == 0) goto L_0x00dc
            android.view.Window r5 = (android.view.Window) r5
            goto L_0x00dd
        L_0x00dc:
            r5 = r14
        L_0x00dd:
            if (r5 == 0) goto L_0x010c
            android.content.Context r6 = r5.getContext()
            java.lang.String r7 = "it.context"
            kotlin.jvm.internal.k.e(r6, r7)
        L_0x00e8:
            boolean r7 = r6 instanceof android.app.Activity
            if (r7 == 0) goto L_0x00f0
            r7 = r6
            android.app.Activity r7 = (android.app.Activity) r7
            goto L_0x00f1
        L_0x00f0:
            r7 = r14
        L_0x00f1:
            if (r7 != 0) goto L_0x0105
            boolean r7 = r6 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L_0x00fa
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            goto L_0x00fb
        L_0x00fa:
            r6 = r14
        L_0x00fb:
            if (r6 == 0) goto L_0x0104
            android.content.Context r6 = r6.getBaseContext()
            if (r6 == 0) goto L_0x0104
            goto L_0x00e8
        L_0x0104:
            r7 = r14
        L_0x0105:
            boolean r6 = kotlin.jvm.internal.k.a(r7, r0)
            if (r6 == 0) goto L_0x010c
            goto L_0x010d
        L_0x010c:
            r5 = r14
        L_0x010d:
            if (r5 == 0) goto L_0x007f
            r3.add(r5)
            goto L_0x007f
        L_0x0114:
            java.util.List r1 = I7.n.V(r3)
            com.microsoft.clarity.g.o r3 = new com.microsoft.clarity.g.o
            r3.<init>()
            java.util.List r1 = I7.n.l0(r1, r3)
            goto L_0x005d
        L_0x0123:
            android.view.Window r0 = r31.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.view.View r0 = r0.getRootView()
            boolean r1 = r24.isEmpty()
            if (r1 == 0) goto L_0x0136
            return r14
        L_0x0136:
            if (r13 == 0) goto L_0x013b
            r30.a()
        L_0x013b:
            long r7 = java.lang.System.currentTimeMillis()
            android.graphics.Picture r15 = new android.graphics.Picture
            r15.<init>()
            com.microsoft.clarity.models.LogLevel r1 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Frame timestamp: "
            r1.<init>(r3)
            r1.append(r7)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.b(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Frame shouldMaskFrame: "
            r1.<init>(r3)
            r6 = r33
            r1.append(r6)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.b(r1)
            java.util.Iterator r1 = r24.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L_0x017c
            r2 = r14
            goto L_0x01b6
        L_0x017c:
            java.lang.Object r2 = r1.next()
            android.view.Window r2 = (android.view.Window) r2
            android.view.View r2 = r2.getDecorView()
            android.view.View r2 = r2.getRootView()
            int r2 = r2.getWidth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x0192:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x01b6
            java.lang.Object r3 = r1.next()
            android.view.Window r3 = (android.view.Window) r3
            android.view.View r3 = r3.getDecorView()
            android.view.View r3 = r3.getRootView()
            int r3 = r3.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r2.compareTo(r3)
            if (r4 >= 0) goto L_0x0192
            r2 = r3
            goto L_0x0192
        L_0x01b6:
            if (r2 == 0) goto L_0x01be
            int r1 = r2.intValue()
        L_0x01bc:
            r5 = r1
            goto L_0x01c3
        L_0x01be:
            int r1 = r0.getWidth()
            goto L_0x01bc
        L_0x01c3:
            java.util.Iterator r1 = r24.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L_0x01cf
            r2 = r14
            goto L_0x0209
        L_0x01cf:
            java.lang.Object r2 = r1.next()
            android.view.Window r2 = (android.view.Window) r2
            android.view.View r2 = r2.getDecorView()
            android.view.View r2 = r2.getRootView()
            int r2 = r2.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x01e5:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0209
            java.lang.Object r3 = r1.next()
            android.view.Window r3 = (android.view.Window) r3
            android.view.View r3 = r3.getDecorView()
            android.view.View r3 = r3.getRootView()
            int r3 = r3.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r2.compareTo(r3)
            if (r4 >= 0) goto L_0x01e5
            r2 = r3
            goto L_0x01e5
        L_0x0209:
            if (r2 == 0) goto L_0x0211
            int r1 = r2.intValue()
        L_0x020f:
            r4 = r1
            goto L_0x0216
        L_0x0211:
            int r1 = r0.getHeight()
            goto L_0x020f
        L_0x0216:
            int r1 = com.microsoft.clarity.g.C0724a.f14802e
            com.microsoft.clarity.g.x r1 = r9.f14891c
            java.lang.String r2 = "hardwareBitmapCache"
            kotlin.jvm.internal.k.f(r1, r2)
            android.graphics.Canvas r2 = r15.beginRecording(r5, r4)
            java.lang.String r3 = "picture.beginRecording(width, height)"
            kotlin.jvm.internal.k.e(r2, r3)
            java.util.HashMap r3 = com.microsoft.clarity.q.p.f15429a
            java.lang.String r3 = "android.graphics.BaseCanvas"
            java.lang.String r11 = "mNativeCanvasWrapper"
            com.microsoft.clarity.q.m r10 = new com.microsoft.clarity.q.m
            r10.<init>(r3, r11)
            java.lang.Object r3 = r10.invoke()     // Catch:{ Exception -> 0x0238 }
            goto L_0x023a
        L_0x0238:
            r3 = r14
        L_0x023a:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            if (r3 != 0) goto L_0x0240
            r10 = r14
            goto L_0x0253
        L_0x0240:
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r10 = "null cannot be cast to non-null type kotlin.Long"
            kotlin.jvm.internal.k.d(r2, r10)
            java.lang.Long r2 = (java.lang.Long) r2
            com.microsoft.clarity.g.a r10 = new com.microsoft.clarity.g.a
            r10.<init>(r15, r1)
            r3.set(r10, r2)
        L_0x0253:
            if (r10 != 0) goto L_0x0256
            return r14
        L_0x0256:
            com.microsoft.clarity.g.h r11 = new com.microsoft.clarity.g.h
            r11.<init>(r10, r13)
            kotlin.jvm.internal.t r3 = new kotlin.jvm.internal.t
            r3.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r17 = r24.iterator()
        L_0x0269:
            boolean r1 = r17.hasNext()
            if (r1 == 0) goto L_0x02ff
            java.lang.Object r1 = r17.next()
            android.view.Window r1 = (android.view.Window) r1
            kotlin.jvm.internal.t r14 = new kotlin.jvm.internal.t
            r14.<init>()
            com.microsoft.clarity.g.l r12 = new com.microsoft.clarity.g.l
            r31 = r1
            r1 = r12
            r13 = r2
            r2 = r11
            r19 = r3
            r3 = r31
            r26 = r4
            r4 = r14
            r27 = r5
            r5 = r30
            r6 = r33
            r28 = r7
            r7 = r0
            r8 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "window"
            r2 = r31
            kotlin.jvm.internal.k.f(r2, r1)
            int r1 = r10.save()
            android.view.View r3 = r2.getDecorView()
            android.view.View r3 = r3.getRootView()
            java.lang.String r4 = "window.decorView.rootView"
            kotlin.jvm.internal.k.e(r3, r4)
            r4 = 2
            int[] r5 = new int[r4]
            r3.getLocationOnScreen(r5)
            android.graphics.Point r3 = new android.graphics.Point
            r6 = 0
            r7 = r5[r6]
            r6 = 1
            r5 = r5[r6]
            r3.<init>(r7, r5)
            int r5 = r3.x
            float r5 = (float) r5
            int r6 = r3.y
            float r6 = (float) r6
            r10.translate(r5, r6)
            android.view.WindowManager$LayoutParams r5 = r2.getAttributes()
            int r5 = r5.flags
            r4 = r4 & r5
            if (r4 == 0) goto L_0x02de
            android.view.WindowManager$LayoutParams r2 = r2.getAttributes()
            float r2 = r2.dimAmount
            int r2 = android.graphics.Color.argb(r2, 0.0f, 0.0f, 0.0f)
            r10.drawColor(r2)
        L_0x02de:
            r12.invoke(r3)
            r10.restoreToCount(r1)
            java.lang.Object r1 = r14.f20330a
            com.microsoft.clarity.models.viewhierarchy.ViewNode r1 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r1
            if (r1 == 0) goto L_0x02ed
            r13.add(r1)
        L_0x02ed:
            r12 = r32
            r6 = r33
            r2 = r13
            r3 = r19
            r4 = r26
            r5 = r27
            r7 = r28
            r14 = 0
            r13 = r34
            goto L_0x0269
        L_0x02ff:
            r13 = r2
            r1 = r3
            r26 = r4
            r27 = r5
            r28 = r7
            java.lang.Object r2 = r1.f20330a
            com.microsoft.clarity.models.viewhierarchy.ViewNode r2 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r2
            if (r2 != 0) goto L_0x030f
            r2 = 0
            return r2
        L_0x030f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r13.iterator()
        L_0x0318:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0331
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.microsoft.clarity.models.viewhierarchy.ViewNode r5 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r5
            java.lang.Object r6 = r1.f20330a
            boolean r5 = kotlin.jvm.internal.k.a(r5, r6)
            if (r5 != 0) goto L_0x0318
            r2.add(r4)
            goto L_0x0318
        L_0x0331:
            java.util.Iterator r2 = r2.iterator()
        L_0x0335:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x034c
            java.lang.Object r3 = r2.next()
            com.microsoft.clarity.models.viewhierarchy.ViewNode r3 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r3
            java.lang.Object r4 = r1.f20330a
            kotlin.jvm.internal.k.c(r4)
            com.microsoft.clarity.models.viewhierarchy.ViewNode r4 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r4
            r4.addChildView(r3)
            goto L_0x0335
        L_0x034c:
            java.util.ArrayList r2 = r10.f14806d
            java.util.Iterator r2 = r2.iterator()
        L_0x0352:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0375
            java.lang.Object r3 = r2.next()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            java.util.LinkedHashMap r5 = r9.f14898k
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object r3 = r5.get(r3)
            com.microsoft.clarity.g.j r3 = (com.microsoft.clarity.g.C0733j) r3
            if (r3 != 0) goto L_0x0371
            goto L_0x0352
        L_0x0371:
            r4 = 1
            r3.f14860b = r4
            goto L_0x0352
        L_0x0375:
            r4 = 1
            java.util.LinkedHashMap r2 = r11.f14843d
            r9.f14901n = r2
            int r2 = r9.f14900m
            r3 = 15
            if (r2 >= r3) goto L_0x0386
            int r2 = r2 + r4
            r9.f14900m = r2
            r6 = 0
            goto L_0x0596
        L_0x0386:
            r6 = 0
            r9.f14900m = r6
            long r2 = java.lang.System.currentTimeMillis()
            java.util.LinkedHashMap r4 = r9.f14898k
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x039c:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x03da
            java.lang.Object r7 = r4.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getValue()
            com.microsoft.clarity.g.j r8 = (com.microsoft.clarity.g.C0733j) r8
            java.lang.ref.WeakReference r8 = r8.f14859a
            java.lang.Object r8 = r8.get()
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x03ce
            boolean r8 = r8.isAttachedToWindow()
            if (r8 == 0) goto L_0x03ce
            java.lang.Object r8 = r7.getValue()
            com.microsoft.clarity.g.j r8 = (com.microsoft.clarity.g.C0733j) r8
            long r12 = r8.f14864f
            long r12 = r2 - r12
            long r16 = com.microsoft.clarity.a.J.f14647d
            int r8 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r8 <= 0) goto L_0x039c
        L_0x03ce:
            java.lang.Object r8 = r7.getKey()
            java.lang.Object r7 = r7.getValue()
            r5.put(r8, r7)
            goto L_0x039c
        L_0x03da:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r5.size()
            r2.<init>(r3)
            java.util.Set r3 = r5.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x03eb:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0434
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            java.util.LinkedHashMap r7 = r9.f14898k
            java.lang.Long r8 = java.lang.Long.valueOf(r4)
            java.lang.Object r7 = r7.get(r8)
            com.microsoft.clarity.g.j r7 = (com.microsoft.clarity.g.C0733j) r7
            if (r7 != 0) goto L_0x0410
            goto L_0x042e
        L_0x0410:
            java.lang.ref.WeakReference r8 = r7.f14859a
            java.lang.Object r8 = r8.get()
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x0425
            android.view.ViewTreeObserver r8 = r8.getViewTreeObserver()
            if (r8 == 0) goto L_0x0425
            android.view.ViewTreeObserver$OnDrawListener r7 = r7.f14863e
            r8.removeOnDrawListener(r7)
        L_0x0425:
            java.util.LinkedHashMap r7 = r9.f14898k
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r7.remove(r4)
        L_0x042e:
            H7.r r4 = H7.r.f2055a
            r2.add(r4)
            goto L_0x03eb
        L_0x0434:
            java.util.LinkedHashMap r2 = r9.f14899l
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0443:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0471
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            com.microsoft.clarity.g.i r5 = (com.microsoft.clarity.g.C0732i) r5
            java.lang.ref.WeakReference r5 = r5.f14851a
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L_0x0465
            boolean r5 = r5.isAttachedToWindow()
            if (r5 != 0) goto L_0x0443
        L_0x0465:
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            r3.put(r5, r4)
            goto L_0x0443
        L_0x0471:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r3.size()
            r2.<init>(r4)
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x0482:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x049e
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.util.LinkedHashMap r5 = r9.f14899l
            java.lang.Object r4 = r4.getKey()
            java.lang.Object r4 = r5.remove(r4)
            com.microsoft.clarity.g.i r4 = (com.microsoft.clarity.g.C0732i) r4
            r2.add(r4)
            goto L_0x0482
        L_0x049e:
            com.microsoft.clarity.g.x r2 = r9.f14891c
            java.lang.Object r3 = r2.f14912c
            monitor-enter(r3)
            java.util.LinkedHashMap r4 = r2.f14911b     // Catch:{ all -> 0x04d1 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ all -> 0x04d1 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x04d1 }
            r5.<init>()     // Catch:{ all -> 0x04d1 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x04d1 }
        L_0x04b2:
            boolean r7 = r4.hasNext()     // Catch:{ all -> 0x04d1 }
            if (r7 == 0) goto L_0x04d4
            java.lang.Object r7 = r4.next()     // Catch:{ all -> 0x04d1 }
            r8 = r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ all -> 0x04d1 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ all -> 0x04d1 }
            com.microsoft.clarity.g.u r8 = (com.microsoft.clarity.g.C0743u) r8     // Catch:{ all -> 0x04d1 }
            java.lang.ref.WeakReference r8 = r8.f14905b     // Catch:{ all -> 0x04d1 }
            java.lang.Object r8 = r8.get()     // Catch:{ all -> 0x04d1 }
            if (r8 != 0) goto L_0x04b2
            r5.add(r7)     // Catch:{ all -> 0x04d1 }
            goto L_0x04b2
        L_0x04d1:
            r0 = move-exception
            goto L_0x0658
        L_0x04d4:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x04d1 }
            int r7 = I7.o.L(r5)     // Catch:{ all -> 0x04d1 }
            r4.<init>(r7)     // Catch:{ all -> 0x04d1 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x04d1 }
        L_0x04e1:
            boolean r7 = r5.hasNext()     // Catch:{ all -> 0x04d1 }
            if (r7 == 0) goto L_0x04ff
            java.lang.Object r7 = r5.next()     // Catch:{ all -> 0x04d1 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ all -> 0x04d1 }
            java.lang.Object r7 = r7.getKey()     // Catch:{ all -> 0x04d1 }
            java.lang.Number r7 = (java.lang.Number) r7     // Catch:{ all -> 0x04d1 }
            int r7 = r7.intValue()     // Catch:{ all -> 0x04d1 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x04d1 }
            r4.add(r7)     // Catch:{ all -> 0x04d1 }
            goto L_0x04e1
        L_0x04ff:
            java.util.Set r4 = I7.n.s0(r4)     // Catch:{ all -> 0x04d1 }
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet     // Catch:{ all -> 0x04d1 }
            r5.<init>()     // Catch:{ all -> 0x04d1 }
            java.util.LinkedHashMap r7 = r2.f14911b     // Catch:{ all -> 0x04d1 }
            java.util.Set r7 = r7.entrySet()     // Catch:{ all -> 0x04d1 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x04d1 }
            r8.<init>()     // Catch:{ all -> 0x04d1 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x04d1 }
        L_0x0517:
            boolean r10 = r7.hasNext()     // Catch:{ all -> 0x04d1 }
            if (r10 == 0) goto L_0x0532
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x04d1 }
            r12 = r10
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ all -> 0x04d1 }
            java.lang.Object r12 = r12.getKey()     // Catch:{ all -> 0x04d1 }
            boolean r12 = r4.contains(r12)     // Catch:{ all -> 0x04d1 }
            if (r12 != 0) goto L_0x0517
            r8.add(r10)     // Catch:{ all -> 0x04d1 }
            goto L_0x0517
        L_0x0532:
            com.microsoft.clarity.g.w r4 = new com.microsoft.clarity.g.w     // Catch:{ all -> 0x04d1 }
            r4.<init>()     // Catch:{ all -> 0x04d1 }
            java.util.List r4 = I7.n.l0(r8, r4)     // Catch:{ all -> 0x04d1 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x04d1 }
            r7 = 0
        L_0x0540:
            boolean r8 = r4.hasNext()     // Catch:{ all -> 0x04d1 }
            if (r8 == 0) goto L_0x056d
            java.lang.Object r8 = r4.next()     // Catch:{ all -> 0x04d1 }
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ all -> 0x04d1 }
            java.lang.Object r10 = r8.getKey()     // Catch:{ all -> 0x04d1 }
            r5.add(r10)     // Catch:{ all -> 0x04d1 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ all -> 0x04d1 }
            com.microsoft.clarity.g.u r8 = (com.microsoft.clarity.g.C0743u) r8     // Catch:{ all -> 0x04d1 }
            android.graphics.Bitmap r8 = r8.f14904a     // Catch:{ all -> 0x04d1 }
            int r8 = r8.getByteCount()     // Catch:{ all -> 0x04d1 }
            int r7 = r7 + r8
            int r8 = r5.size()     // Catch:{ all -> 0x04d1 }
            r10 = 20
            if (r8 < r10) goto L_0x0569
            goto L_0x056d
        L_0x0569:
            r8 = 41943040(0x2800000, float:1.880791E-37)
            if (r7 <= r8) goto L_0x0540
        L_0x056d:
            java.util.LinkedHashMap r4 = r2.f14911b     // Catch:{ all -> 0x04d1 }
            java.util.Set r4 = r4.keySet()     // Catch:{ all -> 0x04d1 }
            java.util.Set r4 = android.support.v4.media.session.i.u(r4, r5)     // Catch:{ all -> 0x04d1 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x04d1 }
        L_0x057b:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x04d1 }
            if (r5 == 0) goto L_0x0595
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x04d1 }
            java.lang.Number r5 = (java.lang.Number) r5     // Catch:{ all -> 0x04d1 }
            int r5 = r5.intValue()     // Catch:{ all -> 0x04d1 }
            java.util.LinkedHashMap r7 = r2.f14911b     // Catch:{ all -> 0x04d1 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x04d1 }
            r7.remove(r5)     // Catch:{ all -> 0x04d1 }
            goto L_0x057b
        L_0x0595:
            monitor-exit(r3)
        L_0x0596:
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r12 = new com.microsoft.clarity.models.viewhierarchy.ViewHierarchy
            java.lang.Object r1 = r1.f20330a
            kotlin.jvm.internal.k.c(r1)
            r17 = r1
            com.microsoft.clarity.models.viewhierarchy.ViewNode r17 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r17
            java.util.LinkedHashSet r1 = r11.f14847h
            java.util.ArrayList r2 = r11.f14846g
            java.util.LinkedHashSet r3 = r11.f14844e
            java.util.LinkedHashSet r4 = r11.f14845f
            com.microsoft.clarity.models.viewhierarchy.EditTextInfo r5 = r11.f14848i
            r14 = r12
            r7 = r15
            r15 = r28
            r18 = r1
            r19 = r32
            r20 = r2
            r21 = r3
            r22 = r4
            r23 = r5
            r14.<init>(r15, r17, r18, r19, r20, r21, r22, r23)
            java.lang.String r1 = "activityRootView"
            kotlin.jvm.internal.k.e(r0, r1)
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x05da }
            r2 = 30
            if (r1 < r2) goto L_0x05dc
            android.view.WindowInsets r0 = r0.getRootWindowInsets()     // Catch:{ Exception -> 0x05da }
            int r1 = android.view.WindowInsets.Type.ime()     // Catch:{ Exception -> 0x05da }
            android.graphics.Insets r0 = r0.getInsets(r1)     // Catch:{ Exception -> 0x05da }
            int r0 = r0.bottom     // Catch:{ Exception -> 0x05da }
            goto L_0x05fe
        L_0x05da:
            r0 = move-exception
            goto L_0x05e5
        L_0x05dc:
            android.view.WindowInsets r0 = r0.getRootWindowInsets()     // Catch:{ Exception -> 0x05da }
            int r0 = r0.getSystemWindowInsetBottom()     // Catch:{ Exception -> 0x05da }
            goto L_0x05fe
        L_0x05e5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Exception in getKeyboardHeight: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.c(r1)
            com.microsoft.clarity.i.k r1 = r9.f14893e
            com.microsoft.clarity.models.telemetry.ErrorType r2 = com.microsoft.clarity.models.telemetry.ErrorType.CalculatingKeyboardHeight
            r1.invoke(r0, r2)
            r0 = 0
        L_0x05fe:
            float r1 = (float) r0
            r2 = r26
            float r3 = (float) r2
            float r1 = r1 / r3
            double r3 = (double) r1
            r10 = 4594572339843380019(0x3fc3333333333333, double:0.15)
            int r1 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x0610
            r22 = r0
            goto L_0x0612
        L_0x0610:
            r22 = 0
        L_0x0612:
            int r0 = r9.f14903p
            android.util.DisplayMetrics r1 = r9.f14894f
            float r1 = r1.density
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = I7.o.L(r24)
            r3.<init>(r4)
            java.util.Iterator r4 = r24.iterator()
        L_0x0625:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x063a
            java.lang.Object r5 = r4.next()
            android.view.Window r5 = (android.view.Window) r5
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
            r6.<init>(r5)
            r3.add(r6)
            goto L_0x0625
        L_0x063a:
            com.microsoft.clarity.models.observers.FramePicture r4 = new com.microsoft.clarity.models.observers.FramePicture
            r10 = r4
            r11 = r7
            r13 = r34
            r14 = r35
            r15 = r36
            r16 = r37
            r17 = r28
            r19 = r32
            r20 = r27
            r21 = r2
            r23 = r0
            r24 = r1
            r25 = r3
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25)
            return r4
        L_0x0658:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.C0741s.a(android.app.Activity, com.microsoft.clarity.models.observers.ScreenMetadata, boolean, boolean, boolean, V7.l, boolean):com.microsoft.clarity.models.observers.FramePicture");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:119:0x026f, code lost:
        if (r8.f14902o.isAssignableFrom(((android.widget.TextView) r1).getParent().getClass()) != false) goto L_0x02b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02b5, code lost:
        if (r9 == r15) goto L_0x02b9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x04ba  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x04e5 A[EDGE_INSN: B:284:0x04e5->B:238:0x04e5 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0197  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.models.viewhierarchy.ViewNode a(android.view.View r38, android.view.ViewGroup r39, boolean r40, boolean r41, com.microsoft.clarity.g.C0731h r42) {
        /*
            r37 = this;
            r8 = r37
            r1 = r38
            r7 = r42
            java.lang.String r0 = "view"
            kotlin.jvm.internal.k.f(r1, r0)
            java.lang.String r0 = "captureContext"
            kotlin.jvm.internal.k.f(r7, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            long r2 = r38.getUniqueDrawingId()
            r4 = 0
            if (r39 != 0) goto L_0x001e
            r10 = 0
            goto L_0x0023
        L_0x001e:
            int r5 = r38.getId()
            r10 = r5
        L_0x0023:
            java.util.LinkedHashMap r5 = r8.f14899l
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            java.lang.Object r9 = r5.get(r6)
            if (r9 != 0) goto L_0x003f
            com.microsoft.clarity.g.i r9 = new com.microsoft.clarity.g.i
            java.lang.Class r11 = r38.getClass()
            java.lang.String r11 = r11.getSimpleName()
            r9.<init>(r0, r11)
            r5.put(r6, r9)
        L_0x003f:
            com.microsoft.clarity.g.i r9 = (com.microsoft.clarity.g.C0732i) r9
            java.lang.String r11 = r9.f14852b
            boolean r5 = r1 instanceof android.webkit.WebView
            float r6 = r38.getAlpha()
            float r9 = r38.getTransitionAlpha()
            float r9 = r9 * r6
            boolean r6 = r7.f14841b
            r15 = 1
            if (r41 == 0) goto L_0x0071
            int r12 = r38.getVisibility()
            if (r12 != 0) goto L_0x0071
            r12 = 0
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 <= 0) goto L_0x0071
            java.lang.Class r9 = r38.getClass()
            java.lang.String r9 = r9.getName()
            java.lang.String r12 = "com.facebook.react.views.modal.ReactModalHostView"
            boolean r9 = r9.equals(r12)
            if (r9 != 0) goto L_0x0071
            r9 = 1
            goto L_0x0072
        L_0x0071:
            r9 = 0
        L_0x0072:
            android.graphics.Point r12 = r7.f14842c
            java.lang.String r13 = "rootViewLocationOnScreen"
            kotlin.jvm.internal.k.f(r12, r13)
            r33 = 0
            if (r9 != 0) goto L_0x007e
            goto L_0x0092
        L_0x007e:
            android.graphics.Rect r13 = new android.graphics.Rect
            r13.<init>()
            boolean r14 = r1.getGlobalVisibleRect(r13)
            if (r14 == 0) goto L_0x0092
            int r14 = r12.x
            int r12 = r12.y
            r13.offset(r14, r12)
            r14 = r13
            goto L_0x0094
        L_0x0092:
            r14 = r33
        L_0x0094:
            if (r9 == 0) goto L_0x009b
            if (r14 == 0) goto L_0x009b
            r22 = 1
            goto L_0x009d
        L_0x009b:
            r22 = 0
        L_0x009d:
            r12 = 2
            if (r5 != 0) goto L_0x00a5
            boolean r9 = r1 instanceof android.widget.TextView
            if (r9 != 0) goto L_0x00a5
            goto L_0x00ab
        L_0x00a5:
            boolean r9 = r1 instanceof android.widget.TextView
            if (r9 == 0) goto L_0x00b0
            if (r22 != 0) goto L_0x00b0
        L_0x00ab:
            r34 = r6
            r6 = r33
            goto L_0x00cf
        L_0x00b0:
            int[] r9 = new int[r12]
            r1.getLocationOnScreen(r9)
            android.graphics.Rect r13 = new android.graphics.Rect
            r12 = r9[r4]
            r4 = r9[r15]
            int r16 = r38.getWidth()
            r34 = r6
            int r6 = r16 + r12
            r9 = r9[r15]
            int r16 = r38.getHeight()
            int r9 = r16 + r9
            r13.<init>(r12, r4, r6, r9)
            r6 = r13
        L_0x00cf:
            com.microsoft.clarity.models.viewhierarchy.ViewNode r4 = new com.microsoft.clarity.models.viewhierarchy.ViewNode
            long r12 = r38.getUniqueDrawingId()
            if (r14 == 0) goto L_0x00dc
            int r9 = r14.left
            r16 = r9
            goto L_0x00de
        L_0x00dc:
            r16 = 0
        L_0x00de:
            if (r14 == 0) goto L_0x00e5
            int r9 = r14.top
            r17 = r9
            goto L_0x00e7
        L_0x00e5:
            r17 = 0
        L_0x00e7:
            if (r14 == 0) goto L_0x00f0
            int r9 = r14.width()
            r18 = r9
            goto L_0x00f2
        L_0x00f0:
            r18 = 0
        L_0x00f2:
            if (r14 == 0) goto L_0x00fb
            int r9 = r14.height()
            r19 = r9
            goto L_0x00fd
        L_0x00fb:
            r19 = 0
        L_0x00fd:
            if (r6 == 0) goto L_0x0104
            int r9 = r6.left
            r20 = r9
            goto L_0x0106
        L_0x0104:
            r20 = 0
        L_0x0106:
            if (r6 == 0) goto L_0x010d
            int r9 = r6.top
            r21 = r9
            goto L_0x010f
        L_0x010d:
            r21 = 0
        L_0x010f:
            int r23 = r38.getWidth()
            int r24 = r38.getHeight()
            boolean r25 = r38.isClickable()
            if (r5 == 0) goto L_0x0128
            com.microsoft.clarity.models.DynamicConfig r9 = r8.f14892d
            boolean r9 = r9.getDisableWebViewCapture()
            if (r9 != 0) goto L_0x0128
            r26 = 1
            goto L_0x012a
        L_0x0128:
            r26 = 0
        L_0x012a:
            android.graphics.drawable.Drawable r9 = r38.getBackground()
            boolean r15 = r9 instanceof android.graphics.drawable.ColorDrawable
            if (r15 == 0) goto L_0x0135
            android.graphics.drawable.ColorDrawable r9 = (android.graphics.drawable.ColorDrawable) r9
            goto L_0x0137
        L_0x0135:
            r9 = r33
        L_0x0137:
            if (r9 == 0) goto L_0x0144
            int r9 = r9.getColor()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r28 = r9
            goto L_0x0146
        L_0x0144:
            r28 = r33
        L_0x0146:
            boolean r15 = r1 instanceof android.widget.TextView
            if (r15 == 0) goto L_0x014e
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            goto L_0x0150
        L_0x014e:
            r9 = r33
        L_0x0150:
            java.lang.String r29 = ""
            r30 = r14
            r14 = 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x016b
            java.lang.CharSequence r9 = r9.getText()
            if (r9 == 0) goto L_0x016b
            java.lang.String r9 = r9.toString()
            if (r9 == 0) goto L_0x016b
            java.lang.String r9 = d8.l.d0(r14, r9)
            r31 = r9
            goto L_0x016d
        L_0x016b:
            r31 = r29
        L_0x016d:
            java.lang.CharSequence r9 = r38.getContentDescription()
            if (r9 == 0) goto L_0x017f
            java.lang.String r9 = r9.toString()
            if (r9 == 0) goto L_0x017f
            java.lang.String r9 = d8.l.d0(r14, r9)
            r29 = r9
        L_0x017f:
            if (r22 == 0) goto L_0x01ae
            boolean r9 = r38.isLaidOut()
            if (r9 != 0) goto L_0x0188
            goto L_0x01ae
        L_0x0188:
            int r9 = com.microsoft.clarity.R.id.clarity_fragment_tag
            java.lang.Object r9 = r1.getTag(r9)
            if (r9 == 0) goto L_0x0197
            java.lang.String r9 = r9.toString()
        L_0x0194:
            r35 = r9
            goto L_0x01b0
        L_0x0197:
            java.lang.Integer r9 = r8.j
            if (r9 == 0) goto L_0x01ae
            int r9 = r9.intValue()
            java.lang.Object r9 = r1.getTag(r9)
            if (r9 == 0) goto L_0x01ae
            java.lang.Class r9 = r9.getClass()
            java.lang.String r9 = r9.getSimpleName()
            goto L_0x0194
        L_0x01ae:
            r35 = r33
        L_0x01b0:
            java.util.LinkedHashMap r9 = r8.f14901n
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r2 = r9.get(r2)
            r32 = r2
            com.microsoft.clarity.models.viewhierarchy.ViewNode r32 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r32
            r9 = r4
            r2 = 2
            r3 = r30
            r14 = r16
            r36 = r15
            r2 = 1
            r15 = r17
            r16 = r18
            r17 = r19
            r18 = r20
            r19 = r21
            r20 = r23
            r21 = r24
            r23 = r25
            r24 = r26
            r25 = r5
            r26 = r28
            r27 = r0
            r28 = r31
            r30 = r40
            r31 = r35
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            boolean r9 = r4.getVisible()
            if (r9 == 0) goto L_0x0578
            boolean r9 = r1 instanceof android.view.ViewGroup
            if (r9 != 0) goto L_0x02b9
            java.util.LinkedHashMap r9 = r8.f14898k
            long r10 = r4.getRenderNodeId()
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            boolean r9 = r9.containsKey(r10)
            if (r9 != 0) goto L_0x0220
            i5.c r9 = new i5.c
            r9.<init>(r0, r8, r4)
            java.util.LinkedHashMap r10 = r8.f14898k
            long r11 = r4.getRenderNodeId()
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            com.microsoft.clarity.g.j r12 = new com.microsoft.clarity.g.j
            r12.<init>(r0, r3, r6, r9)
            r10.put(r11, r12)
            android.view.ViewTreeObserver r0 = r38.getViewTreeObserver()
            r0.addOnDrawListener(r9)
        L_0x0220:
            java.util.LinkedHashMap r0 = r8.f14898k
            long r9 = r4.getRenderNodeId()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.Object r0 = r0.get(r9)
            com.microsoft.clarity.g.j r0 = (com.microsoft.clarity.g.C0733j) r0
            if (r0 == 0) goto L_0x02b7
            boolean r0 = r0.f14860b
            if (r0 != 0) goto L_0x02b7
            if (r36 == 0) goto L_0x02b9
            if (r3 == 0) goto L_0x02b9
            if (r6 != 0) goto L_0x023e
            goto L_0x02b9
        L_0x023e:
            java.util.LinkedHashMap r0 = r8.f14898k
            long r9 = r4.getRenderNodeId()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.Object r0 = r0.get(r9)
            com.microsoft.clarity.g.j r0 = (com.microsoft.clarity.g.C0733j) r0
            if (r0 != 0) goto L_0x0251
            goto L_0x02b7
        L_0x0251:
            com.microsoft.clarity.ClarityConfig r9 = r8.f14890b
            boolean r9 = r9.isReactNative$sdk_prodRelease()
            if (r9 == 0) goto L_0x025a
            goto L_0x02b7
        L_0x025a:
            java.lang.Class r9 = r8.f14902o
            if (r9 == 0) goto L_0x0272
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            android.view.ViewParent r9 = r9.getParent()
            java.lang.Class r9 = r9.getClass()
            java.lang.Class r10 = r8.f14902o
            boolean r9 = r10.isAssignableFrom(r9)
            if (r9 == 0) goto L_0x0272
            goto L_0x02b7
        L_0x0272:
            android.graphics.Rect r9 = r0.f14861c
            android.graphics.Rect r10 = r0.f14862d
            boolean r9 = kotlin.jvm.internal.k.a(r9, r10)
            if (r9 == 0) goto L_0x027d
            goto L_0x02b9
        L_0x027d:
            android.graphics.Rect r9 = r0.f14861c
            if (r9 != 0) goto L_0x0282
            goto L_0x02b7
        L_0x0282:
            android.graphics.Rect r0 = r0.f14862d
            if (r0 != 0) goto L_0x0287
            goto L_0x02b7
        L_0x0287:
            int r10 = r9.top
            int r11 = r0.top
            int r10 = r10 - r11
            int r11 = r9.left
            int r12 = r0.left
            int r11 = r11 - r12
            int r12 = r9.bottom
            int r13 = r0.bottom
            int r12 = r12 - r13
            int r9 = r9.right
            int r0 = r0.right
            int r9 = r9 - r0
            int r0 = r3.top
            int r13 = r6.top
            int r0 = r0 - r13
            int r13 = r3.left
            int r14 = r6.left
            int r13 = r13 - r14
            int r14 = r3.bottom
            int r15 = r6.bottom
            int r14 = r14 - r15
            int r15 = r3.right
            int r2 = r6.right
            int r15 = r15 - r2
            if (r10 != r0) goto L_0x02b7
            if (r11 != r13) goto L_0x02b7
            if (r12 != r14) goto L_0x02b7
            if (r9 == r15) goto L_0x02b9
        L_0x02b7:
            r34 = 1
        L_0x02b9:
            java.lang.String r0 = r4.getFragmentName()
            if (r0 == 0) goto L_0x02cb
            java.util.LinkedHashSet r0 = r7.f14847h
            java.lang.String r2 = r4.getFragmentName()
            kotlin.jvm.internal.k.c(r2)
            r0.add(r2)
        L_0x02cb:
            boolean r0 = r1 instanceof android.widget.EditText
            r2 = 35
            java.lang.String r9 = "View "
            if (r0 == 0) goto L_0x02d5
            goto L_0x03ef
        L_0x02d5:
            com.microsoft.clarity.ClarityConfig r0 = r8.f14890b
            com.microsoft.clarity.models.ApplicationFramework r0 = r0.getApplicationFramework()
            int[] r10 = com.microsoft.clarity.g.C0734k.f14865a
            int r0 = r0.ordinal()
            r0 = r10[r0]
            r10 = -1
            r11 = 1
            if (r0 == r11) goto L_0x0323
            r11 = 2
            if (r0 == r11) goto L_0x02ec
            goto L_0x0429
        L_0x02ec:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getMaskedIds()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x02fe
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x02fe
            goto L_0x0429
        L_0x02fe:
            java.util.Iterator r0 = r0.iterator()
        L_0x0302:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0429
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r38.getTag()
            if (r12 == 0) goto L_0x0319
            java.lang.String r12 = r12.toString()
            goto L_0x031b
        L_0x0319:
            r12 = r33
        L_0x031b:
            boolean r11 = kotlin.jvm.internal.k.a(r12, r11)
            if (r11 == 0) goto L_0x0302
            goto L_0x03ef
        L_0x0323:
            java.util.LinkedHashSet r0 = r8.f14895g
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x0330
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x0330
            goto L_0x034c
        L_0x0330:
            java.util.Iterator r0 = r0.iterator()
        L_0x0334:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x034c
            java.lang.Object r11 = r0.next()
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11
            java.lang.Object r11 = r11.get()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r1)
            if (r11 == 0) goto L_0x0334
            goto L_0x03ef
        L_0x034c:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getMaskedClasses()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x035d
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x035d
            goto L_0x0392
        L_0x035d:
            java.util.Iterator r0 = r0.iterator()
        L_0x0361:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0392
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r4.getType()
            boolean r12 = kotlin.jvm.internal.k.a(r11, r12)
            if (r12 != 0) goto L_0x03ef
            java.lang.Class r12 = r38.getClass()
            java.lang.String r12 = r12.getName()
            boolean r12 = kotlin.jvm.internal.k.a(r11, r12)
            if (r12 != 0) goto L_0x03ef
            int r12 = com.microsoft.clarity.R.id.clarity_tag
            java.lang.Object r12 = r1.getTag(r12)
            boolean r11 = kotlin.jvm.internal.k.a(r11, r12)
            if (r11 == 0) goto L_0x0361
            goto L_0x03ef
        L_0x0392:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getMaskedFragments()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x03a3
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x03a3
            goto L_0x03be
        L_0x03a3:
            java.util.Iterator r0 = r0.iterator()
        L_0x03a7:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x03be
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r4.getFragmentName()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r12)
            if (r11 == 0) goto L_0x03a7
            goto L_0x03ef
        L_0x03be:
            int r0 = r38.getId()
            if (r0 == r10) goto L_0x0429
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.List r0 = r0.getMaskedViewIds()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x03d5
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x03d5
            goto L_0x0429
        L_0x03d5:
            java.util.Iterator r0 = r0.iterator()
        L_0x03d9:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0429
            java.lang.Object r11 = r0.next()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            int r12 = r38.getId()
            if (r11 != r12) goto L_0x03d9
        L_0x03ef:
            com.microsoft.clarity.models.LogLevel r0 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            java.lang.String r9 = r4.getType()
            r0.append(r9)
            r0.append(r2)
            int r2 = r4.getId()
            r0.append(r2)
            java.lang.String r2 = " should be masked."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
            r0 = 1
            r4.setMasked(r0)
            if (r5 != 0) goto L_0x0578
            java.util.LinkedHashSet r0 = r7.f14844e
            long r9 = r4.getRenderNodeId()
            int r2 = (int) r9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
            goto L_0x0578
        L_0x0429:
            com.microsoft.clarity.ClarityConfig r0 = r8.f14890b
            com.microsoft.clarity.models.ApplicationFramework r0 = r0.getApplicationFramework()
            int[] r11 = com.microsoft.clarity.g.C0734k.f14865a
            int r0 = r0.ordinal()
            r0 = r11[r0]
            r11 = 1
            if (r0 == r11) goto L_0x0476
            r11 = 2
            if (r0 == r11) goto L_0x043f
            goto L_0x0578
        L_0x043f:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getUnmaskedIds()
            boolean r10 = r0 instanceof java.util.Collection
            if (r10 == 0) goto L_0x0451
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L_0x0451
            goto L_0x0578
        L_0x0451:
            java.util.Iterator r0 = r0.iterator()
        L_0x0455:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x0578
            java.lang.Object r10 = r0.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r38.getTag()
            if (r11 == 0) goto L_0x046c
            java.lang.String r11 = r11.toString()
            goto L_0x046e
        L_0x046c:
            r11 = r33
        L_0x046e:
            boolean r10 = kotlin.jvm.internal.k.a(r11, r10)
            if (r10 == 0) goto L_0x0455
            goto L_0x0542
        L_0x0476:
            java.util.LinkedHashSet r0 = r8.f14896h
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x0483
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x0483
            goto L_0x049f
        L_0x0483:
            java.util.Iterator r0 = r0.iterator()
        L_0x0487:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x049f
            java.lang.Object r11 = r0.next()
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11
            java.lang.Object r11 = r11.get()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r1)
            if (r11 == 0) goto L_0x0487
            goto L_0x0542
        L_0x049f:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getUnmaskedClasses()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x04b0
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x04b0
            goto L_0x04e5
        L_0x04b0:
            java.util.Iterator r0 = r0.iterator()
        L_0x04b4:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x04e5
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r4.getType()
            boolean r12 = kotlin.jvm.internal.k.a(r11, r12)
            if (r12 != 0) goto L_0x0542
            java.lang.Class r12 = r38.getClass()
            java.lang.String r12 = r12.getName()
            boolean r12 = kotlin.jvm.internal.k.a(r11, r12)
            if (r12 != 0) goto L_0x0542
            int r12 = com.microsoft.clarity.R.id.clarity_tag
            java.lang.Object r12 = r1.getTag(r12)
            boolean r11 = kotlin.jvm.internal.k.a(r11, r12)
            if (r11 == 0) goto L_0x04b4
            goto L_0x0542
        L_0x04e5:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.Set r0 = r0.getUnmaskedFragments()
            boolean r11 = r0 instanceof java.util.Collection
            if (r11 == 0) goto L_0x04f6
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x04f6
            goto L_0x0511
        L_0x04f6:
            java.util.Iterator r0 = r0.iterator()
        L_0x04fa:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0511
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r4.getFragmentName()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r12)
            if (r11 == 0) goto L_0x04fa
            goto L_0x0542
        L_0x0511:
            int r0 = r38.getId()
            if (r0 == r10) goto L_0x0578
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            java.util.List r0 = r0.getUnmaskedViewIds()
            boolean r10 = r0 instanceof java.util.Collection
            if (r10 == 0) goto L_0x0528
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L_0x0528
            goto L_0x0578
        L_0x0528:
            java.util.Iterator r0 = r0.iterator()
        L_0x052c:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x0578
            java.lang.Object r10 = r0.next()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r11 = r38.getId()
            if (r10 != r11) goto L_0x052c
        L_0x0542:
            com.microsoft.clarity.models.LogLevel r0 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            java.lang.String r9 = r4.getType()
            r0.append(r9)
            r0.append(r2)
            int r2 = r4.getId()
            r0.append(r2)
            java.lang.String r2 = " should be unmasked."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
            r10 = 0
            r4.setMasked(r10)
            java.util.LinkedHashSet r0 = r7.f14845f
            long r9 = r4.getRenderNodeId()
            int r2 = (int) r9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
        L_0x0578:
            if (r5 == 0) goto L_0x05a6
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14892d
            boolean r0 = r0.getDisableWebViewCapture()
            if (r0 != 0) goto L_0x05a6
            java.util.ArrayList r0 = r7.f14846g
            com.microsoft.clarity.models.viewhierarchy.WebViewData r2 = new com.microsoft.clarity.models.viewhierarchy.WebViewData
            java.lang.ref.WeakReference r10 = new java.lang.ref.WeakReference
            r10.<init>(r1)
            int r11 = r38.hashCode()
            r5 = r1
            android.webkit.WebView r5 = (android.webkit.WebView) r5
            long r12 = r5.getUniqueDrawingId()
            boolean r14 = r4.isMasked()
            r17 = 0
            r15 = 0
            r16 = 16
            r9 = r2
            r9.<init>(r10, r11, r12, r14, r15, r16, r17)
            r0.add(r2)
        L_0x05a6:
            r0 = r37
            r1 = r38
            r2 = r39
            r13 = r3
            r3 = r4
            r9 = r4
            r4 = r34
            r5 = r13
            r7 = r42
            r0.a((android.view.View) r1, (android.view.ViewGroup) r2, (com.microsoft.clarity.models.viewhierarchy.ViewNode) r3, (boolean) r4, (android.graphics.Rect) r5, (android.graphics.Rect) r6, (com.microsoft.clarity.g.C0731h) r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.C0741s.a(android.view.View, android.view.ViewGroup, boolean, boolean, com.microsoft.clarity.g.h):com.microsoft.clarity.models.viewhierarchy.ViewNode");
    }

    public static final void a(WeakReference weakReference, C0741s sVar, ViewNode viewNode) {
        C0733j jVar;
        k.f(weakReference, "$viewWeakRef");
        k.f(sVar, "this$0");
        k.f(viewNode, "$node");
        View view = (View) weakReference.get();
        if (view != null && view.isDirty() && (jVar = (C0733j) sVar.f14898k.get(Long.valueOf(viewNode.getRenderNodeId()))) != null) {
            jVar.f14860b = true;
        }
    }

    public static ArrayList a(ViewGroup viewGroup) {
        try {
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildDrawingOrder(i6));
                int i9 = i6;
                while (i9 > 0 && ((View) arrayList.get(i9 - 1)).getZ() > childAt.getZ()) {
                    i9--;
                }
                k.e(childAt, "childToDraw");
                arrayList.add(i9, childAt);
            }
            return arrayList;
        } catch (Exception unused) {
            int childCount2 = viewGroup.getChildCount();
            ArrayList arrayList2 = new ArrayList(childCount2);
            for (int i10 = 0; i10 < childCount2; i10++) {
                View childAt2 = viewGroup.getChildAt(i10);
                k.e(childAt2, "viewGroup.getChildAt(i)");
                arrayList2.add(childAt2);
            }
            if (arrayList2.size() > 1) {
                q.O(arrayList2, new C0739p());
            }
            return arrayList2;
        }
    }

    public final void a() {
        ViewTreeObserver viewTreeObserver;
        LinkedHashMap linkedHashMap = this.f14898k;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry key : linkedHashMap.entrySet()) {
            arrayList.add(Long.valueOf(((Number) key.getKey()).longValue()));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            C0733j jVar = (C0733j) this.f14898k.get(Long.valueOf(longValue));
            if (jVar != null) {
                View view = (View) jVar.f14859a.get();
                if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                    viewTreeObserver.removeOnDrawListener(jVar.f14863e);
                }
                this.f14898k.remove(Long.valueOf(longValue));
            }
        }
        this.f14899l.clear();
        this.f14900m = 0;
        this.f14901n.clear();
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01d5 A[SYNTHETIC, Splitter:B:68:0x01d5] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r20, android.view.ViewGroup r21, com.microsoft.clarity.models.viewhierarchy.ViewNode r22, boolean r23, android.graphics.Rect r24, android.graphics.Rect r25, com.microsoft.clarity.g.C0731h r26) {
        /*
            r19 = this;
            r7 = r19
            r0 = r20
            r8 = r22
            r9 = r24
            r10 = r26
            r11 = 0
            r1 = 1
            java.lang.String r2 = "view"
            kotlin.jvm.internal.k.f(r0, r2)
            java.lang.String r2 = "node"
            kotlin.jvm.internal.k.f(r8, r2)
            java.lang.String r2 = "captureContext"
            kotlin.jvm.internal.k.f(r10, r2)
            com.microsoft.clarity.g.a r6 = r10.f14840a
            float r2 = r20.getAlpha()
            float r3 = r20.getTransitionAlpha()
            float r3 = r3 * r2
            int r2 = r6.getSaveCount()
            int r4 = r20.getScrollX()
            float r4 = (float) r4
            int r5 = r20.getScrollY()
            float r5 = (float) r5
            r15 = 999992(0xf4238, float:1.401287E-39)
            boolean r12 = r22.getVisible()     // Catch:{ all -> 0x007a }
            if (r12 == 0) goto L_0x011c
            long r12 = r22.getRenderNodeId()     // Catch:{ all -> 0x007a }
            int r13 = (int) r12     // Catch:{ all -> 0x007a }
            r6.save()     // Catch:{ all -> 0x007a }
            android.graphics.Rect r12 = new android.graphics.Rect     // Catch:{ all -> 0x007a }
            r14 = 999991(0xf4237, float:1.401286E-39)
            r12.<init>(r13, r13, r14, r14)     // Catch:{ all -> 0x007a }
            r6.clipRect(r12)     // Catch:{ all -> 0x007a }
            r6.restore()     // Catch:{ all -> 0x007a }
            int r2 = r6.save()     // Catch:{ all -> 0x007a }
            int r12 = r20.getLeft()     // Catch:{ all -> 0x007a }
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r12 = r12 - r4
            int r13 = r20.getTop()     // Catch:{ all -> 0x007a }
            float r13 = (float) r13     // Catch:{ all -> 0x007a }
            float r13 = r13 - r5
            r6.translate(r12, r13)     // Catch:{ all -> 0x007a }
            android.graphics.Matrix r12 = new android.graphics.Matrix     // Catch:{ all -> 0x007a }
            android.graphics.Matrix r13 = r20.getMatrix()     // Catch:{ all -> 0x007a }
            r12.<init>(r13)     // Catch:{ all -> 0x007a }
            android.graphics.Matrix r13 = r20.getAnimationMatrix()     // Catch:{ all -> 0x007a }
            if (r13 == 0) goto L_0x0081
            r12.postConcat(r13)     // Catch:{ all -> 0x007a }
            goto L_0x0081
        L_0x007a:
            r0 = move-exception
            r15 = r6
        L_0x007c:
            r3 = 999992(0xf4238, float:1.401287E-39)
            goto L_0x0333
        L_0x0081:
            boolean r13 = r12.isIdentity()     // Catch:{ all -> 0x007a }
            if (r13 != 0) goto L_0x009c
            int r13 = r20.getScrollX()     // Catch:{ all -> 0x007a }
            float r13 = (float) r13     // Catch:{ all -> 0x007a }
            r6.translate(r13, r5)     // Catch:{ all -> 0x007a }
            r6.concat(r12)     // Catch:{ all -> 0x007a }
            int r12 = r20.getScrollX()     // Catch:{ all -> 0x007a }
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r12 = -r12
            float r13 = -r5
            r6.translate(r12, r13)     // Catch:{ all -> 0x007a }
        L_0x009c:
            r12 = 1065353216(0x3f800000, float:1.0)
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 >= 0) goto L_0x00c2
            int r12 = r20.getWidth()     // Catch:{ all -> 0x007a }
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r17 = r4 + r12
            int r12 = r20.getHeight()     // Catch:{ all -> 0x007a }
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r18 = r5 + r12
            r12 = 255(0xff, float:3.57E-43)
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r3 = r3 * r12
            int r3 = (int) r3     // Catch:{ all -> 0x007a }
            r12 = r6
            r13 = r4
            r14 = r5
            r15 = r17
            r16 = r18
            r17 = r3
            r12.saveLayerAlpha(r13, r14, r15, r16, r17)     // Catch:{ all -> 0x007a }
        L_0x00c2:
            if (r21 == 0) goto L_0x00d9
            boolean r3 = r21.getClipChildren()     // Catch:{ all -> 0x007a }
            if (r3 != r1) goto L_0x00d9
            int r3 = r20.getWidth()     // Catch:{ all -> 0x007a }
            float r3 = (float) r3     // Catch:{ all -> 0x007a }
            float r3 = r3 + r4
            int r12 = r20.getHeight()     // Catch:{ all -> 0x007a }
            float r12 = (float) r12     // Catch:{ all -> 0x007a }
            float r12 = r12 + r5
            r6.clipRect(r4, r5, r3, r12)     // Catch:{ all -> 0x007a }
        L_0x00d9:
            android.graphics.Rect r3 = r20.getClipBounds()     // Catch:{ all -> 0x007a }
            if (r3 == 0) goto L_0x00e6
            android.graphics.Rect r3 = r20.getClipBounds()     // Catch:{ all -> 0x007a }
            r6.clipRect(r3)     // Catch:{ all -> 0x007a }
        L_0x00e6:
            boolean r3 = r0 instanceof android.view.ViewGroup     // Catch:{ all -> 0x007a }
            if (r3 == 0) goto L_0x011c
            boolean r3 = r0 instanceof android.webkit.WebView     // Catch:{ all -> 0x007a }
            if (r3 != 0) goto L_0x011c
            java.util.HashMap r3 = com.microsoft.clarity.q.p.f15429a     // Catch:{ all -> 0x007a }
            java.lang.String r3 = "android.view.View"
            java.lang.String r12 = "onDraw"
            java.lang.Class[] r13 = new java.lang.Class[r1]     // Catch:{ all -> 0x007a }
            java.lang.Class<android.graphics.Canvas> r14 = android.graphics.Canvas.class
            r13[r11] = r14     // Catch:{ all -> 0x007a }
            com.microsoft.clarity.q.n r14 = new com.microsoft.clarity.q.n     // Catch:{ all -> 0x007a }
            r14.<init>(r3, r12, r13)     // Catch:{ all -> 0x007a }
            java.lang.Object r14 = r14.invoke()     // Catch:{ Exception -> 0x0104 }
            goto L_0x0105
        L_0x0104:
            r14 = 0
        L_0x0105:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x007a }
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch:{ all -> 0x007a }
            android.graphics.drawable.Drawable r3 = r3.getBackground()     // Catch:{ all -> 0x007a }
            if (r3 == 0) goto L_0x0113
            r3.draw(r6)     // Catch:{ all -> 0x007a }
        L_0x0113:
            if (r14 == 0) goto L_0x011c
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x007a }
            r1[r11] = r6     // Catch:{ all -> 0x007a }
            r14.invoke(r0, r1)     // Catch:{ all -> 0x007a }
        L_0x011c:
            r12 = r2
            boolean r1 = r0 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0330 }
            if (r1 == 0) goto L_0x01ce
            boolean r1 = r0 instanceof android.webkit.WebView     // Catch:{ all -> 0x017f }
            if (r1 != 0) goto L_0x01ce
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch:{ all -> 0x017f }
            boolean r1 = r1.getClipToPadding()     // Catch:{ all -> 0x017f }
            if (r1 == 0) goto L_0x0184
            int r1 = r6.save()     // Catch:{ all -> 0x017f }
            r2 = r0
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x017f }
            int r2 = r2.getPaddingLeft()     // Catch:{ all -> 0x017f }
            float r2 = (float) r2     // Catch:{ all -> 0x017f }
            float r2 = r2 + r4
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch:{ all -> 0x017f }
            int r3 = r3.getPaddingTop()     // Catch:{ all -> 0x017f }
            float r3 = (float) r3     // Catch:{ all -> 0x017f }
            float r3 = r3 + r5
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getRight()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r4 = r4 + r13
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getLeft()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r4 = r4 - r13
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getPaddingRight()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r4 = r4 - r13
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getBottom()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r5 = r5 + r13
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getTop()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r5 = r5 - r13
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13     // Catch:{ all -> 0x017f }
            int r13 = r13.getPaddingBottom()     // Catch:{ all -> 0x017f }
            float r13 = (float) r13     // Catch:{ all -> 0x017f }
            float r5 = r5 - r13
            r6.clipRect(r2, r3, r4, r5)     // Catch:{ all -> 0x017f }
            r13 = r1
            goto L_0x0185
        L_0x017f:
            r0 = move-exception
            r15 = r6
        L_0x0181:
            r2 = r12
            goto L_0x007c
        L_0x0184:
            r13 = 0
        L_0x0185:
            com.microsoft.clarity.g.g r1 = r7.f14897i     // Catch:{ all -> 0x017f }
            r2 = r0
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x017f }
            r1.getClass()     // Catch:{ all -> 0x017f }
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch:{ all -> 0x017f }
            java.util.ArrayList r1 = a(r1)     // Catch:{ all -> 0x017f }
            java.util.Iterator r14 = r1.iterator()     // Catch:{ all -> 0x017f }
        L_0x0198:
            boolean r1 = r14.hasNext()     // Catch:{ all -> 0x017f }
            if (r1 == 0) goto L_0x01c0
            java.lang.Object r1 = r14.next()     // Catch:{ all -> 0x017f }
            r2 = r1
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x017f }
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch:{ all -> 0x017f }
            boolean r4 = r22.isMasked()     // Catch:{ all -> 0x017f }
            boolean r5 = r22.getVisible()     // Catch:{ all -> 0x017f }
            r1 = r19
            r15 = r6
            r6 = r26
            com.microsoft.clarity.models.viewhierarchy.ViewNode r1 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x01be }
            r8.addChildView(r1)     // Catch:{ all -> 0x01be }
            r6 = r15
            goto L_0x0198
        L_0x01be:
            r0 = move-exception
            goto L_0x0181
        L_0x01c0:
            r15 = r6
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch:{ all -> 0x01be }
            boolean r1 = r1.getClipToPadding()     // Catch:{ all -> 0x01be }
            if (r1 == 0) goto L_0x01cf
            r15.restoreToCount(r13)     // Catch:{ all -> 0x01be }
            goto L_0x01cf
        L_0x01ce:
            r15 = r6
        L_0x01cf:
            boolean r1 = r22.getVisible()     // Catch:{ all -> 0x032a }
            if (r1 == 0) goto L_0x030a
            boolean r1 = r0 instanceof android.webkit.WebView     // Catch:{ all -> 0x01be }
            if (r1 == 0) goto L_0x0244
            com.microsoft.clarity.models.DynamicConfig r1 = r7.f14892d     // Catch:{ all -> 0x01be }
            boolean r1 = r1.getDisableWebViewCapture()     // Catch:{ all -> 0x01be }
            if (r1 != 0) goto L_0x0216
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch:{ all -> 0x01be }
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x01be }
            java.lang.String r0 = r0.getName()     // Catch:{ all -> 0x01be }
            java.lang.String r1 = "com.google.android.gms.ads.internal.webview"
            boolean r0 = d8.s.A(r0, r1, r11)     // Catch:{ all -> 0x01be }
            if (r0 != 0) goto L_0x0216
            long r0 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            int r1 = (int) r0     // Catch:{ all -> 0x01be }
            r15.save()     // Catch:{ all -> 0x01be }
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r2 = 999997(0xf423d, float:1.401294E-39)
            r0.<init>(r1, r1, r2, r2)     // Catch:{ all -> 0x01be }
            r15.clipRect(r0)     // Catch:{ all -> 0x01be }
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r2 = 999998(0xf423e, float:1.401296E-39)
            r0.<init>(r1, r1, r2, r2)     // Catch:{ all -> 0x01be }
            r15.clipRect(r0)     // Catch:{ all -> 0x01be }
            r15.restore()     // Catch:{ all -> 0x01be }
            goto L_0x030a
        L_0x0216:
            long r0 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            int r1 = (int) r0     // Catch:{ all -> 0x01be }
            int r0 = r22.getWidth()     // Catch:{ all -> 0x01be }
            int r2 = r22.getHeight()     // Catch:{ all -> 0x01be }
            r15.save()     // Catch:{ all -> 0x01be }
            android.graphics.Rect r3 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r4 = 999993(0xf4239, float:1.401289E-39)
            r3.<init>(r1, r1, r4, r4)     // Catch:{ all -> 0x01be }
            r15.clipRect(r3)     // Catch:{ all -> 0x01be }
            r15.clipRect(r11, r11, r0, r2)     // Catch:{ all -> 0x01be }
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r2 = 999994(0xf423a, float:1.40129E-39)
            r0.<init>(r1, r1, r2, r2)     // Catch:{ all -> 0x01be }
            r15.clipRect(r0)     // Catch:{ all -> 0x01be }
            r15.restore()     // Catch:{ all -> 0x01be }
            goto L_0x030a
        L_0x0244:
            boolean r1 = r0 instanceof android.view.ViewGroup     // Catch:{ all -> 0x01be }
            if (r1 == 0) goto L_0x024d
            r0.onDrawForeground(r15)     // Catch:{ all -> 0x01be }
            goto L_0x030a
        L_0x024d:
            boolean r1 = r0 instanceof android.view.SurfaceView     // Catch:{ all -> 0x01be }
            if (r1 != 0) goto L_0x030a
            java.util.LinkedHashMap r1 = r7.f14898k     // Catch:{ all -> 0x01be }
            long r2 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x01be }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x01be }
            com.microsoft.clarity.g.j r1 = (com.microsoft.clarity.g.C0733j) r1     // Catch:{ all -> 0x01be }
            if (r1 != 0) goto L_0x0264
            goto L_0x026a
        L_0x0264:
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01be }
            r1.f14864f = r2     // Catch:{ all -> 0x01be }
        L_0x026a:
            if (r23 != 0) goto L_0x0284
            long r0 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            int r1 = (int) r0     // Catch:{ all -> 0x01be }
            r15.save()     // Catch:{ all -> 0x01be }
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r2 = 999988(0xf4234, float:1.401282E-39)
            r0.<init>(r1, r1, r2, r2)     // Catch:{ all -> 0x01be }
            r15.clipRect(r0)     // Catch:{ all -> 0x01be }
            r15.restore()     // Catch:{ all -> 0x01be }
            goto L_0x030a
        L_0x0284:
            long r1 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            int r2 = (int) r1     // Catch:{ all -> 0x01be }
            r15.save()     // Catch:{ all -> 0x01be }
            android.graphics.Rect r1 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r3 = 999989(0xf4235, float:1.401283E-39)
            r1.<init>(r2, r2, r3, r3)     // Catch:{ all -> 0x01be }
            r15.clipRect(r1)     // Catch:{ all -> 0x01be }
            r15.restore()     // Catch:{ all -> 0x01be }
            long r1 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x01be }
            r15.f14805c = r1     // Catch:{ all -> 0x01be }
            r0.draw(r15)     // Catch:{ all -> 0x0304 }
            r1 = 0
            r15.f14805c = r1     // Catch:{ all -> 0x01be }
            long r0 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            int r1 = (int) r0     // Catch:{ all -> 0x01be }
            r15.save()     // Catch:{ all -> 0x01be }
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x01be }
            r2 = 999990(0xf4236, float:1.401284E-39)
            r0.<init>(r1, r1, r2, r2)     // Catch:{ all -> 0x01be }
            r15.clipRect(r0)     // Catch:{ all -> 0x01be }
            r15.restore()     // Catch:{ all -> 0x01be }
            java.util.LinkedHashMap r0 = r7.f14898k     // Catch:{ all -> 0x01be }
            long r1 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x01be }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x01be }
            com.microsoft.clarity.g.j r0 = (com.microsoft.clarity.g.C0733j) r0     // Catch:{ all -> 0x01be }
            if (r0 != 0) goto L_0x02d3
            goto L_0x02d5
        L_0x02d3:
            r0.f14860b = r11     // Catch:{ all -> 0x01be }
        L_0x02d5:
            java.util.LinkedHashMap r0 = r7.f14898k     // Catch:{ all -> 0x01be }
            long r1 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x01be }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x01be }
            com.microsoft.clarity.g.j r0 = (com.microsoft.clarity.g.C0733j) r0     // Catch:{ all -> 0x01be }
            if (r0 != 0) goto L_0x02e8
            goto L_0x02ec
        L_0x02e8:
            r1 = r25
            r0.f14862d = r1     // Catch:{ all -> 0x01be }
        L_0x02ec:
            if (r9 == 0) goto L_0x030a
            java.util.LinkedHashMap r0 = r7.f14898k     // Catch:{ all -> 0x01be }
            long r1 = r22.getRenderNodeId()     // Catch:{ all -> 0x01be }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x01be }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x01be }
            com.microsoft.clarity.g.j r0 = (com.microsoft.clarity.g.C0733j) r0     // Catch:{ all -> 0x01be }
            if (r0 != 0) goto L_0x0301
            goto L_0x030a
        L_0x0301:
            r0.f14861c = r9     // Catch:{ all -> 0x01be }
            goto L_0x030a
        L_0x0304:
            r0 = move-exception
            r1 = 0
            r2 = r0
            r15.f14805c = r1     // Catch:{ all -> 0x01be }
            throw r2     // Catch:{ all -> 0x01be }
        L_0x030a:
            boolean r0 = r22.getVisible()
            if (r0 == 0) goto L_0x0329
            r15.restoreToCount(r12)
            long r0 = r22.getRenderNodeId()
            int r1 = (int) r0
            r15.save()
            android.graphics.Rect r0 = new android.graphics.Rect
            r3 = 999992(0xf4238, float:1.401287E-39)
            r0.<init>(r1, r1, r3, r3)
            r15.clipRect(r0)
            r15.restore()
        L_0x0329:
            return
        L_0x032a:
            r0 = move-exception
        L_0x032b:
            r3 = 999992(0xf4238, float:1.401287E-39)
            r2 = r12
            goto L_0x0333
        L_0x0330:
            r0 = move-exception
            r15 = r6
            goto L_0x032b
        L_0x0333:
            boolean r1 = r22.getVisible()
            if (r1 == 0) goto L_0x034f
            r15.restoreToCount(r2)
            long r1 = r22.getRenderNodeId()
            int r2 = (int) r1
            r15.save()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r2, r2, r3, r3)
            r15.clipRect(r1)
            r15.restore()
        L_0x034f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.C0741s.a(android.view.View, android.view.ViewGroup, com.microsoft.clarity.models.viewhierarchy.ViewNode, boolean, android.graphics.Rect, android.graphics.Rect, com.microsoft.clarity.g.h):void");
    }
}
