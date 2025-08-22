package com.microsoft.clarity.i;

import V7.a;
import android.app.Activity;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

public final class n extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14998a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f14999b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f15000c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f15001d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ s f15002e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q f15003f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(r rVar, int i6, t tVar, Activity activity, s sVar, q qVar) {
        super(0);
        this.f14998a = rVar;
        this.f14999b = i6;
        this.f15000c = tVar;
        this.f15001d = activity;
        this.f15002e = sVar;
        this.f15003f = qVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0289  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0220  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x022c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r10 = this;
            r0 = 1
            com.microsoft.clarity.i.r r1 = r10.f14998a
            boolean r2 = r1.f15036u
            if (r2 != 0) goto L_0x02ac
            com.microsoft.clarity.g.D r2 = r1.j
            android.content.Context r3 = r1.f15017a
            java.lang.String r4 = "context"
            kotlin.jvm.internal.k.f(r3, r4)
            int r4 = r2.f14740a
            r5 = 0
            if (r4 != 0) goto L_0x0031
            java.lang.Runtime r4 = com.microsoft.clarity.q.d.f15411a
            java.lang.String r4 = "activity"
            java.lang.Object r3 = r3.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.k.d(r3, r4)
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3
            android.app.ActivityManager$MemoryInfo r4 = new android.app.ActivityManager$MemoryInfo
            r4.<init>()
            r3.getMemoryInfo(r4)
            boolean r3 = r4.lowMemory
            r2.f14740a = r0
            goto L_0x0039
        L_0x0031:
            r3 = 3
            if (r4 != r3) goto L_0x0038
            r2.f14740a = r5
            r3 = 1
            goto L_0x0039
        L_0x0038:
            r3 = 0
        L_0x0039:
            if (r3 == 0) goto L_0x003e
            com.microsoft.clarity.models.MemoryIncident r2 = com.microsoft.clarity.models.MemoryIncident.LowDeviceMemory
            goto L_0x003f
        L_0x003e:
            r2 = 0
        L_0x003f:
            boolean r3 = r1.f15038w
            if (r3 == 0) goto L_0x004a
            if (r2 != 0) goto L_0x004a
            r1.f15038w = r5
            r1 = 1
            goto L_0x0104
        L_0x004a:
            if (r3 != 0) goto L_0x0102
            if (r2 == 0) goto L_0x0102
            r1.f15038w = r0
            r1.b()
            com.microsoft.clarity.models.MemoryIncident r3 = com.microsoft.clarity.models.MemoryIncident.LowDeviceMemory
            if (r2 != r3) goto L_0x00a4
            java.lang.String r3 = r3.getMetricPrefix()
            java.util.concurrent.LinkedBlockingQueue r4 = r1.f15030o
            int r4 = r4.size()
            java.util.concurrent.LinkedBlockingQueue r6 = r1.f15030o
            r6.clear()
            com.microsoft.clarity.g.b0 r6 = r1.f15025i
            java.lang.String r7 = "EventQueueSize"
            java.lang.String r3 = kotlin.jvm.internal.j.f(r3, r7)
            double r7 = (double) r4
            r6.a(r3, r7)
            com.microsoft.clarity.g.s r3 = r1.f15029n
            r3.a()
            com.microsoft.clarity.g.L r3 = r1.f15031p
            com.microsoft.clarity.g.f0 r3 = r3.f14763e
            java.lang.Object r4 = r3.f14835d
            monitor-enter(r4)
            java.util.LinkedHashMap r3 = r3.f14834c     // Catch:{ all -> 0x00a1 }
            r3.clear()     // Catch:{ all -> 0x00a1 }
            monitor-exit(r4)
            r1.a((boolean) r0)
            java.util.ArrayList r3 = r1.f15028m
            java.util.Iterator r3 = r3.iterator()
        L_0x008d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r4 = r3.next()
            com.microsoft.clarity.i.s r4 = (com.microsoft.clarity.i.s) r4
            com.microsoft.clarity.i.t r4 = r4.f15041a
            com.microsoft.clarity.i.M r4 = r4.f15043b
            r4.b()
            goto L_0x008d
        L_0x00a1:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L_0x00a4:
            com.microsoft.clarity.k.f r3 = r1.f15020d
            com.microsoft.clarity.k.n r3 = (com.microsoft.clarity.k.n) r3
            java.util.LinkedHashMap r3 = r3.f15116c
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x00b1
            goto L_0x00e4
        L_0x00b1:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x00b9:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00e4
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.microsoft.clarity.k.g r6 = com.microsoft.clarity.k.C0768g.ON_RESUME
            if (r4 != r6) goto L_0x00b9
            java.util.concurrent.LinkedBlockingQueue r3 = r1.f15030o
            com.microsoft.clarity.models.observers.ErrorDisplayFrame r4 = new com.microsoft.clarity.models.observers.ErrorDisplayFrame
            long r6 = java.lang.System.currentTimeMillis()
            com.microsoft.clarity.models.observers.ScreenMetadata r8 = r1.f15039y
            if (r8 != 0) goto L_0x00da
            goto L_0x00e4
        L_0x00da:
            java.lang.String r9 = r2.getErrorType()
            r4.<init>(r6, r8, r9)
            r3.add(r4)
        L_0x00e4:
            com.microsoft.clarity.g.b0 r1 = r1.f15025i
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r2 = r2.getMetricPrefix()
            r3.append(r2)
            java.lang.String r2 = "MemoryIncident"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r1.a(r2, r3)
            r1 = 0
            goto L_0x0104
        L_0x0102:
            r1 = r3 ^ 1
        L_0x0104:
            if (r1 == 0) goto L_0x02ac
            com.microsoft.clarity.i.r r1 = r10.f14998a
            java.lang.Integer r1 = r1.f15027l
            int r2 = r10.f14999b
            if (r1 != 0) goto L_0x0110
            goto L_0x02ac
        L_0x0110:
            int r1 = r1.intValue()
            if (r1 == r2) goto L_0x0118
            goto L_0x02ac
        L_0x0118:
            kotlin.jvm.internal.t r1 = r10.f15000c
            com.microsoft.clarity.models.observers.ScreenMetadata$Companion r2 = com.microsoft.clarity.models.observers.ScreenMetadata.Companion
            android.app.Activity r3 = r10.f15001d
            com.microsoft.clarity.i.r r4 = r10.f14998a
            java.lang.String r4 = r4.f15040z
            com.microsoft.clarity.models.observers.ScreenMetadata r2 = r2.create(r3, r4)
            r1.f20330a = r2
            com.microsoft.clarity.i.r r1 = r10.f14998a
            java.util.concurrent.LinkedBlockingQueue r1 = r1.f15030o
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L_0x0138
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0138
            r2 = 0
            goto L_0x0159
        L_0x0138:
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L_0x013d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0159
            java.lang.Object r3 = r1.next()
            com.microsoft.clarity.models.observers.ObservedEvent r3 = (com.microsoft.clarity.models.observers.ObservedEvent) r3
            boolean r3 = r3 instanceof com.microsoft.clarity.models.observers.FramePicture
            if (r3 == 0) goto L_0x013d
            int r2 = r2 + r0
            if (r2 < 0) goto L_0x0151
            goto L_0x013d
        L_0x0151:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Count overflow has happened."
            r0.<init>(r1)
            throw r0
        L_0x0159:
            r1 = 20
            if (r2 <= r1) goto L_0x0177
            com.microsoft.clarity.i.r r0 = r10.f14998a
            java.util.concurrent.LinkedBlockingQueue r0 = r0.f15030o
            com.microsoft.clarity.models.observers.ErrorDisplayFrame r1 = new com.microsoft.clarity.models.observers.ErrorDisplayFrame
            long r2 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.t r4 = r10.f15000c
            java.lang.Object r4 = r4.f20330a
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = (com.microsoft.clarity.models.observers.ScreenMetadata) r4
            java.lang.String r5 = "Pending pictures count reached its limit (20)"
            r1.<init>(r2, r4, r5)
            r0.add(r1)
            goto L_0x02ac
        L_0x0177:
            com.microsoft.clarity.i.r r1 = r10.f14998a
            android.app.Activity r2 = r10.f15001d
            com.microsoft.clarity.ClarityConfig r3 = r1.f15018b
            boolean r3 = r3.isReactNative$sdk_prodRelease()
            if (r3 == 0) goto L_0x0185
            goto L_0x0207
        L_0x0185:
            java.lang.Class r3 = r2.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Class r2 = r2.getClass()
            kotlin.jvm.internal.d r2 = kotlin.jvm.internal.u.a(r2)
            java.lang.String r2 = r2.d()
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            java.util.Set r2 = I7.m.l0(r2)
            com.microsoft.clarity.models.DynamicConfig r3 = r1.f15019c
            java.util.List r3 = r3.getScreenCaptureDisallowedScreens()
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L_0x01b2
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x01b2
            goto L_0x01cd
        L_0x01b2:
            java.util.Iterator r3 = r3.iterator()
        L_0x01b6:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x01cd
            java.lang.Object r4 = r3.next()
            com.microsoft.clarity.models.project.ScreenNameFilter r4 = (com.microsoft.clarity.models.project.ScreenNameFilter) r4
            java.lang.String r4 = r4.getScreenName()
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L_0x01b6
            goto L_0x0205
        L_0x01cd:
            com.microsoft.clarity.models.DynamicConfig r3 = r1.f15019c
            java.util.List r3 = r3.getScreenCaptureAllowedScreens()
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0207
            com.microsoft.clarity.models.DynamicConfig r3 = r1.f15019c
            java.util.List r3 = r3.getScreenCaptureAllowedScreens()
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L_0x01ea
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x01ea
            goto L_0x0205
        L_0x01ea:
            java.util.Iterator r3 = r3.iterator()
        L_0x01ee:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0205
            java.lang.Object r4 = r3.next()
            com.microsoft.clarity.models.project.ScreenNameFilter r4 = (com.microsoft.clarity.models.project.ScreenNameFilter) r4
            java.lang.String r4 = r4.getScreenName()
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L_0x01ee
            goto L_0x0207
        L_0x0205:
            r2 = 0
            goto L_0x0208
        L_0x0207:
            r2 = 1
        L_0x0208:
            r2 = r2 ^ r0
            r1.x = r2
            com.microsoft.clarity.i.r r1 = r10.f14998a
            boolean r2 = r1.f15015C
            if (r2 != 0) goto L_0x0220
            com.microsoft.clarity.models.observers.ScreenMetadata r1 = r1.f15039y
            kotlin.jvm.internal.t r2 = r10.f15000c
            java.lang.Object r2 = r2.f20330a
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            if (r1 != 0) goto L_0x021e
            goto L_0x0220
        L_0x021e:
            r1 = 0
            goto L_0x0221
        L_0x0220:
            r1 = 1
        L_0x0221:
            kotlin.jvm.internal.s r2 = r10.f15002e
            com.microsoft.clarity.i.r r3 = r10.f14998a
            boolean r4 = r3.f15038w
            if (r4 == 0) goto L_0x022c
            long r6 = com.microsoft.clarity.a.J.f14646c
            goto L_0x022e
        L_0x022c:
            long r6 = com.microsoft.clarity.a.J.f14644a
        L_0x022e:
            r2.f20329a = r6
            if (r1 == 0) goto L_0x0274
            com.microsoft.clarity.i.q r2 = r10.f15003f
            boolean r4 = r2.f15009a
            if (r4 == 0) goto L_0x0272
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = r3.f15039y
            if (r0 == 0) goto L_0x0267
            com.microsoft.clarity.k.L r1 = r3.f15023g
            if (r1 == 0) goto L_0x0267
            java.util.ArrayList r2 = r1.f15075d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x024b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0264
            java.lang.Object r4 = r2.next()
            r6 = r4
            com.microsoft.clarity.k.z r6 = (com.microsoft.clarity.k.z) r6
            com.microsoft.clarity.models.observers.ScreenMetadata r6 = r6.f15160b
            boolean r6 = kotlin.jvm.internal.k.a(r6, r0)
            if (r6 == 0) goto L_0x024b
            r3.add(r4)
            goto L_0x024b
        L_0x0264:
            r1.a((java.util.ArrayList) r3)
        L_0x0267:
            kotlin.jvm.internal.s r0 = r10.f15002e
            r1 = 250(0xfa, double:1.235E-321)
            r0.f20329a = r1
            com.microsoft.clarity.i.q r0 = r10.f15003f
            r0.f15009a = r5
            goto L_0x02ac
        L_0x0272:
            r2.f15009a = r0
        L_0x0274:
            boolean r0 = r3.x
            if (r0 != 0) goto L_0x0289
            java.lang.String r0 = "Clarity_CaptureFrame"
            com.microsoft.clarity.g.b0 r2 = r3.f15025i
            com.microsoft.clarity.i.m r4 = new com.microsoft.clarity.i.m
            android.app.Activity r5 = r10.f15001d
            kotlin.jvm.internal.t r6 = r10.f15000c
            r4.<init>(r3, r1, r5, r6)
            com.microsoft.clarity.q.x.a(r0, r2, r4)
            goto L_0x02ac
        L_0x0289:
            r3.b()
            com.microsoft.clarity.i.r r0 = r10.f14998a
            java.util.concurrent.LinkedBlockingQueue r0 = r0.f15030o
            com.microsoft.clarity.models.display.DisallowedScreenDisplayFrame r1 = new com.microsoft.clarity.models.display.DisallowedScreenDisplayFrame
            long r2 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.t r4 = r10.f15000c
            java.lang.Object r4 = r4.f20330a
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = (com.microsoft.clarity.models.observers.ScreenMetadata) r4
            r1.<init>(r2, r4)
            r0.add(r1)
            com.microsoft.clarity.i.r r0 = r10.f14998a
            kotlin.jvm.internal.t r1 = r10.f15000c
            java.lang.Object r1 = r1.f20330a
            com.microsoft.clarity.models.observers.ScreenMetadata r1 = (com.microsoft.clarity.models.observers.ScreenMetadata) r1
            r0.f15039y = r1
        L_0x02ac:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.i.n.invoke():java.lang.Object");
    }
}
