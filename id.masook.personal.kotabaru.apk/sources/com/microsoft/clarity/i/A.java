package com.microsoft.clarity.i;

import V7.a;
import com.microsoft.clarity.models.display.IDisplayFrame;
import kotlin.jvm.internal.l;

public final class A extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IDisplayFrame f14928a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f14929b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(IDisplayFrame iDisplayFrame, M m4) {
        super(0);
        this.f14928a = iDisplayFrame;
        this.f14929b = m4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0305, code lost:
        if (r7 == null) goto L_0x0307;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r17 = this;
            r0 = r17
            com.microsoft.clarity.models.LogLevel r1 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "New frame received for screen "
            r1.<init>(r2)
            com.microsoft.clarity.models.display.IDisplayFrame r2 = r0.f14928a
            com.microsoft.clarity.models.observers.ScreenMetadata r2 = r2.getScreenMetadata()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            r2 = 35
            r1.append(r2)
            com.microsoft.clarity.models.display.IDisplayFrame r2 = r0.f14928a
            com.microsoft.clarity.models.observers.ScreenMetadata r2 = r2.getScreenMetadata()
            int r2 = r2.getActivityHashCode()
            r1.append(r2)
            r2 = 46
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.b(r1)
            com.microsoft.clarity.models.display.IDisplayFrame r1 = r0.f14928a
            long r3 = r1.getTimestamp()
            com.microsoft.clarity.i.M r1 = r0.f14929b
            long r5 = r1.f14968q
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x006c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Frame dropped because its timestamp "
            r1.<init>(r3)
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            long r3 = r3.getTimestamp()
            r1.append(r3)
            java.lang.String r3 = " is smaller than the current page timestamp "
            r1.append(r3)
            com.microsoft.clarity.i.M r3 = r0.f14929b
            long r3 = r3.f14968q
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.b(r1)
            goto L_0x03a0
        L_0x006c:
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            boolean r4 = r3 instanceof com.microsoft.clarity.models.display.DisplayFrame
            r5 = 1
            if (r4 == 0) goto L_0x0381
            com.microsoft.clarity.models.display.DisplayFrame r3 = (com.microsoft.clarity.models.display.DisplayFrame) r3
            r1.a((com.microsoft.clarity.models.display.DisplayFrame) r3)
            com.microsoft.clarity.i.M r1 = r0.f14929b
            boolean r1 = r1.e()
            if (r1 == 0) goto L_0x0088
            java.lang.String r1 = "Dropping Display Frame because current page payload count has been exceeded"
            com.microsoft.clarity.q.l.b(r1)
            goto L_0x03a0
        L_0x0088:
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            com.microsoft.clarity.models.display.DisplayFrame r3 = (com.microsoft.clarity.models.display.DisplayFrame) r3
            r1.getClass()
            java.lang.String r4 = "frame"
            kotlin.jvm.internal.k.f(r3, r4)
            java.util.List r4 = r3.getImages()
            java.util.Iterator r4 = r4.iterator()
        L_0x009e:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x00ae
            java.lang.Object r8 = r4.next()
            com.microsoft.clarity.models.display.images.Image r8 = (com.microsoft.clarity.models.display.images.Image) r8
            com.microsoft.clarity.i.M.a((com.microsoft.clarity.i.M) r1, (com.microsoft.clarity.models.display.images.Image) r8)
            goto L_0x009e
        L_0x00ae:
            java.util.List r4 = r3.getPaints()
            java.util.Iterator r4 = r4.iterator()
        L_0x00b6:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x010e
            java.lang.Object r8 = r4.next()
            com.microsoft.clarity.models.display.paints.Paint r8 = (com.microsoft.clarity.models.display.paints.Paint) r8
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r8.getShader()
            if (r9 == 0) goto L_0x00de
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r8.getShader()
            boolean r9 = r9 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r9 == 0) goto L_0x00de
            com.microsoft.clarity.models.display.paints.shaders.Shader r8 = r8.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r8 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r8
            com.microsoft.clarity.models.display.images.Image r8 = r8.getImage()
            com.microsoft.clarity.i.M.a((com.microsoft.clarity.i.M) r1, (com.microsoft.clarity.models.display.images.Image) r8)
            goto L_0x00b6
        L_0x00de:
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r8.getShader()
            if (r9 == 0) goto L_0x00b6
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r8.getShader()
            boolean r9 = r9 instanceof com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader
            if (r9 == 0) goto L_0x00b6
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r8.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r9 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r9
            com.microsoft.clarity.models.display.paints.shaders.Shader r9 = r9.getShader()
            boolean r9 = r9 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r9 == 0) goto L_0x00b6
            com.microsoft.clarity.models.display.paints.shaders.Shader r8 = r8.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r8 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r8
            com.microsoft.clarity.models.display.paints.shaders.Shader r8 = r8.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r8 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r8
            com.microsoft.clarity.models.display.images.Image r8 = r8.getImage()
            com.microsoft.clarity.i.M.a((com.microsoft.clarity.i.M) r1, (com.microsoft.clarity.models.display.images.Image) r8)
            goto L_0x00b6
        L_0x010e:
            java.util.List r3 = r3.getTypefaces()
            java.util.Iterator r3 = r3.iterator()
        L_0x0116:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0182
            java.lang.Object r4 = r3.next()
            com.microsoft.clarity.models.display.typefaces.Typeface r4 = (com.microsoft.clarity.models.display.typefaces.Typeface) r4
            java.lang.String r8 = r4.getDataHash()
            if (r8 == 0) goto L_0x0116
            int r8 = r8.length()
            if (r8 != 0) goto L_0x012f
            goto L_0x0116
        L_0x012f:
            java.util.LinkedHashSet r8 = r1.f14971t
            java.lang.String r9 = r4.getDataHash()
            boolean r8 = I7.n.U(r8, r9)
            if (r8 != 0) goto L_0x0116
            com.microsoft.clarity.n.b r8 = r1.f14957e
            com.microsoft.clarity.models.SessionMetadata r9 = r1.f14966o
            kotlin.jvm.internal.k.c(r9)
            java.lang.String r9 = r9.getSessionId()
            java.lang.String r10 = r4.getDataHash()
            kotlin.jvm.internal.k.c(r10)
            com.microsoft.clarity.n.f r8 = (com.microsoft.clarity.n.f) r8
            r8.getClass()
            java.lang.String r11 = "sessionId"
            kotlin.jvm.internal.k.f(r9, r11)
            com.microsoft.clarity.p.c r11 = r8.f15242e
            r12 = 0
            r13 = 6
            java.io.File r11 = com.microsoft.clarity.p.d.a(r11, r10, r12, r12, r13)
            boolean r13 = r11.exists()
            if (r13 != 0) goto L_0x0166
            goto L_0x0175
        L_0x0166:
            java.lang.String r9 = com.microsoft.clarity.n.f.a((java.lang.String) r9, (java.lang.String) r10)
            com.microsoft.clarity.p.c r8 = r8.f15242e
            r10 = 1
            r13 = 4
            java.io.File r8 = com.microsoft.clarity.p.d.a(r8, r9, r10, r12, r13)
            r11.renameTo(r8)
        L_0x0175:
            java.util.LinkedHashSet r8 = r1.f14971t
            java.lang.String r4 = r4.getDataHash()
            kotlin.jvm.internal.k.c(r4)
            r8.add(r4)
            goto L_0x0116
        L_0x0182:
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            long r3 = r3.getTimestamp()
            com.microsoft.clarity.models.display.IDisplayFrame r8 = r0.f14928a
            com.microsoft.clarity.models.observers.ScreenMetadata r8 = r8.getScreenMetadata()
            r1.a((long) r3, (com.microsoft.clarity.models.observers.ScreenMetadata) r8)
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.PayloadMetadata r1 = r1.f14969r
            kotlin.jvm.internal.k.c(r1)
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            long r3 = r3.getTimestamp()
            r1.updateDuration(r3)
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.n.b r3 = r1.f14957e
            com.microsoft.clarity.models.PayloadMetadata r1 = r1.f14969r
            kotlin.jvm.internal.k.c(r1)
            com.microsoft.clarity.models.ingest.mutation.MutationEvent r4 = new com.microsoft.clarity.models.ingest.mutation.MutationEvent
            com.microsoft.clarity.models.display.IDisplayFrame r8 = r0.f14928a
            com.microsoft.clarity.models.display.DisplayFrame r8 = (com.microsoft.clarity.models.display.DisplayFrame) r8
            r4.<init>(r8)
            com.microsoft.clarity.n.f r3 = (com.microsoft.clarity.n.f) r3
            r3.getClass()
            com.microsoft.clarity.p.c r3 = r3.f15239b
            long r8 = r1.getPageTimestamp()
            java.lang.String r4 = r4.serialize(r8)
            com.microsoft.clarity.n.f.a(r3, r1, r4)
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.display.IDisplayFrame r3 = r0.f14928a
            com.microsoft.clarity.models.display.DisplayFrame r3 = (com.microsoft.clarity.models.display.DisplayFrame) r3
            r1.getClass()
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r4 = r3.getViewHierarchy()
            java.util.List r4 = r4.getWebViewsData()
            java.util.Iterator r4 = r4.iterator()
        L_0x01dc:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x02e6
            java.lang.Object r8 = r4.next()
            com.microsoft.clarity.models.viewhierarchy.WebViewData r8 = (com.microsoft.clarity.models.viewhierarchy.WebViewData) r8
            boolean r9 = r8.getFoundInDisplayList()
            if (r9 == 0) goto L_0x01dc
            java.util.LinkedHashMap r9 = r1.f14974w
            int r10 = r8.getHashCode()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            boolean r9 = r9.containsKey(r10)
            if (r9 != 0) goto L_0x01dc
            com.microsoft.clarity.models.LogLevel r9 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Registering webview #"
            r9.<init>(r10)
            int r10 = r8.getHashCode()
            r9.append(r10)
            java.lang.String r10 = " load time to "
            r9.append(r10)
            long r10 = r3.getTimestamp()
            r9.append(r10)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            com.microsoft.clarity.q.l.b(r9)
            java.util.LinkedHashMap r9 = r1.f14974w
            int r10 = r8.getHashCode()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            long r11 = r3.getTimestamp()
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r9.put(r10, r11)
            int r8 = r8.getHashCode()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Flushing queued web view events (queue size: "
            r9.<init>(r10)
            java.util.List r10 = r1.x
            int r10 = r10.size()
            r9.append(r10)
            java.lang.String r10 = ")."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            com.microsoft.clarity.q.l.b(r9)
            java.util.LinkedHashMap r9 = r1.f14974w
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            java.lang.Object r9 = r9.get(r10)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L_0x01dc
            long r9 = r9.longValue()
            java.util.List r11 = r1.x
            java.lang.String r12 = "webViewEvents"
            kotlin.jvm.internal.k.e(r11, r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x027b:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L_0x0292
            java.lang.Object r13 = r11.next()
            r14 = r13
            com.microsoft.clarity.models.ingest.BaseWebViewEvent r14 = (com.microsoft.clarity.models.ingest.BaseWebViewEvent) r14
            int r14 = r14.getWebViewHashCode()
            if (r14 != r8) goto L_0x027b
            r12.add(r13)
            goto L_0x027b
        L_0x0292:
            java.util.Iterator r8 = r12.iterator()
        L_0x0296:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L_0x02c5
            java.lang.Object r11 = r8.next()
            com.microsoft.clarity.models.ingest.BaseWebViewEvent r11 = (com.microsoft.clarity.models.ingest.BaseWebViewEvent) r11
            java.lang.String r13 = "event"
            kotlin.jvm.internal.k.e(r11, r13)
            long r13 = r11.getTimestamp()
            r15 = r8
            long r7 = r1.f14968q
            int r16 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r16 < 0) goto L_0x02ba
            long r7 = r11.getTimestamp()
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 >= 0) goto L_0x02c0
        L_0x02ba:
            long r7 = r9 + r5
            com.microsoft.clarity.models.ingest.BaseWebViewEvent r11 = r11.copyWithNewTimestamp(r7)
        L_0x02c0:
            r1.a((com.microsoft.clarity.models.ingest.BaseWebViewEvent) r11)
            r8 = r15
            goto L_0x0296
        L_0x02c5:
            com.microsoft.clarity.models.LogLevel r7 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Number of queued web view events to remove: "
            r7.<init>(r8)
            int r8 = r12.size()
            r7.append(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            com.microsoft.clarity.q.l.b(r7)
            java.util.List r7 = r1.x
            r7.removeAll(r12)
            goto L_0x01dc
        L_0x02e6:
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.display.IDisplayFrame r2 = r0.f14928a
            com.microsoft.clarity.models.display.DisplayFrame r2 = (com.microsoft.clarity.models.display.DisplayFrame) r2
            java.util.Set r3 = r1.f14973v
            if (r3 == 0) goto L_0x0307
            boolean r4 = r2.isNewPageFirstFrame()
            if (r4 != 0) goto L_0x0304
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r1.f14972u
            com.microsoft.clarity.models.observers.ScreenMetadata r5 = r2.getScreenMetadata()
            boolean r4 = kotlin.jvm.internal.k.a(r4, r5)
            if (r4 == 0) goto L_0x0304
            r7 = r3
            goto L_0x0305
        L_0x0304:
            r7 = 0
        L_0x0305:
            if (r7 != 0) goto L_0x0309
        L_0x0307:
            I7.u r7 = I7.u.f2838a
        L_0x0309:
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r3 = r2.getViewHierarchy()
            java.util.Set r3 = r3.getVisibleFragments()
            java.util.Set r4 = android.support.v4.media.session.i.u(r3, r7)
            java.util.Set r3 = android.support.v4.media.session.i.u(r7, r3)
            java.util.Iterator r3 = r3.iterator()
        L_0x031d:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x033e
            java.lang.Object r5 = r3.next()
            r11 = r5
            java.lang.String r11 = (java.lang.String) r11
            com.microsoft.clarity.models.ingest.analytics.FragmentVisibilityEvent r5 = new com.microsoft.clarity.models.ingest.analytics.FragmentVisibilityEvent
            long r7 = r2.getTimestamp()
            com.microsoft.clarity.models.observers.ScreenMetadata r9 = r2.getScreenMetadata()
            java.lang.String r10 = "hidden"
            r6 = r5
            r6.<init>(r7, r9, r10, r11)
            r1.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r5)
            goto L_0x031d
        L_0x033e:
            java.util.Iterator r3 = r4.iterator()
        L_0x0342:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0363
            java.lang.Object r4 = r3.next()
            r10 = r4
            java.lang.String r10 = (java.lang.String) r10
            com.microsoft.clarity.models.ingest.analytics.FragmentVisibilityEvent r4 = new com.microsoft.clarity.models.ingest.analytics.FragmentVisibilityEvent
            long r6 = r2.getTimestamp()
            com.microsoft.clarity.models.observers.ScreenMetadata r8 = r2.getScreenMetadata()
            java.lang.String r9 = "visible"
            r5 = r4
            r5.<init>(r6, r8, r9, r10)
            r1.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r4)
            goto L_0x0342
        L_0x0363:
            com.microsoft.clarity.i.M r1 = r0.f14929b
            r1.getClass()
            com.microsoft.clarity.models.display.IDisplayFrame r2 = r0.f14928a
            com.microsoft.clarity.models.observers.ScreenMetadata r2 = r2.getScreenMetadata()
            r1.f14972u = r2
            com.microsoft.clarity.i.M r1 = r0.f14929b
            com.microsoft.clarity.models.display.IDisplayFrame r2 = r0.f14928a
            com.microsoft.clarity.models.display.DisplayFrame r2 = (com.microsoft.clarity.models.display.DisplayFrame) r2
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r2 = r2.getViewHierarchy()
            java.util.Set r2 = r2.getVisibleFragments()
            r1.f14973v = r2
            goto L_0x03a0
        L_0x0381:
            boolean r2 = r3 instanceof com.microsoft.clarity.models.display.DisallowedScreenDisplayFrame
            if (r2 == 0) goto L_0x03a0
            long r2 = r3.getTimestamp()
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r1.f14972u
            if (r4 != 0) goto L_0x038e
            goto L_0x0399
        L_0x038e:
            com.microsoft.clarity.models.ingest.analytics.VisibilityEvent r7 = new com.microsoft.clarity.models.ingest.analytics.VisibilityEvent
            long r2 = r2 - r5
            java.lang.String r5 = "hidden"
            r7.<init>(r2, r4, r5)
            r1.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r7)
        L_0x0399:
            com.microsoft.clarity.i.M r1 = r0.f14929b
            r2 = 0
            r1.f14972u = r2
            r1.f14973v = r2
        L_0x03a0:
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.i.A.invoke():java.lang.Object");
    }
}
