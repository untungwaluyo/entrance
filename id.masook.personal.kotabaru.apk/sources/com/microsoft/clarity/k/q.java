package com.microsoft.clarity.k;

import V7.a;
import android.view.MotionEvent;
import kotlin.jvm.internal.l;

public final class q extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MotionEvent f15127a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f15128b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x f15129c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(MotionEvent motionEvent, s sVar, x xVar) {
        super(0);
        this.f15127a = motionEvent;
        this.f15128b = sVar;
        this.f15129c = xVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r3 != 6) goto L_0x016b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0177 A[LOOP:2: B:59:0x0171->B:61:0x0177, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r17 = this;
            r0 = r17
            r1 = 1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.view.MotionEvent r3 = r0.f15127a
            int r3 = r3.getActionMasked()
            if (r3 == 0) goto L_0x0021
            r5 = 0
            if (r3 == r1) goto L_0x00bf
            r6 = 2
            if (r3 == r6) goto L_0x007f
            r6 = 3
            if (r3 == r6) goto L_0x0024
            r6 = 5
            if (r3 == r6) goto L_0x0021
            r6 = 6
            if (r3 == r6) goto L_0x00bf
            goto L_0x016b
        L_0x0021:
            r5 = 0
            goto L_0x0119
        L_0x0024:
            android.view.MotionEvent r3 = r0.f15127a
            int r3 = r3.getPointerCount()
            r6 = 0
        L_0x002b:
            if (r6 >= r3) goto L_0x016b
            android.view.MotionEvent r7 = r0.f15127a
            int r7 = r7.getPointerId(r6)
            com.microsoft.clarity.k.s r8 = r0.f15128b
            java.lang.Integer r8 = r8.f15136f
            if (r8 != 0) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            int r8 = r8.intValue()
            if (r8 != r7) goto L_0x0042
            r15 = 1
            goto L_0x0043
        L_0x0042:
            r15 = 0
        L_0x0043:
            com.microsoft.clarity.models.ingest.analytics.TouchCancelEvent r14 = new com.microsoft.clarity.models.ingest.analytics.TouchCancelEvent
            long r9 = java.lang.System.currentTimeMillis()
            com.microsoft.clarity.k.s r8 = r0.f15128b
            com.microsoft.clarity.models.observers.ScreenMetadata r11 = r8.f15131a
            android.view.MotionEvent r8 = r0.f15127a
            float r13 = r8.getRawX(r6)
            android.view.MotionEvent r8 = r0.f15127a
            float r16 = r8.getRawY(r6)
            r8 = r14
            r12 = r7
            r4 = r14
            r14 = r16
            r8.<init>(r9, r11, r12, r13, r14, r15)
            r2.add(r4)
            com.microsoft.clarity.k.s r4 = r0.f15128b
            java.lang.Integer r8 = r4.f15136f
            if (r8 != 0) goto L_0x006b
            goto L_0x0073
        L_0x006b:
            int r8 = r8.intValue()
            if (r8 != r7) goto L_0x0073
            r4.f15136f = r5
        L_0x0073:
            int r7 = r4.f15135e
            int r7 = r7 - r1
            r8 = 0
            int r7 = java.lang.Math.max(r7, r8)
            r4.f15135e = r7
            int r6 = r6 + r1
            goto L_0x002b
        L_0x007f:
            android.view.MotionEvent r3 = r0.f15127a
            int r3 = r3.getPointerCount()
            r8 = 0
        L_0x0086:
            if (r8 >= r3) goto L_0x016b
            android.view.MotionEvent r4 = r0.f15127a
            int r13 = r4.getPointerId(r8)
            com.microsoft.clarity.k.s r4 = r0.f15128b
            java.lang.Integer r4 = r4.f15136f
            if (r4 != 0) goto L_0x0095
            goto L_0x009e
        L_0x0095:
            int r4 = r4.intValue()
            if (r4 != r13) goto L_0x009e
            r16 = 1
            goto L_0x00a0
        L_0x009e:
            r16 = 0
        L_0x00a0:
            com.microsoft.clarity.models.ingest.analytics.TouchMoveEvent r4 = new com.microsoft.clarity.models.ingest.analytics.TouchMoveEvent
            long r10 = java.lang.System.currentTimeMillis()
            com.microsoft.clarity.k.s r5 = r0.f15128b
            com.microsoft.clarity.models.observers.ScreenMetadata r12 = r5.f15131a
            android.view.MotionEvent r5 = r0.f15127a
            float r14 = r5.getRawX(r8)
            android.view.MotionEvent r5 = r0.f15127a
            float r15 = r5.getRawY(r8)
            r9 = r4
            r9.<init>(r10, r12, r13, r14, r15, r16)
            r2.add(r4)
            int r8 = r8 + r1
            goto L_0x0086
        L_0x00bf:
            android.view.MotionEvent r3 = r0.f15127a
            int r4 = r3.getActionIndex()
            int r3 = r3.getPointerId(r4)
            com.microsoft.clarity.k.s r4 = r0.f15128b
            java.lang.Integer r4 = r4.f15136f
            if (r4 != 0) goto L_0x00d0
            goto L_0x00d8
        L_0x00d0:
            int r4 = r4.intValue()
            if (r4 != r3) goto L_0x00d8
            r13 = 1
            goto L_0x00d9
        L_0x00d8:
            r13 = 0
        L_0x00d9:
            com.microsoft.clarity.models.ingest.analytics.TouchEndEvent r4 = new com.microsoft.clarity.models.ingest.analytics.TouchEndEvent
            long r7 = java.lang.System.currentTimeMillis()
            com.microsoft.clarity.k.s r6 = r0.f15128b
            com.microsoft.clarity.models.observers.ScreenMetadata r9 = r6.f15131a
            android.view.MotionEvent r6 = r0.f15127a
            int r10 = r6.getActionIndex()
            float r11 = r6.getRawX(r10)
            android.view.MotionEvent r6 = r0.f15127a
            int r10 = r6.getActionIndex()
            float r12 = r6.getRawY(r10)
            r6 = r4
            r10 = r3
            r6.<init>(r7, r9, r10, r11, r12, r13)
            r2.add(r4)
            com.microsoft.clarity.k.s r4 = r0.f15128b
            java.lang.Integer r6 = r4.f15136f
            if (r6 != 0) goto L_0x0106
            goto L_0x010e
        L_0x0106:
            int r6 = r6.intValue()
            if (r6 != r3) goto L_0x010e
            r4.f15136f = r5
        L_0x010e:
            int r3 = r4.f15135e
            int r3 = r3 - r1
            r5 = 0
            int r1 = java.lang.Math.max(r3, r5)
            r4.f15135e = r1
            goto L_0x016b
        L_0x0119:
            android.view.MotionEvent r3 = r0.f15127a
            int r4 = r3.getActionIndex()
            int r10 = r3.getPointerId(r4)
            com.microsoft.clarity.k.s r3 = r0.f15128b
            int r4 = r3.f15135e
            if (r4 != 0) goto L_0x012f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r3.f15136f = r4
        L_0x012f:
            com.microsoft.clarity.k.s r3 = r0.f15128b
            java.lang.Integer r3 = r3.f15136f
            if (r3 != 0) goto L_0x0136
            goto L_0x013e
        L_0x0136:
            int r3 = r3.intValue()
            if (r3 != r10) goto L_0x013e
            r13 = 1
            goto L_0x013f
        L_0x013e:
            r13 = 0
        L_0x013f:
            com.microsoft.clarity.models.ingest.analytics.TouchStartEvent r3 = new com.microsoft.clarity.models.ingest.analytics.TouchStartEvent
            long r7 = java.lang.System.currentTimeMillis()
            com.microsoft.clarity.k.s r4 = r0.f15128b
            com.microsoft.clarity.models.observers.ScreenMetadata r9 = r4.f15131a
            android.view.MotionEvent r4 = r0.f15127a
            int r5 = r4.getActionIndex()
            float r11 = r4.getRawX(r5)
            android.view.MotionEvent r4 = r0.f15127a
            int r5 = r4.getActionIndex()
            float r12 = r4.getRawY(r5)
            r6 = r3
            r6.<init>(r7, r9, r10, r11, r12, r13)
            r2.add(r3)
            com.microsoft.clarity.k.s r3 = r0.f15128b
            int r4 = r3.f15135e
            int r4 = r4 + r1
            r3.f15135e = r4
        L_0x016b:
            com.microsoft.clarity.k.x r1 = r0.f15129c
            java.util.Iterator r2 = r2.iterator()
        L_0x0171:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0199
            java.lang.Object r3 = r2.next()
            com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent r3 = (com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r3
            r1.a((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r3)
            com.microsoft.clarity.models.LogLevel r4 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Touch event watched ("
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = ")."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.microsoft.clarity.q.l.d(r3)
            goto L_0x0171
        L_0x0199:
            com.microsoft.clarity.k.s r1 = r0.f15128b
            android.view.GestureDetector r1 = r1.f15133c
            android.view.MotionEvent r2 = r0.f15127a
            r1.onTouchEvent(r2)
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.k.q.invoke():java.lang.Object");
    }
}
