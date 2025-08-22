package C0;

import android.graphics.Canvas;
import io.sentry.android.replay.u;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

public final class b extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f512h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f513i;
    public final /* synthetic */ Object j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(V7.l lVar, V7.l lVar2) {
        super(1);
        this.f512h = 1;
        this.f513i = lVar;
        this.j = (l) lVar2;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [V7.l, kotlin.jvm.internal.l] */
    /* JADX WARNING: type inference failed for: r3v16, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v30, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v8, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v37, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v40, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x019a, code lost:
        if (r4 != null) goto L_0x019c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            int r1 = r0.f512h
            switch(r1) {
                case 0: goto L_0x0325;
                case 1: goto L_0x02ec;
                case 2: goto L_0x02ca;
                case 3: goto L_0x0298;
                case 4: goto L_0x027b;
                case 5: goto L_0x00ac;
                case 6: goto L_0x004e;
                case 7: goto L_0x002d;
                default: goto L_0x0007;
            }
        L_0x0007:
            r1 = r17
            io.sentry.android.replay.capture.m r1 = (io.sentry.android.replay.capture.m) r1
            java.lang.String r2 = "segment"
            kotlin.jvm.internal.k.f(r1, r2)
            boolean r2 = r1 instanceof io.sentry.android.replay.capture.k
            java.lang.Object r3 = r0.f513i
            io.sentry.android.replay.capture.q r3 = (io.sentry.android.replay.capture.q) r3
            if (r2 == 0) goto L_0x001f
            io.sentry.android.replay.capture.k r1 = (io.sentry.android.replay.capture.k) r1
            io.sentry.t1 r2 = r3.f18721s
            io.sentry.android.replay.capture.k.a(r1, r2)
        L_0x001f:
            r1 = -1
            r3.m(r1)
            java.lang.Object r1 = r0.j
            java.io.File r1 = (java.io.File) r1
            com.bumptech.glide.d.h(r1)
            H7.r r1 = H7.r.f2055a
            return r1
        L_0x002d:
            r1 = r17
            io.sentry.rrweb.b r1 = (io.sentry.rrweb.b) r1
            java.lang.String r2 = "event"
            kotlin.jvm.internal.k.f(r1, r2)
            long r2 = r1.f19331b
            java.lang.Object r4 = r0.f513i
            java.util.Date r4 = (java.util.Date) r4
            long r4 = r4.getTime()
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x004b
            java.lang.Object r2 = r0.j
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
        L_0x004b:
            H7.r r1 = H7.r.f2055a
            return r1
        L_0x004e:
            r1 = r17
            io.sentry.android.replay.capture.m r1 = (io.sentry.android.replay.capture.m) r1
            java.lang.String r2 = "segment"
            kotlin.jvm.internal.k.f(r1, r2)
            java.lang.Object r2 = r0.f513i
            io.sentry.android.replay.capture.h r2 = (io.sentry.android.replay.capture.h) r2
            java.util.ArrayList r3 = r2.f18710v
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.k.f(r3, r4)
            boolean r5 = r3.isEmpty()
            r6 = 0
            r7 = 0
            if (r5 == 0) goto L_0x006c
            r5 = r7
            goto L_0x0070
        L_0x006c:
            java.lang.Object r5 = r3.remove(r6)
        L_0x0070:
            io.sentry.android.replay.capture.k r5 = (io.sentry.android.replay.capture.k) r5
        L_0x0072:
            io.sentry.t1 r8 = r2.f18707s
            if (r5 == 0) goto L_0x0090
            io.sentry.android.replay.capture.k.a(r5, r8)
            kotlin.jvm.internal.k.f(r3, r4)
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L_0x0084
            r5 = r7
            goto L_0x0088
        L_0x0084:
            java.lang.Object r5 = r3.remove(r6)
        L_0x0088:
            io.sentry.android.replay.capture.k r5 = (io.sentry.android.replay.capture.k) r5
            r8 = 100
            java.lang.Thread.sleep(r8)
            goto L_0x0072
        L_0x0090:
            boolean r2 = r1 instanceof io.sentry.android.replay.capture.k
            if (r2 == 0) goto L_0x00a9
            io.sentry.android.replay.capture.k r1 = (io.sentry.android.replay.capture.k) r1
            io.sentry.android.replay.capture.k.a(r1, r8)
            io.sentry.o2 r1 = r1.f18711a
            java.util.Date r1 = r1.f19061u
            java.lang.String r2 = "segment.replay.timestamp"
            kotlin.jvm.internal.k.e(r1, r2)
            java.lang.Object r2 = r0.j
            B7.b r2 = (B7.b) r2
            r2.invoke(r1)
        L_0x00a9:
            H7.r r1 = H7.r.f2055a
            return r1
        L_0x00ac:
            r1 = r17
            io.sentry.android.replay.viewhierarchy.f r1 = (io.sentry.android.replay.viewhierarchy.f) r1
            java.lang.String r2 = "node"
            kotlin.jvm.internal.k.f(r1, r2)
            boolean r2 = r1.f18816d
            if (r2 == 0) goto L_0x0278
            int r2 = r1.f18813a
            if (r2 <= 0) goto L_0x0278
            int r2 = r1.f18814b
            if (r2 <= 0) goto L_0x0278
            android.graphics.Rect r2 = r1.f18817e
            if (r2 != 0) goto L_0x00c9
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L_0x027a
        L_0x00c9:
            boolean r3 = r1 instanceof io.sentry.android.replay.viewhierarchy.d
            r4 = 0
            r5 = 0
            r6 = 1
            java.lang.Object r7 = r0.f513i
            io.sentry.android.replay.u r7 = (io.sentry.android.replay.u) r7
            if (r3 == 0) goto L_0x0119
            java.util.List r1 = V3.b.F(r2)
            android.graphics.Bitmap r3 = r7.f18778i
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>(r2)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>(r8)
            java.lang.Object r9 = r7.f18779k
            java.lang.Object r9 = r9.getValue()
            android.graphics.Matrix r9 = (android.graphics.Matrix) r9
            r9.mapRect(r2)
            r2.round(r8)
            java.lang.Object r2 = r7.j
            java.lang.Object r2 = r2.getValue()
            android.graphics.Canvas r2 = (android.graphics.Canvas) r2
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>(r5, r5, r6, r6)
            r2.drawBitmap(r3, r8, r9, r4)
            java.lang.Object r2 = r7.f18777h
            java.lang.Object r2 = r2.getValue()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            int r2 = r2.getPixel(r5, r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H7.g r3 = new H7.g
            r3.<init>(r1, r2)
            goto L_0x0231
        L_0x0119:
            boolean r3 = r1 instanceof io.sentry.android.replay.viewhierarchy.e
            if (r3 == 0) goto L_0x0222
            io.sentry.android.replay.viewhierarchy.e r1 = (io.sentry.android.replay.viewhierarchy.e) r1
            g6.w r3 = r1.f18810g
            if (r3 == 0) goto L_0x01a1
            java.lang.Object r9 = r3.f16763a
            android.text.Layout r9 = (android.text.Layout) r9
            java.lang.CharSequence r10 = r9.getText()
            boolean r10 = r10 instanceof android.text.Spanned
            if (r10 != 0) goto L_0x0130
            goto L_0x019a
        L_0x0130:
            java.lang.CharSequence r10 = r9.getText()
            java.lang.String r11 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.k.d(r10, r11)
            android.text.Spanned r10 = (android.text.Spanned) r10
            java.lang.CharSequence r12 = r9.getText()
            int r12 = r12.length()
            java.lang.Class<android.text.style.ForegroundColorSpan> r13 = android.text.style.ForegroundColorSpan.class
            java.lang.Object[] r10 = r10.getSpans(r5, r12, r13)
            android.text.style.ForegroundColorSpan[] r10 = (android.text.style.ForegroundColorSpan[]) r10
            java.lang.String r12 = "spans"
            kotlin.jvm.internal.k.e(r10, r12)
            int r12 = r10.length
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            r15 = r4
            r14 = 0
        L_0x0155:
            if (r14 >= r12) goto L_0x018b
            r4 = r10[r14]
            java.lang.CharSequence r5 = r9.getText()
            kotlin.jvm.internal.k.d(r5, r11)
            android.text.Spanned r5 = (android.text.Spanned) r5
            int r5 = r5.getSpanStart(r4)
            java.lang.CharSequence r6 = r9.getText()
            kotlin.jvm.internal.k.d(r6, r11)
            android.text.Spanned r6 = (android.text.Spanned) r6
            int r6 = r6.getSpanEnd(r4)
            r8 = -1
            if (r5 == r8) goto L_0x0185
            if (r6 != r8) goto L_0x0179
            goto L_0x0185
        L_0x0179:
            int r6 = r6 - r5
            if (r6 <= r13) goto L_0x0185
            int r4 = r4.getForegroundColor()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r4)
            r13 = r6
        L_0x0185:
            int r14 = r14 + 1
            r4 = 0
            r5 = 0
            r6 = 1
            goto L_0x0155
        L_0x018b:
            if (r15 == 0) goto L_0x0199
            int r4 = r15.intValue()
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r4 = r4 | r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x019a
        L_0x0199:
            r4 = 0
        L_0x019a:
            if (r4 == 0) goto L_0x01a1
        L_0x019c:
            int r8 = r4.intValue()
            goto L_0x01a8
        L_0x01a1:
            java.lang.Integer r4 = r1.f18811h
            if (r4 == 0) goto L_0x01a6
            goto L_0x019c
        L_0x01a6:
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L_0x01a8:
            if (r3 != 0) goto L_0x01af
            java.util.List r1 = V3.b.F(r2)
            goto L_0x0218
        L_0x01af:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r3 = r3.f16763a
            android.text.Layout r3 = (android.text.Layout) r3
            int r5 = r3.getLineCount()
            r6 = 0
        L_0x01bd:
            if (r6 >= r5) goto L_0x0217
            int r9 = r3.getLineStart(r6)
            float r9 = r3.getPrimaryHorizontal(r9)
            int r9 = (int) r9
            int r10 = r3.getEllipsisCount(r6)
            int r11 = r3.getLineVisibleEnd(r6)
            int r12 = r11 - r10
            if (r10 <= 0) goto L_0x01d6
            r10 = 1
            goto L_0x01d7
        L_0x01d6:
            r10 = 0
        L_0x01d7:
            int r12 = r12 + r10
            float r10 = r3.getPrimaryHorizontal(r12)
            int r10 = (int) r10
            if (r10 != 0) goto L_0x01eb
            if (r11 <= 0) goto L_0x01eb
            int r11 = r11 + -1
            float r10 = r3.getPrimaryHorizontal(r11)
            int r10 = (int) r10
            r11 = 1
            int r10 = r10 + r11
            goto L_0x01ec
        L_0x01eb:
            r11 = 1
        L_0x01ec:
            int r12 = r3.getLineTop(r6)
            int r13 = r3.getLineBottom(r6)
            android.graphics.Rect r14 = new android.graphics.Rect
            r14.<init>()
            int r15 = r2.left
            int r11 = r1.f18812i
            int r15 = r15 + r11
            int r15 = r15 + r9
            r14.left = r15
            int r10 = r10 - r9
            int r10 = r10 + r15
            r14.right = r10
            int r9 = r2.top
            int r10 = r1.j
            int r9 = r9 + r10
            int r9 = r9 + r12
            r14.top = r9
            int r13 = r13 - r12
            int r13 = r13 + r9
            r14.bottom = r13
            r4.add(r14)
            int r6 = r6 + 1
            goto L_0x01bd
        L_0x0217:
            r1 = r4
        L_0x0218:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            H7.g r3 = new H7.g
            r3.<init>(r1, r2)
            goto L_0x0231
        L_0x0222:
            java.util.List r1 = V3.b.F(r2)
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H7.g r3 = new H7.g
            r3.<init>(r1, r2)
        L_0x0231:
            java.lang.Object r1 = r3.f2047a
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r3.f2048b
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r7.f18776g
            java.lang.Object r3 = r3.getValue()
            android.graphics.Paint r3 = (android.graphics.Paint) r3
            r3.setColor(r2)
            java.util.Iterator r1 = r1.iterator()
        L_0x024c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x026f
            java.lang.Object r2 = r1.next()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>(r2)
            java.lang.Object r2 = r7.f18776g
            java.lang.Object r2 = r2.getValue()
            android.graphics.Paint r2 = (android.graphics.Paint) r2
            java.lang.Object r4 = r0.j
            android.graphics.Canvas r4 = (android.graphics.Canvas) r4
            r5 = 1092616192(0x41200000, float:10.0)
            r4.drawRoundRect(r3, r5, r5, r2)
            goto L_0x024c
        L_0x026f:
            io.sentry.m2 r1 = r7.f18771b
            io.sentry.g1 r1 = r1.getReplayController()
            r1.getClass()
        L_0x0278:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L_0x027a:
            return r1
        L_0x027b:
            r1 = r17
            h1.c r1 = (h1.C1028c) r1
            java.lang.String r2 = "it"
            kotlin.jvm.internal.k.f(r1, r2)
            java.lang.Object r2 = r0.f513i
            f8.z r2 = (f8.C0969z) r2
            r3 = 0
            r2.a(r3)
            java.lang.Object r2 = r0.j
            h8.w r2 = (h8.w) r2
            h8.v r2 = (h8.v) r2
            r2.k(r1)
            H7.r r1 = H7.r.f2055a
            return r1
        L_0x0298:
            r1 = r17
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f513i
            B7.b r2 = (B7.b) r2
            r2.invoke(r1)
            java.lang.Object r2 = r0.j
            I4.w r2 = (I4.w) r2
            java.lang.Object r3 = r2.f2685d
            h8.i r3 = (h8.i) r3
            r3.f(r1)
        L_0x02ae:
            java.lang.Object r3 = r2.f2685d
            h8.i r3 = (h8.i) r3
            java.lang.Object r3 = r3.i()
            boolean r4 = r3 instanceof h8.o
            r5 = 0
            if (r4 != 0) goto L_0x02bc
            goto L_0x02bd
        L_0x02bc:
            r3 = r5
        L_0x02bd:
            H7.r r4 = H7.r.f2055a
            if (r3 == 0) goto L_0x02c7
            f0.I r5 = f0.C0891I.f15971h
            r5.invoke(r3, r1)
            r5 = r4
        L_0x02c7:
            if (r5 != 0) goto L_0x02ae
            return r4
        L_0x02ca:
            r1 = r17
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r2 = r1 instanceof d1.t
            if (r2 == 0) goto L_0x02e1
            d1.t r1 = (d1.t) r1
            int r1 = r1.f15643a
            java.lang.Object r2 = r0.f513i
            c1.w r2 = (c1.w) r2
            java.util.concurrent.atomic.AtomicInteger r2 = r2.f9055c
            r3 = -256(0xffffffffffffff00, float:NaN)
            r2.compareAndSet(r3, r1)
        L_0x02e1:
            java.lang.Object r1 = r0.j
            U3.b r1 = (U3.b) r1
            r2 = 0
            r1.cancel(r2)
            H7.r r1 = H7.r.f2055a
            return r1
        L_0x02ec:
            r1 = r17
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r2 = "receiver$0"
            kotlin.jvm.internal.k.g(r1, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x02fe:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x031c
            java.lang.Object r3 = r1.next()
            java.lang.Object r4 = r0.j
            kotlin.jvm.internal.l r4 = (kotlin.jvm.internal.l) r4
            java.lang.Object r4 = r4.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x02fe
            r2.add(r3)
            goto L_0x02fe
        L_0x031c:
            java.lang.Object r1 = r0.f513i
            V7.l r1 = (V7.l) r1
            java.lang.Object r1 = r1.invoke(r2)
            return r1
        L_0x0325:
            r1 = r17
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f513i
            y.i r2 = (y.C1857i) r2
            if (r1 == 0) goto L_0x034e
            boolean r3 = r1 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L_0x034a
            r1 = 1
            r2.f24360d = r1
            y.l r3 = r2.f24358b
            if (r3 == 0) goto L_0x0359
            y.k r3 = r3.f24363b
            boolean r1 = r3.cancel(r1)
            if (r1 == 0) goto L_0x0359
            r1 = 0
            r2.f24357a = r1
            r2.f24358b = r1
            r2.f24359c = r1
            goto L_0x0359
        L_0x034a:
            r2.b(r1)
            goto L_0x0359
        L_0x034e:
            java.lang.Object r1 = r0.j
            f8.z r1 = (f8.C0969z) r1
            java.lang.Object r1 = r1.G()
            r2.a(r1)
        L_0x0359:
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.b.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(u uVar, ArrayList arrayList, Canvas canvas) {
        super(1);
        this.f512h = 5;
        this.f513i = uVar;
        this.j = canvas;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, int i6) {
        super(1);
        this.f512h = i6;
        this.f513i = obj;
        this.j = obj2;
    }
}
