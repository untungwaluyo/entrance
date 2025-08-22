package com.microsoft.clarity.i;

import V7.a;
import android.app.Activity;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* renamed from: com.microsoft.clarity.i.m  reason: case insensitive filesystem */
public final class C0761m extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14994a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f14995b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f14996c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f14997d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0761m(r rVar, boolean z9, Activity activity, t tVar) {
        super(0);
        this.f14994a = rVar;
        this.f14995b = z9;
        this.f14996c = activity;
        this.f14997d = tVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x043c A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r16 = this;
            r1 = r16
            com.microsoft.clarity.i.r r0 = r1.f14994a
            r0.c()
            com.microsoft.clarity.i.r r0 = r1.f14994a
            java.lang.Object r2 = r0.f15013A
            monitor-enter(r2)
            boolean r3 = r0.f15014B     // Catch:{ all -> 0x043e }
            monitor-exit(r2)
            r2 = 0
            r4 = 1
            if (r3 != 0) goto L_0x0019
            boolean r3 = r1.f14995b
            if (r3 != 0) goto L_0x0019
            r3 = 0
            goto L_0x001a
        L_0x0019:
            r3 = 1
        L_0x001a:
            r0.a((boolean) r3)
            com.microsoft.clarity.i.r r0 = r1.f14994a
            com.microsoft.clarity.g.s r5 = r0.f15029n
            android.app.Activity r6 = r1.f14996c
            kotlin.jvm.internal.t r3 = r1.f14997d
            java.lang.Object r3 = r3.f20330a
            r7 = r3
            com.microsoft.clarity.models.observers.ScreenMetadata r7 = (com.microsoft.clarity.models.observers.ScreenMetadata) r7
            com.microsoft.clarity.ClarityConfig r3 = r0.f15018b
            boolean r3 = r3.isReactNative$sdk_prodRelease()
            if (r3 == 0) goto L_0x0034
            goto L_0x00bc
        L_0x0034:
            java.lang.Class r3 = r6.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Class r8 = r6.getClass()
            kotlin.jvm.internal.d r8 = kotlin.jvm.internal.u.a(r8)
            java.lang.String r8 = r8.d()
            java.lang.String[] r3 = new java.lang.String[]{r3, r8}
            java.util.Set r3 = I7.m.l0(r3)
            com.microsoft.clarity.models.DynamicConfig r8 = r0.f15019c
            com.microsoft.clarity.models.MaskingMode r8 = r8.getMaskingMode()
            int[] r9 = com.microsoft.clarity.i.C0753e.f14981a
            int r8 = r8.ordinal()
            r8 = r9[r8]
            if (r8 == r4) goto L_0x0095
            r9 = 2
            if (r8 == r9) goto L_0x006d
            r9 = 3
            if (r8 != r9) goto L_0x0067
            goto L_0x006d
        L_0x0067:
            A1.a r0 = new A1.a
            r0.<init>()
            throw r0
        L_0x006d:
            com.microsoft.clarity.models.DynamicConfig r0 = r0.f15019c
            java.util.Set r0 = r0.getMaskedScreens()
            boolean r8 = r0 instanceof java.util.Collection
            if (r8 == 0) goto L_0x007e
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L_0x007e
            goto L_0x00bc
        L_0x007e:
            java.util.Iterator r0 = r0.iterator()
        L_0x0082:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x00bc
            java.lang.Object r8 = r0.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r3.contains(r8)
            if (r8 == 0) goto L_0x0082
            goto L_0x00be
        L_0x0095:
            com.microsoft.clarity.models.DynamicConfig r0 = r0.f15019c
            java.util.Set r0 = r0.getUnmaskedScreens()
            boolean r8 = r0 instanceof java.util.Collection
            if (r8 == 0) goto L_0x00a6
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L_0x00a6
            goto L_0x00be
        L_0x00a6:
            java.util.Iterator r0 = r0.iterator()
        L_0x00aa:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x00be
            java.lang.Object r8 = r0.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r3.contains(r8)
            if (r8 == 0) goto L_0x00aa
        L_0x00bc:
            r8 = 0
            goto L_0x00bf
        L_0x00be:
            r8 = 1
        L_0x00bf:
            com.microsoft.clarity.i.r r0 = r1.f14994a
            boolean r9 = com.microsoft.clarity.i.r.a((com.microsoft.clarity.i.r) r0)
            com.microsoft.clarity.i.r r0 = r1.f14994a
            boolean r10 = r0.f15015C
            V7.l r11 = r0.f15016D
            boolean r12 = r1.f14995b
            com.microsoft.clarity.models.observers.FramePicture r3 = r5.a((android.app.Activity) r6, (com.microsoft.clarity.models.observers.ScreenMetadata) r7, (boolean) r8, (boolean) r9, (boolean) r10, (V7.l) r11, (boolean) r12)
            r0 = 0
            if (r3 == 0) goto L_0x043c
            com.microsoft.clarity.i.r r5 = r1.f14994a
            kotlin.jvm.internal.t r6 = r1.f14997d
            r5.a((boolean) r2)
            r5.f15015C = r2
            r5.f15016D = r0
            java.util.concurrent.LinkedBlockingQueue r7 = r5.f15030o
            r7.add(r3)
            com.microsoft.clarity.k.e r7 = r5.f15022f
            com.microsoft.clarity.models.observers.ScreenMetadata r8 = r3.getScreenMetadata()
            java.lang.String r9 = "screenMetadata"
            kotlin.jvm.internal.k.f(r8, r9)
            r7.f15101d = r8
            com.microsoft.clarity.k.x r7 = r5.f15021e
            com.microsoft.clarity.models.observers.ScreenMetadata r8 = r3.getScreenMetadata()
            java.util.List r9 = r3.getWindows()
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r10 = r3.getViewHierarchy()
            com.microsoft.clarity.models.viewhierarchy.EditTextInfo r10 = r10.getFocusedEditTextInfo()
            java.lang.String r11 = "screenMetadata"
            kotlin.jvm.internal.k.f(r8, r11)
            java.lang.String r11 = "windows"
            kotlin.jvm.internal.k.f(r9, r11)
            r7.f15155c = r8
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0118:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x0130
            java.lang.Object r12 = r9.next()
            java.lang.ref.WeakReference r12 = (java.lang.ref.WeakReference) r12
            java.lang.Object r12 = r12.get()
            android.view.Window r12 = (android.view.Window) r12
            if (r12 == 0) goto L_0x0118
            r11.add(r12)
            goto L_0x0118
        L_0x0130:
            java.util.Set r9 = I7.n.s0(r11)
            com.microsoft.clarity.k.t r11 = r7.f15158f
            java.util.LinkedHashMap r11 = r11.f15141d
            java.util.Collection r11 = r11.values()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x0145:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L_0x015d
            java.lang.Object r13 = r11.next()
            java.lang.ref.WeakReference r13 = (java.lang.ref.WeakReference) r13
            java.lang.Object r13 = r13.get()
            android.view.Window r13 = (android.view.Window) r13
            if (r13 == 0) goto L_0x0145
            r12.add(r13)
            goto L_0x0145
        L_0x015d:
            java.util.Set r11 = I7.n.s0(r12)
            java.util.Set r12 = android.support.v4.media.session.i.u(r11, r9)
            java.util.Iterator r12 = r12.iterator()
        L_0x0169:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x017e
            java.lang.Object r13 = r12.next()
            android.view.Window r13 = (android.view.Window) r13
            java.lang.String r14 = "window"
            kotlin.jvm.internal.k.e(r13, r14)
            r7.a((android.view.Window) r13)
            goto L_0x0169
        L_0x017e:
            java.util.Iterator r9 = r9.iterator()
        L_0x0182:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x0206
            java.lang.Object r12 = r9.next()
            android.view.Window r12 = (android.view.Window) r12
            boolean r13 = r11.contains(r12)
            if (r13 == 0) goto L_0x01b1
            android.view.Window$Callback r13 = r12.getCallback()
            boolean r14 = r13 instanceof com.microsoft.clarity.k.s
            if (r14 == 0) goto L_0x019f
            com.microsoft.clarity.k.s r13 = (com.microsoft.clarity.k.s) r13
            goto L_0x01a0
        L_0x019f:
            r13 = r0
        L_0x01a0:
            if (r13 == 0) goto L_0x01a5
            com.microsoft.clarity.models.observers.ScreenMetadata r13 = r13.f15131a
            goto L_0x01a6
        L_0x01a5:
            r13 = r0
        L_0x01a6:
            com.microsoft.clarity.models.observers.ScreenMetadata r14 = r7.f15155c
            boolean r13 = kotlin.jvm.internal.k.a(r13, r14)
            if (r13 != 0) goto L_0x0182
            r7.a((android.view.Window) r12)
        L_0x01b1:
            java.lang.String r13 = "window"
            kotlin.jvm.internal.k.e(r12, r13)
            r7.a(r8, r12)
            com.microsoft.clarity.models.LogLevel r13 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Register setting window callback task for "
            r13.<init>(r14)
            r13.append(r8)
            r14 = 32
            r13.append(r14)
            r13.append(r12)
            r14 = 46
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            com.microsoft.clarity.q.l.b(r13)
            int r13 = r12.hashCode()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            com.microsoft.clarity.k.t r15 = r7.f15158f
            java.util.LinkedHashMap r15 = r15.f15138a
            com.microsoft.clarity.k.w r0 = new com.microsoft.clarity.k.w
            r0.<init>(r7, r8, r12, r13)
            r15.put(r14, r0)
            android.os.Handler r0 = r7.f15154b
            com.microsoft.clarity.k.t r12 = r7.f15158f
            java.util.LinkedHashMap r12 = r12.f15138a
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r12 = r12.get(r13)
            kotlin.jvm.internal.k.c(r12)
            java.lang.Runnable r12 = (java.lang.Runnable) r12
            r0.post(r12)
            r0 = 0
            goto L_0x0182
        L_0x0206:
            com.microsoft.clarity.models.viewhierarchy.EditTextInfo r0 = r7.f15157e
            if (r0 == 0) goto L_0x0213
            int r0 = r0.getHashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0214
        L_0x0213:
            r0 = 0
        L_0x0214:
            if (r10 == 0) goto L_0x021f
            int r9 = r10.getHashCode()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x0220
        L_0x021f:
            r9 = 0
        L_0x0220:
            boolean r0 = kotlin.jvm.internal.k.a(r0, r9)
            if (r0 == 0) goto L_0x023e
            if (r10 == 0) goto L_0x022d
            int r0 = r10.getTextLength()
            goto L_0x022e
        L_0x022d:
            r0 = 0
        L_0x022e:
            com.microsoft.clarity.models.viewhierarchy.EditTextInfo r9 = r7.f15157e
            if (r9 == 0) goto L_0x0237
            int r9 = r9.getTextLength()
            goto L_0x0238
        L_0x0237:
            r9 = 0
        L_0x0238:
            int r0 = r0 - r9
            int r0 = java.lang.Math.abs(r0)
            goto L_0x023f
        L_0x023e:
            r0 = 0
        L_0x023f:
            r7.f15157e = r10
            if (r0 == 0) goto L_0x024f
            com.microsoft.clarity.models.ingest.analytics.KeystrokesEvent r9 = new com.microsoft.clarity.models.ingest.analytics.KeystrokesEvent
            long r10 = java.lang.System.currentTimeMillis()
            r9.<init>(r10, r8, r0)
            r7.a((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r9)
        L_0x024f:
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r0 = r3.getViewHierarchy()
            java.util.List r0 = r0.getWebViewsData()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0260:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x0277
            java.lang.Object r8 = r0.next()
            r9 = r8
            com.microsoft.clarity.models.viewhierarchy.WebViewData r9 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r9
            boolean r9 = r9.getMasked()
            if (r9 == 0) goto L_0x0260
            r7.add(r8)
            goto L_0x0260
        L_0x0277:
            java.util.Iterator r0 = r7.iterator()
        L_0x027b:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L_0x02be
            java.lang.Object r7 = r0.next()
            com.microsoft.clarity.models.viewhierarchy.WebViewData r7 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r7
            java.lang.ref.WeakReference r7 = r7.getWebView()
            java.lang.Object r7 = r7.get()
            android.webkit.WebView r7 = (android.webkit.WebView) r7
            if (r7 == 0) goto L_0x027b
            com.microsoft.clarity.k.L r8 = r5.f15023g
            if (r8 == 0) goto L_0x027b
            boolean r9 = r8.c(r7)
            if (r9 == 0) goto L_0x029e
            goto L_0x027b
        L_0x029e:
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r7)
            java.util.LinkedHashSet r10 = r8.f15079h
            com.microsoft.clarity.k.E r11 = new com.microsoft.clarity.k.E
            r11.<init>(r7)
            I7.n.h0(r10, r11)
            java.util.LinkedHashSet r10 = r8.f15078g
            r10.add(r9)
            com.microsoft.clarity.k.z r7 = r8.b((android.webkit.WebView) r7)
            if (r7 == 0) goto L_0x027b
            java.util.ArrayList r7 = r8.f15077f
            r7.add(r9)
            goto L_0x027b
        L_0x02be:
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r0 = r3.getViewHierarchy()
            java.util.List r0 = r0.getWebViewsData()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x02cf:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x02e6
            java.lang.Object r8 = r0.next()
            r9 = r8
            com.microsoft.clarity.models.viewhierarchy.WebViewData r9 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r9
            boolean r9 = r9.getMasked()
            if (r9 != 0) goto L_0x02cf
            r7.add(r8)
            goto L_0x02cf
        L_0x02e6:
            java.util.Iterator r0 = r7.iterator()
        L_0x02ea:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L_0x034e
            java.lang.Object r7 = r0.next()
            com.microsoft.clarity.models.viewhierarchy.WebViewData r7 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r7
            java.lang.ref.WeakReference r7 = r7.getWebView()
            java.lang.Object r7 = r7.get()
            android.webkit.WebView r7 = (android.webkit.WebView) r7
            if (r7 == 0) goto L_0x02ea
            com.microsoft.clarity.k.L r8 = r5.f15023g
            if (r8 == 0) goto L_0x02ea
            java.util.LinkedHashSet r9 = r8.f15079h
            boolean r10 = r9 instanceof java.util.Collection
            if (r10 == 0) goto L_0x0313
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L_0x0313
            goto L_0x032e
        L_0x0313:
            java.util.Iterator r9 = r9.iterator()
        L_0x0317:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x032e
            java.lang.Object r10 = r9.next()
            java.lang.ref.WeakReference r10 = (java.lang.ref.WeakReference) r10
            java.lang.Object r10 = r10.get()
            boolean r10 = kotlin.jvm.internal.k.a(r10, r7)
            if (r10 == 0) goto L_0x0317
            goto L_0x02ea
        L_0x032e:
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r7)
            java.util.LinkedHashSet r10 = r8.f15078g
            com.microsoft.clarity.k.J r11 = new com.microsoft.clarity.k.J
            r11.<init>(r7)
            I7.n.h0(r10, r11)
            java.util.LinkedHashSet r10 = r8.f15079h
            r10.add(r9)
            com.microsoft.clarity.k.z r7 = r8.b((android.webkit.WebView) r7)
            if (r7 == 0) goto L_0x02ea
            java.util.ArrayList r7 = r8.f15077f
            r7.add(r9)
            goto L_0x02ea
        L_0x034e:
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r0 = r3.getViewHierarchy()
            java.util.List r0 = r0.getWebViewsData()
            java.util.Iterator r7 = r0.iterator()
        L_0x035a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0433
            java.lang.Object r0 = r7.next()
            com.microsoft.clarity.models.viewhierarchy.WebViewData r0 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r0
            java.lang.ref.WeakReference r0 = r0.getWebView()
            java.lang.Object r0 = r0.get()
            r8 = r0
            android.webkit.WebView r8 = (android.webkit.WebView) r8
            if (r8 == 0) goto L_0x035a
            com.microsoft.clarity.k.L r9 = r5.f15023g
            if (r9 == 0) goto L_0x035a
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = r3.getScreenMetadata()
            java.lang.String r10 = "screenMetadata"
            kotlin.jvm.internal.k.f(r0, r10)
            java.util.LinkedHashSet r10 = r9.f15080i
            boolean r11 = r10 instanceof java.util.Collection
            if (r11 == 0) goto L_0x038d
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L_0x038d
            goto L_0x03a8
        L_0x038d:
            java.util.Iterator r10 = r10.iterator()
        L_0x0391:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x03a8
            java.lang.Object r11 = r10.next()
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11
            java.lang.Object r11 = r11.get()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r8)
            if (r11 == 0) goto L_0x0391
            goto L_0x035a
        L_0x03a8:
            java.lang.Class r10 = r8.getClass()
            java.lang.String r10 = r10.getName()
            java.lang.String r11 = "com.google.android.gms.ads.internal.webview"
            boolean r10 = d8.s.A(r10, r11, r2)
            if (r10 == 0) goto L_0x03b9
            goto L_0x035a
        L_0x03b9:
            com.microsoft.clarity.k.z r10 = r9.b((android.webkit.WebView) r8)     // Catch:{ Exception -> 0x03d4 }
            if (r10 == 0) goto L_0x03f4
            com.microsoft.clarity.models.observers.ScreenMetadata r11 = r10.f15160b     // Catch:{ Exception -> 0x03d4 }
            boolean r11 = kotlin.jvm.internal.k.a(r11, r0)     // Catch:{ Exception -> 0x03d4 }
            if (r11 == 0) goto L_0x03f4
            java.util.ArrayList r0 = r9.f15077f     // Catch:{ Exception -> 0x03d4 }
            boolean r11 = r0 instanceof java.util.Collection     // Catch:{ Exception -> 0x03d4 }
            if (r11 == 0) goto L_0x03d6
            boolean r11 = r0.isEmpty()     // Catch:{ Exception -> 0x03d4 }
            if (r11 == 0) goto L_0x03d6
            goto L_0x040a
        L_0x03d4:
            r0 = move-exception
            goto L_0x040f
        L_0x03d6:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x03d4 }
        L_0x03da:
            boolean r11 = r0.hasNext()     // Catch:{ Exception -> 0x03d4 }
            if (r11 == 0) goto L_0x040a
            java.lang.Object r11 = r0.next()     // Catch:{ Exception -> 0x03d4 }
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11     // Catch:{ Exception -> 0x03d4 }
            java.lang.Object r11 = r11.get()     // Catch:{ Exception -> 0x03d4 }
            boolean r11 = kotlin.jvm.internal.k.a(r11, r8)     // Catch:{ Exception -> 0x03d4 }
            if (r11 == 0) goto L_0x03da
            r9.b((com.microsoft.clarity.k.z) r10)     // Catch:{ Exception -> 0x03d4 }
            goto L_0x040a
        L_0x03f4:
            android.webkit.WebSettings r10 = r8.getSettings()     // Catch:{ Exception -> 0x03d4 }
            r10.setJavaScriptEnabled(r4)     // Catch:{ Exception -> 0x03d4 }
            com.microsoft.clarity.k.z r10 = new com.microsoft.clarity.k.z     // Catch:{ Exception -> 0x03d4 }
            java.lang.ref.WeakReference r11 = new java.lang.ref.WeakReference     // Catch:{ Exception -> 0x03d4 }
            r11.<init>(r8)     // Catch:{ Exception -> 0x03d4 }
            r10.<init>(r11, r0)     // Catch:{ Exception -> 0x03d4 }
            java.util.ArrayList r0 = r9.f15075d     // Catch:{ Exception -> 0x03d4 }
            r0.add(r10)     // Catch:{ Exception -> 0x03d4 }
        L_0x040a:
            r9.a((com.microsoft.clarity.k.z) r10)     // Catch:{ Exception -> 0x03d4 }
            goto L_0x035a
        L_0x040f:
            com.microsoft.clarity.models.telemetry.ErrorType r10 = com.microsoft.clarity.models.telemetry.ErrorType.WebViewTracking
            java.util.ArrayList r11 = r9.f15073b
            java.util.Iterator r11 = r11.iterator()
        L_0x0417:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0427
            java.lang.Object r12 = r11.next()
            com.microsoft.clarity.i.b r12 = (com.microsoft.clarity.i.C0750b) r12
            r12.a(r0, r10)
            goto L_0x0417
        L_0x0427:
            java.util.LinkedHashSet r0 = r9.f15080i
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r8)
            r0.add(r9)
            goto L_0x035a
        L_0x0433:
            java.lang.Object r0 = r6.f20330a
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = (com.microsoft.clarity.models.observers.ScreenMetadata) r0
            r5.f15039y = r0
            H7.r r0 = H7.r.f2055a
            goto L_0x043d
        L_0x043c:
            r0 = 0
        L_0x043d:
            return r0
        L_0x043e:
            r0 = move-exception
            r3 = r0
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.i.C0761m.invoke():java.lang.Object");
    }
}
